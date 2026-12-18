package androidx.security.crypto;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import y1.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MasterKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyGenParameterSpec f4849b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @Deprecated
    public enum KeyScheme {
        AES256_GCM
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f4852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        KeyGenParameterSpec f4853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        KeyScheme f4854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f4855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4856e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f4857f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Context f4858g;

        /* JADX INFO: renamed from: androidx.security.crypto.MasterKey$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static class C0064a {

            /* JADX INFO: renamed from: androidx.security.crypto.MasterKey$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            static class C0065a {
                static void a(KeyGenParameterSpec.Builder builder) {
                    builder.setIsStrongBoxBacked(true);
                }
            }

            /* JADX INFO: renamed from: androidx.security.crypto.MasterKey$a$a$b */
            /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
            static class b {
                static void a(KeyGenParameterSpec.Builder builder, int i10, int i11) {
                    builder.setUserAuthenticationParameters(i10, i11);
                }
            }

            static MasterKey a(a aVar) {
                KeyScheme keyScheme = aVar.f4854c;
                if (keyScheme == null && aVar.f4853b == null) {
                    throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
                }
                if (keyScheme == KeyScheme.AES256_GCM) {
                    KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(aVar.f4852a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(UserVerificationMethods.USER_VERIFY_HANDPRINT);
                    if (aVar.f4855d) {
                        keySize.setUserAuthenticationRequired(true);
                        if (Build.VERSION.SDK_INT >= 30) {
                            b.a(keySize, aVar.f4856e, 3);
                        } else {
                            keySize.setUserAuthenticationValidityDurationSeconds(aVar.f4856e);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 28 && aVar.f4857f && aVar.f4858g.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                        C0065a.a(keySize);
                    }
                    aVar.f4853b = keySize.build();
                }
                KeyGenParameterSpec keyGenParameterSpec = aVar.f4853b;
                if (keyGenParameterSpec != null) {
                    return new MasterKey(c.c(keyGenParameterSpec), aVar.f4853b);
                }
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }
        }

        public a(Context context) {
            this(context, "_androidx_security_master_key_");
        }

        public MasterKey a() {
            return C0064a.a(this);
        }

        public a b(KeyScheme keyScheme) {
            if (keyScheme.ordinal() == 0) {
                if (this.f4853b != null) {
                    throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
                }
                this.f4854c = keyScheme;
                return this;
            }
            throw new IllegalArgumentException("Unsupported scheme: " + keyScheme);
        }

        public a(Context context, String str) {
            this.f4858g = context.getApplicationContext();
            this.f4852a = str;
        }
    }

    MasterKey(String str, Object obj) {
        this.f4848a = str;
        this.f4849b = (KeyGenParameterSpec) obj;
    }

    String a() {
        return this.f4848a;
    }

    public boolean b() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(this.f4848a);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            return false;
        }
    }

    public String toString() {
        return "MasterKey{keyAlias=" + this.f4848a + ", isKeyStoreBacked=" + b() + "}";
    }
}
