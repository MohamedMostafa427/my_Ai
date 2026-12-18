package v6;

import android.security.keystore.KeyGenParameterSpec;
import c7.p;
import c7.r;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;
import p6.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f17727c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KeyStore f17729b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f17730a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        KeyStore f17731b;

        public a() {
            this.f17731b = null;
            if (!c.g()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f17731b = keyStore;
                keyStore.load(null);
            } catch (IOException | GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public c() {
        this(new a());
    }

    static boolean d(String str) {
        c cVar = new c();
        synchronized (f17727c) {
            try {
                if (cVar.f(str)) {
                    return false;
                }
                e(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void e(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String strB = r.b("android-keystore://", str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strB, 3).setKeySize(UserVerificationMethods.USER_VERIFY_HANDPRINT).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g() {
        return true;
    }

    private static void h() {
        try {
            Thread.sleep((int) (Math.random() * 40.0d));
        } catch (InterruptedException unused) {
        }
    }

    private static p6.a i(p6.a aVar) throws KeyStoreException {
        byte[] bArrC = p.c(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrC, aVar.b(aVar.a(bArrC, bArr), bArr))) {
            return aVar;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // p6.k
    public synchronized boolean a(String str) {
        String str2 = this.f17728a;
        if (str2 == null || !str2.equals(str)) {
            return this.f17728a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // p6.k
    public synchronized p6.a b(String str) {
        try {
            String str2 = this.f17728a;
            if (str2 != null && !str2.equals(str)) {
                throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f17728a, str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return i(new b(r.b("android-keystore://", str), this.f17729b));
    }

    synchronized boolean f(String str) {
        String strB;
        strB = r.b("android-keystore://", str);
        try {
            try {
            } catch (IOException e10) {
                throw new GeneralSecurityException(e10);
            }
        } catch (NullPointerException unused) {
            h();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f17729b = keyStore;
            keyStore.load(null);
            return this.f17729b.containsAlias(strB);
        }
        return this.f17729b.containsAlias(strB);
    }

    private c(a aVar) {
        this.f17728a = aVar.f17730a;
        this.f17729b = aVar.f17731b;
    }
}
