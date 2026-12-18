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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f17728d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17729e = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f17730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p6.a f17731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f17732c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f17733a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17734b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17735c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f17736d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p6.a f17737e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f17738f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private KeyTemplate f17739g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f f17740h;

        private f g() throws GeneralSecurityException {
            if (this.f17739g == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            f fVarA = f.i().a(this.f17739g);
            f fVarH = fVarA.h(fVarA.d().i().V(0).V());
            d dVar = new d(this.f17733a, this.f17734b, this.f17735c);
            if (this.f17737e != null) {
                fVarH.d().r(dVar, this.f17737e);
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
                this.f17737e = new c().b(this.f17736d);
                try {
                    return f.j(e.n(p6.b.b(bArr), this.f17737e));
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
                    String unused2 = a.f17729e;
                    return fVarI;
                } catch (IOException unused3) {
                    throw e11;
                }
            }
        }

        private p6.a k() throws KeyStoreException {
            if (!a.e()) {
                String unused = a.f17729e;
                return null;
            }
            c cVar = new c();
            try {
                boolean zD = c.d(this.f17736d);
                try {
                    return cVar.b(this.f17736d);
                } catch (GeneralSecurityException | ProviderException e10) {
                    if (!zD) {
                        throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f17736d), e10);
                    }
                    String unused2 = a.f17729e;
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException unused3) {
                String unused4 = a.f17729e;
                return null;
            }
        }

        public synchronized a f() {
            a aVar;
            try {
                if (this.f17734b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                synchronized (a.f17728d) {
                    try {
                        byte[] bArrH = h(this.f17733a, this.f17734b, this.f17735c);
                        if (bArrH == null) {
                            if (this.f17736d != null) {
                                this.f17737e = k();
                            }
                            this.f17740h = g();
                        } else if (this.f17736d == null || !a.e()) {
                            this.f17740h = i(bArrH);
                        } else {
                            this.f17740h = j(bArrH);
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
            this.f17739g = keyTemplate;
            return this;
        }

        public b m(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f17738f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f17736d = str;
            return this;
        }

        public b n(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f17733a = context;
            this.f17734b = str;
            this.f17735c = str2;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e() {
        return true;
    }

    public synchronized e d() {
        return this.f17732c.d();
    }

    private a(b bVar) {
        this.f17730a = new d(bVar.f17733a, bVar.f17734b, bVar.f17735c);
        this.f17731b = bVar.f17737e;
        this.f17732c = bVar.f17740h;
    }
}
