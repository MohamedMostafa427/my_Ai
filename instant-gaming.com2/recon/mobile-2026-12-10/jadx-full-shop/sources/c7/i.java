package c7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f6484b = new i(new j.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f6485c = new i(new j.e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f6486d = new i(new j.g());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f6487e = new i(new j.f());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f6488f = new i(new j.b());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f6489g = new i(new j.d());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f6490h = new i(new j.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f6491a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f6492a;

        @Override // c7.i.e
        public Object a(String str) {
            Iterator it = i.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f6492a.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            return this.f6492a.a(str, null);
        }

        private b(j jVar) {
            this.f6492a = jVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f6493a;

        @Override // c7.i.e
        public Object a(String str) {
            return this.f6493a.a(str, null);
        }

        private c(j jVar) {
            this.f6493a = jVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f6494a;

        @Override // c7.i.e
        public Object a(String str) throws GeneralSecurityException {
            Iterator it = i.b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f6494a.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        private d(j jVar) {
            this.f6494a = jVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface e {
        Object a(String str);
    }

    public i(j jVar) {
        if (TinkFipsUtil.c()) {
            this.f6491a = new d(jVar);
        } else if (q.b()) {
            this.f6491a = new b(jVar);
        } else {
            this.f6491a = new c(jVar);
        }
    }

    public static List b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public Object a(String str) {
        return this.f6491a.a(str);
    }
}
