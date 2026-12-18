package c7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f6471b = new i(new j.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f6472c = new i(new j.e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f6473d = new i(new j.g());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f6474e = new i(new j.f());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f6475f = new i(new j.b());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f6476g = new i(new j.d());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f6477h = new i(new j.c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f6478a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f6479a;

        @Override // c7.i.e
        public Object a(String str) {
            Iterator it = i.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f6479a.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            return this.f6479a.a(str, null);
        }

        private b(j jVar) {
            this.f6479a = jVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f6480a;

        @Override // c7.i.e
        public Object a(String str) {
            return this.f6480a.a(str, null);
        }

        private c(j jVar) {
            this.f6480a = jVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f6481a;

        @Override // c7.i.e
        public Object a(String str) throws GeneralSecurityException {
            Iterator it = i.b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f6481a.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        private d(j jVar) {
            this.f6481a = jVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface e {
        Object a(String str);
    }

    public i(j jVar) {
        if (TinkFipsUtil.c()) {
            this.f6478a = new d(jVar);
        } else if (q.b()) {
            this.f6478a = new b(jVar);
        } else {
            this.f6478a = new c(jVar);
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
        return this.f6478a.a(str);
    }
}
