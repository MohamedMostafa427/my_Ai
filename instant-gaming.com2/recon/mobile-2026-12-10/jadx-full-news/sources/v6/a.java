package v6;

import android.content.Context;
import android.preference.PreferenceManager;
import c7.k;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.e;
import com.google.crypto.tink.f;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import p6.j;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f17713d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17714e = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f17715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p6.a f17716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f17717c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f17718a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17719b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17720c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f17721d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p6.a f17722e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f17723f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private KeyTemplate f17724g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f f17725h;

        private f g() throws GeneralSecurityException {
            if (this.f17724g == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            f fVarA = f.i().a(this.f17724g);
            f fVarH = fVarA.h(fVarA.d().i().V(0).V());
            d dVar = new d(this.f17718a, this.f17719b, this.f17720c);
            if (this.f17722e != null) {
                fVarH.d().r(dVar, this.f17722e);
                return fVarH;
            }
            com.google.crypto.tink.a.b(fVarH.d(), dVar);
            return fVarH;
        }

        private static byte[] h(Context context, String str, String str2) throws CharConversionException {
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                if (string == null) {
                    return null;
                }
                return k.a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
            }
        }

        private f i(byte[] bArr) {
            return f.j(com.google.crypto.tink.a.a(p6.b.b(bArr)));
        }

        private f j(byte[] bArr) {
            try {
                this.f17722e = new c().b(this.f17721d);
                try {
                    return f.j(e.n(p6.b.b(bArr), this.f17722e));
                } catch (IOException | GeneralSecurityException e10) {
                    try {
                        return i(bArr);
                    } catch (IOException unused) {
                        throw e10;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                try {
                    f fVarI = i(bArr);
                    String unused2 = a.f17714e;
                    return fVarI;
                } catch (IOException unused3) {
                    throw e11;
                }
            }
        }

        private p6.a k() throws KeyStoreException {
            if (!a.e()) {
                String unused = a.f17714e;
                return null;
            }
            c cVar = new c();
            try {
                boolean zD = c.d(this.f17721d);
                try {
                    return cVar.b(this.f17721d);
                } catch (GeneralSecurityException | ProviderException e10) {
                    if (!zD) {
                        throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f17721d), e10);
                    }
                    String unused2 = a.f17714e;
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException unused3) {
                String unused4 = a.f17714e;
                return null;
            }
        }

        public synchronized a f() {
            a aVar;
            try {
                if (this.f17719b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                synchronized (a.f17713d) {
                    try {
                        byte[] bArrH = h(this.f17718a, this.f17719b, this.f17720c);
                        if (bArrH == null) {
                            if (this.f17721d != null) {
                                this.f17722e = k();
                            }
                            this.f17725h = g();
                        } else if (this.f17721d == null || !a.e()) {
                            this.f17725h = i(bArrH);
                        } else {
                            this.f17725h = j(bArrH);
                        }
                        aVar = new a(this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return aVar;
        }

        public b l(KeyTemplate keyTemplate) {
            this.f17724g = keyTemplate;
            return this;
        }

        public b m(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f17723f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f17721d = str;
            return this;
        }

        public b n(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f17718a = context;
            this.f17719b = str;
            this.f17720c = str2;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e() {
        return true;
    }

    public synchronized e d() {
        return this.f17717c.d();
    }

    private a(b bVar) {
        this.f17715a = new d(bVar.f17718a, bVar.f17719b, bVar.f17720c);
        this.f17716b = bVar.f17722e;
        this.f17717c = bVar.f17725h;
    }
}
