package com.sun.jna.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Cleaner {
   private static final Cleaner INSTANCE = new Cleaner();
   private final ReferenceQueue referenceQueue = new ReferenceQueue();
   private Thread cleanerThread;
   private CleanerRef firstCleanable;

   public static Cleaner getCleaner() {
      return INSTANCE;
   }

   private Cleaner() {
   }

   public synchronized Cleanable register(Object obj, Runnable cleanupTask) {
      return this.add(new CleanerRef(this, obj, this.referenceQueue, cleanupTask));
   }

   private synchronized CleanerRef add(CleanerRef ref) {
      synchronized(this.referenceQueue) {
         if (this.firstCleanable == null) {
            this.firstCleanable = ref;
         } else {
            ref.setNext(this.firstCleanable);
            this.firstCleanable.setPrevious(ref);
            this.firstCleanable = ref;
         }

         if (this.cleanerThread == null) {
            Logger.getLogger(Cleaner.class.getName()).log(Level.FINE, "Starting CleanerThread");
            this.cleanerThread = new CleanerThread();
            this.cleanerThread.start();
         }

         return ref;
      }
   }

   private synchronized boolean remove(CleanerRef ref) {
      synchronized(this.referenceQueue) {
         boolean inChain = false;
         if (ref == this.firstCleanable) {
            this.firstCleanable = ref.getNext();
            inChain = true;
         }

         if (ref.getPrevious() != null) {
            ref.getPrevious().setNext(ref.getNext());
         }

         if (ref.getNext() != null) {
            ref.getNext().setPrevious(ref.getPrevious());
         }

         if (ref.getPrevious() != null || ref.getNext() != null) {
            inChain = true;
         }

         ref.setNext((CleanerRef)null);
         ref.setPrevious((CleanerRef)null);
         return inChain;
      }
   }

   private static class CleanerRef extends PhantomReference implements Cleanable {
      private final Cleaner cleaner;
      private final Runnable cleanupTask;
      private CleanerRef previous;
      private CleanerRef next;

      public CleanerRef(Cleaner cleaner, Object referent, ReferenceQueue q, Runnable cleanupTask) {
         super(referent, q);
         this.cleaner = cleaner;
         this.cleanupTask = cleanupTask;
      }

      public void clean() {
         if (this.cleaner.remove(this)) {
            this.cleanupTask.run();
         }

      }

      CleanerRef getPrevious() {
         return this.previous;
      }

      void setPrevious(CleanerRef previous) {
         this.previous = previous;
      }

      CleanerRef getNext() {
         return this.next;
      }

      void setNext(CleanerRef next) {
         this.next = next;
      }
   }

   private class CleanerThread extends Thread {
      private static final long CLEANER_LINGER_TIME = 30000L;

      public CleanerThread() {
         super("JNA Cleaner");
         this.setDaemon(true);
      }

      public void run() {
         while(true) {
            try {
               Reference<? extends Object> ref = Cleaner.this.referenceQueue.remove(30000L);
               if (ref instanceof CleanerRef) {
                  ((CleanerRef)ref).clean();
                  continue;
               }

               if (ref != null) {
                  continue;
               }

               synchronized(Cleaner.this.referenceQueue) {
                  Logger logger = Logger.getLogger(Cleaner.class.getName());
                  if (Cleaner.this.firstCleanable != null) {
                     if (logger.isLoggable(Level.FINER)) {
                        StringBuilder registeredCleaners = new StringBuilder();

                        for(CleanerRef cleanerRef = Cleaner.this.firstCleanable; cleanerRef != null; cleanerRef = cleanerRef.next) {
                           if (registeredCleaners.length() != 0) {
                              registeredCleaners.append(", ");
                           }

                           registeredCleaners.append(cleanerRef.cleanupTask.toString());
                        }

                        logger.log(Level.FINER, "Registered Cleaners: {0}", registeredCleaners.toString());
                     }
                     continue;
                  }

                  Cleaner.this.cleanerThread = null;
                  logger.log(Level.FINE, "Shutting down CleanerThread");
               }
            } catch (InterruptedException var8) {
            } catch (Exception ex) {
               Logger.getLogger(Cleaner.class.getName()).log(Level.SEVERE, (String)null, ex);
               continue;
            }

            return;
         }
      }
   }

   public interface Cleanable {
      void clean();
   }
}
