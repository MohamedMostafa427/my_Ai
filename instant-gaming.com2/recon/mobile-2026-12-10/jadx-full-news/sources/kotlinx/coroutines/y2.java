package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y2 {
    public static final Object a(e8.c cVar) {
        Object objF;
        kotlin.coroutines.d context = cVar.getContext();
        w1.e(context);
        e8.c cVarD = kotlin.coroutines.intrinsics.a.d(cVar);
        x8.h hVar = cVarD instanceof x8.h ? (x8.h) cVarD : null;
        if (hVar == null) {
            objF = z7.m.f18828a;
        } else {
            if (x8.i.d(hVar.f18540h, context)) {
                hVar.n(context, z7.m.f18828a);
            } else {
                x2 x2Var = new x2();
                kotlin.coroutines.d dVarF = context.f(x2Var);
                z7.m mVar = z7.m.f18828a;
                hVar.n(dVarF, mVar);
                objF = (!x2Var.f15354c || x8.i.e(hVar)) ? kotlin.coroutines.intrinsics.a.f() : mVar;
            }
            objF = kotlin.coroutines.intrinsics.a.f();
        }
        if (objF == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objF == kotlin.coroutines.intrinsics.a.f() ? objF : z7.m.f18828a;
    }
}
