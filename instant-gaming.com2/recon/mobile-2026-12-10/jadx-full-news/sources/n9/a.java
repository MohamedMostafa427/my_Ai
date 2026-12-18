package n9;

import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import l9.d;
import okhttp3.Protocol;
import okhttp3.a0;
import okhttp3.c;
import okhttp3.e;
import okhttp3.q;
import okhttp3.r;
import okhttp3.t;
import okhttp3.x;
import okhttp3.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0204a f15854a = new C0204a(null);

    /* JADX INFO: renamed from: n9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0204a {
        public /* synthetic */ C0204a(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final r c(r rVar, r rVar2) {
            r.a aVar = new r.a();
            int size = rVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strF = rVar.f(i10);
                String strI = rVar.i(i10);
                if ((!kotlin.text.f.A("Warning", strF, true) || !kotlin.text.f.L(strI, "1", false, 2, null)) && (d(strF) || !e(strF) || rVar2.c(strF) == null)) {
                    aVar.c(strF, strI);
                }
            }
            int size2 = rVar2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strF2 = rVar2.f(i11);
                if (!d(strF2) && e(strF2)) {
                    aVar.c(strF2, rVar2.i(i11));
                }
            }
            return aVar.e();
        }

        private final boolean d(String str) {
            return kotlin.text.f.A("Content-Length", str, true) || kotlin.text.f.A("Content-Encoding", str, true) || kotlin.text.f.A("Content-Type", str, true);
        }

        private final boolean e(String str) {
            return (kotlin.text.f.A("Connection", str, true) || kotlin.text.f.A("Keep-Alive", str, true) || kotlin.text.f.A("Proxy-Authenticate", str, true) || kotlin.text.f.A("Proxy-Authorization", str, true) || kotlin.text.f.A("TE", str, true) || kotlin.text.f.A("Trailers", str, true) || kotlin.text.f.A("Transfer-Encoding", str, true) || kotlin.text.f.A("Upgrade", str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final z f(z zVar) {
            return (zVar != null ? zVar.a() : null) != null ? zVar.F().b(null).c() : zVar;
        }

        private C0204a() {
        }
    }

    public a(c cVar) {
    }

    @Override // okhttp3.t
    public z a(t.a chain) {
        q qVarO;
        k.f(chain, "chain");
        e eVarCall = chain.call();
        b bVarB = new b.C0205b(System.currentTimeMillis(), chain.a(), null).b();
        x xVarB = bVarB.b();
        z zVarA = bVarB.a();
        okhttp3.internal.connection.e eVar = eVarCall instanceof okhttp3.internal.connection.e ? (okhttp3.internal.connection.e) eVarCall : null;
        if (eVar == null || (qVarO = eVar.o()) == null) {
            qVarO = q.f16376b;
        }
        if (xVarB == null && zVarA == null) {
            z zVarC = new z.a().r(chain.a()).p(Protocol.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(d.f15525c).s(-1L).q(System.currentTimeMillis()).c();
            qVarO.z(eVarCall, zVarC);
            return zVarC;
        }
        if (xVarB == null) {
            k.c(zVarA);
            z zVarC2 = zVarA.F().d(f15854a.f(zVarA)).c();
            qVarO.b(eVarCall, zVarC2);
            return zVarC2;
        }
        if (zVarA != null) {
            qVarO.a(eVarCall, zVarA);
        }
        z zVarB = chain.b(xVarB);
        if (zVarA != null) {
            if (zVarB != null && zVarB.f() == 304) {
                z.a aVarF = zVarA.F();
                C0204a c0204a = f15854a;
                aVarF.k(c0204a.c(zVarA.x(), zVarB.x())).s(zVarB.c0()).q(zVarB.V()).d(c0204a.f(zVarA)).n(c0204a.f(zVarB)).c();
                a0 a0VarA = zVarB.a();
                k.c(a0VarA);
                a0VarA.close();
                k.c(null);
                throw null;
            }
            a0 a0VarA2 = zVarA.a();
            if (a0VarA2 != null) {
                d.m(a0VarA2);
            }
        }
        k.c(zVarB);
        z.a aVarF2 = zVarB.F();
        C0204a c0204a2 = f15854a;
        return aVarF2.d(c0204a2.f(zVarA)).n(c0204a2.f(zVarB)).c();
    }
}
