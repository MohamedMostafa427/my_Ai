package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class t2 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t2 f15343e = new t2();

    private t2() {
    }

    @Override // kotlinx.coroutines.h0
    public h0 H0(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.h0
    public String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // kotlinx.coroutines.h0
    public void w0(kotlin.coroutines.d dVar, Runnable runnable) {
        x2 x2Var = (x2) dVar.a(x2.f15353e);
        if (x2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        x2Var.f15354c = true;
    }

    @Override // kotlinx.coroutines.h0
    public boolean z0(kotlin.coroutines.d dVar) {
        return false;
    }
}
