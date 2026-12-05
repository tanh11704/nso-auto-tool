// Harness for the J2ObjC-translated shared core: forwards argv to nso.core.CoreSelfTest.main(String[]).
#import <Foundation/Foundation.h>
#import "IOSObjectArray.h"
#import "IOSClass.h"
#import "nso/core/CoreSelfTest.h"

int main(int argc, const char *argv[]) {
  @autoreleasepool {
    IOSObjectArray *args = [IOSObjectArray arrayWithLength:(argc > 1 ? argc - 1 : 0) type:[IOSClass classForIosName:@"NSString"]];
    for (int i = 1; i < argc; i++) {
      IOSObjectArray_Set(args, i - 1, [NSString stringWithUTF8String:argv[i]]);
    }
    NsoCoreCoreSelfTest_mainWithNSStringArray_(args);
  }
  return 0;
}
