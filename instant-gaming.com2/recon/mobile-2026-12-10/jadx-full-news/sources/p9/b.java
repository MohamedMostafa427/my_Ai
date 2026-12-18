package p9;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.a0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.t;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;
import w9.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16640a;

    public b(boolean z10) {
        this.f16640a = z10;
    }

    private final boolean b(int i10) {
        if (i10 == 100) {
            return true;
        }
        return 102 <= i10 && i10 < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, okhttp3.z$a] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v4, types: [okhttp3.z$a] */
    @Override // okhttp3.t
    public z a(t.a chain) throws IOException {
        boolean z10;
        ?? r10;
        ?? Q;
        z.a aVar;
        kotlin.jvm.internal.k.f(chain, "chain");
        g gVar = (g) chain;
        okhttp3.internal.connection.c cVarG = gVar.g();
        kotlin.jvm.internal.k.c(cVarG);
        x xVarI = gVar.i();
        y yVarA = xVarI.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cVarG.u(xVarI);
            ?? A = f.a(xVarI.g());
            try {
                if (A == 0 || yVarA == null) {
                    cVarG.o();
                    z10 = true;
                    A = 0;
                } else {
                    if (kotlin.text.f.A("100-continue", xVarI.d("Expect"), true)) {
                        cVarG.f();
                        z.a aVarQ = cVarG.q(true);
                        try {
                            cVarG.s();
                            z10 = false;
                            aVar = aVarQ;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            r10 = aVarQ;
                            if (e instanceof ConnectionShutdownException) {
                                throw e;
                            }
                            Q = r10;
                            if (!cVarG.k()) {
                                throw e;
                            }
                        }
                    } else {
                        z10 = true;
                        aVar = null;
                    }
                    if (aVar != null) {
                        cVarG.o();
                        A = aVar;
                        if (!cVarG.h().v()) {
                            cVarG.n();
                            A = aVar;
                        }
                    } else if (yVarA.e()) {
                        cVarG.f();
                        yVarA.g(l.a(cVarG.c(xVarI, true)));
                        A = aVar;
                    } else {
                        w9.d dVarA = l.a(cVarG.c(xVarI, false));
                        yVarA.g(dVarA);
                        dVarA.close();
                        A = aVar;
                    }
                }
                if (yVarA == null || !yVarA.e()) {
                    cVarG.e();
                }
                e = null;
                Q = A;
            } catch (IOException e11) {
                e = e11;
                r10 = A;
            }
        } catch (IOException e12) {
            e = e12;
            z10 = true;
            r10 = 0;
        }
        if (Q == 0) {
            try {
                Q = cVarG.q(false);
                kotlin.jvm.internal.k.c(Q);
                if (z10) {
                    cVarG.s();
                    z10 = false;
                }
            } catch (IOException e13) {
                if (e == null) {
                    throw e13;
                }
                z7.a.a(e, e13);
                throw e;
            }
        }
        z zVarC = Q.r(xVarI).i(cVarG.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
        int iF = zVarC.f();
        if (b(iF)) {
            z.a aVarQ2 = cVarG.q(false);
            kotlin.jvm.internal.k.c(aVarQ2);
            if (z10) {
                cVarG.s();
            }
            zVarC = aVarQ2.r(xVarI).i(cVarG.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
            iF = zVarC.f();
        }
        cVarG.r(zVarC);
        z zVarC2 = (this.f16640a && iF == 101) ? zVarC.F().b(l9.d.f15525c).c() : zVarC.F().b(cVarG.p(zVarC)).c();
        if (kotlin.text.f.A("close", zVarC2.Z().d("Connection"), true) || kotlin.text.f.A("close", z.p(zVarC2, "Connection", null, 2, null), true)) {
            cVarG.n();
        }
        if (iF == 204 || iF == 205) {
            a0 a0VarA = zVarC2.a();
            if ((a0VarA != null ? a0VarA.d() : -1L) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(iF);
                sb.append(" had non-zero Content-Length: ");
                a0 a0VarA2 = zVarC2.a();
                sb.append(a0VarA2 != null ? Long.valueOf(a0VarA2.d()) : null);
                throw new ProtocolException(sb.toString());
            }
        }
        return zVarC2;
    }
}
