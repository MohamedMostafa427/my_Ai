package x6;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class h implements p6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f18480a = new h();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.g f18481a;

        private b(com.google.crypto.tink.g gVar) {
            this.f18481a = gVar;
        }
    }

    private h() {
    }

    static void d() {
        com.google.crypto.tink.h.n(f18480a);
    }

    @Override // p6.o
    public Class a() {
        return g.class;
    }

    @Override // p6.o
    public Class b() {
        return g.class;
    }

    @Override // p6.o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g c(com.google.crypto.tink.g gVar) throws GeneralSecurityException {
        if (gVar == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        if (gVar.e() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator it = gVar.c().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
            }
        }
        return new b(gVar);
    }
}
