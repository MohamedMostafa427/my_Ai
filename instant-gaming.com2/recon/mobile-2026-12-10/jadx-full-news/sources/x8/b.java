package x8;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f18533a = new a0("CLOSED");

    public static final c b(c cVar) {
        while (true) {
            Object objG = cVar.g();
            if (objG == f18533a) {
                return cVar;
            }
            c cVar2 = (c) objG;
            if (cVar2 != null) {
                cVar = cVar2;
            } else if (cVar.m()) {
                return cVar;
            }
        }
    }

    public static final Object c(x xVar, long j10, m8.p pVar) {
        while (true) {
            if (xVar.f18586c >= j10 && !xVar.k()) {
                return y.a(xVar);
            }
            Object objG = xVar.g();
            if (objG == f18533a) {
                return y.a(f18533a);
            }
            x xVar2 = (x) ((c) objG);
            if (xVar2 == null) {
                xVar2 = (x) pVar.invoke(Long.valueOf(xVar.f18586c + 1), xVar);
                if (xVar.o(xVar2)) {
                    if (xVar.k()) {
                        xVar.n();
                    }
                }
            }
            xVar = xVar2;
        }
    }
}
