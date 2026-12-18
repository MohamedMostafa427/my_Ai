package androidx.datastore.core;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class RunOnce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b9.a f2996a = b9.d.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.v f2997b = kotlinx.coroutines.x.b(null, 1, null);

    public final Object a(e8.c cVar) {
        Object objF = this.f2997b.F(cVar);
        return objF == kotlin.coroutines.intrinsics.a.f() ? objF : z7.m.f18828a;
    }

    protected abstract Object b(e8.c cVar);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(e8.c cVar) throws Throwable {
        RunOnce$runIfNeeded$1 runOnce$runIfNeeded$1;
        b9.a aVar;
        RunOnce runOnce;
        b9.a aVar2;
        Throwable th;
        RunOnce runOnce2;
        if (cVar instanceof RunOnce$runIfNeeded$1) {
            runOnce$runIfNeeded$1 = (RunOnce$runIfNeeded$1) cVar;
            int i10 = runOnce$runIfNeeded$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                runOnce$runIfNeeded$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, cVar);
            }
        } else {
            runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, cVar);
        }
        Object obj = runOnce$runIfNeeded$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = runOnce$runIfNeeded$1.label;
        try {
            if (i11 == 0) {
                kotlin.d.b(obj);
                if (this.f2997b.i0()) {
                    return z7.m.f18828a;
                }
                aVar = this.f2996a;
                runOnce$runIfNeeded$1.L$0 = this;
                runOnce$runIfNeeded$1.L$1 = aVar;
                runOnce$runIfNeeded$1.label = 1;
                if (aVar.f(null, runOnce$runIfNeeded$1) != objF) {
                    runOnce = this;
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (b9.a) runOnce$runIfNeeded$1.L$1;
                runOnce2 = (RunOnce) runOnce$runIfNeeded$1.L$0;
                try {
                    kotlin.d.b(obj);
                    kotlinx.coroutines.v vVar = runOnce2.f2997b;
                    z7.m mVar = z7.m.f18828a;
                    vVar.d0(mVar);
                    aVar2.e(null);
                    return mVar;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.e(null);
                    throw th;
                }
            }
            b9.a aVar3 = (b9.a) runOnce$runIfNeeded$1.L$1;
            runOnce = (RunOnce) runOnce$runIfNeeded$1.L$0;
            kotlin.d.b(obj);
            aVar = aVar3;
            if (runOnce.f2997b.i0()) {
                z7.m mVar2 = z7.m.f18828a;
                aVar.e(null);
                return mVar2;
            }
            runOnce$runIfNeeded$1.L$0 = runOnce;
            runOnce$runIfNeeded$1.L$1 = aVar;
            runOnce$runIfNeeded$1.label = 2;
            if (runOnce.b(runOnce$runIfNeeded$1) != objF) {
                aVar2 = aVar;
                runOnce2 = runOnce;
                kotlinx.coroutines.v vVar2 = runOnce2.f2997b;
                z7.m mVar3 = z7.m.f18828a;
                vVar2.d0(mVar3);
                aVar2.e(null);
                return mVar3;
            }
            return objF;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            aVar2.e(null);
            throw th;
        }
    }
}
