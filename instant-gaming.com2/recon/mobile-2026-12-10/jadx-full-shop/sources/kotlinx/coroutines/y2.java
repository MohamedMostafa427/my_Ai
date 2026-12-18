package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y2 {
    public static final Object a(e8.c cVar) {
        Object objF;
        kotlin.coroutines.d context = cVar.getContext();
        w1.e(context);
        e8.c cVarD = kotlin.coroutines.intrinsics.a.d(cVar);
        x8.h hVar = cVarD instanceof x8.h ? (x8.h) cVarD : null;
        if (hVar == null) {
            objF = z7.m.f18844a;
        } else {
            if (x8.i.d(hVar.f18556h, context)) {
                hVar.n(context, z7.m.f18844a);
            } else {
                x2 x2Var = new x2();
                kotlin.coroutines.d dVarF = context.f(x2Var);
                z7.m mVar = z7.m.f18844a;
                hVar.n(dVarF, mVar);
                objF = (!x2Var.f15370c || x8.i.e(hVar)) ? kotlin.coroutines.intrinsics.a.f() : mVar;
            }
            objF = kotlin.coroutines.intrinsics.a.f();
        }
        if (objF == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objF == kotlin.coroutines.intrinsics.a.f() ? objF : z7.m.f18844a;
    }
}
