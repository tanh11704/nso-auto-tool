package org.microemu.cldc.socket.proxy;

import android.annotation.TargetApi;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class ProxySecretStore {
    private static final String ALIAS = "j2me_proxy_credentials_v2";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";

    @TargetApi(23)
    public static final class Api23 {
        private Api23() {
        }

        public static String decrypt(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(Base64.decode(str, 2));
            int i = byteBufferWrap.get() & 255;
            if (i < 12 || i > 32 || byteBufferWrap.remaining() <= i) {
                throw new IllegalArgumentException("Invalid encrypted proxy secret");
            }
            byte[] bArr = new byte[i];
            byteBufferWrap.get(bArr);
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2);
            Cipher cipher = Cipher.getInstance(ProxySecretStore.TRANSFORMATION);
            cipher.init(2, key(), new GCMParameterSpec(128, bArr));
            return new String(cipher.doFinal(bArr2), "UTF-8");
        }

        public static String encrypt(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
            Cipher cipher = Cipher.getInstance(ProxySecretStore.TRANSFORMATION);
            cipher.init(1, key());
            byte[] iv = cipher.getIV();
            byte[] bArrDoFinal = cipher.doFinal(str.getBytes("UTF-8"));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iv.length + 1 + bArrDoFinal.length);
            byteBufferAllocate.put((byte) iv.length).put(iv).put(bArrDoFinal);
            return Base64.encodeToString(byteBufferAllocate.array(), 2);
        }

        private static SecretKey key() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(ProxySecretStore.ALIAS, null);
            if (key instanceof SecretKey) {
                return (SecretKey) key;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(ProxySecretStore.ALIAS, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            return keyGenerator.generateKey();
        }
    }

    private ProxySecretStore() {
    }

    public static String decrypt(String str) {
        if (str == null || str.isEmpty() || Build.VERSION.SDK_INT < 23) {
            return "";
        }
        try {
            return Api23.decrypt(str);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String encrypt(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        try {
            return Api23.encrypt(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
