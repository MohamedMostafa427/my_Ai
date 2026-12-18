package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class s extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f15240a = new AtomicReference(null);

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(StateFlowImpl stateFlowImpl) {
        if (x8.d.a(this.f15240a) != null) {
            return false;
        }
        x8.d.b(this.f15240a, r.f15238a);
        return true;
    }

    public final Object e(e8.c cVar) {
        kotlinx.coroutines.n nVar = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
        nVar.E();
        if (!com.facebook.internal.t.a(this.f15240a, r.f15238a, nVar)) {
            Result.a aVar = Result.f14927a;
            nVar.resumeWith(Result.b(z7.m.f18828a));
        }
        Object objY = nVar.y();
        if (objY == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objY == kotlin.coroutines.intrinsics.a.f() ? objY : z7.m.f18828a;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e8.c[] b(StateFlowImpl stateFlowImpl) {
        x8.d.b(this.f15240a, null);
        return kotlinx.coroutines.flow.internal.b.f15220a;
    }

    public final void g() {
        AtomicReference atomicReference = this.f15240a;
        while (true) {
            Object objA = x8.d.a(atomicReference);
            if (objA == null || objA == r.f15239b) {
                return;
            }
            if (objA == r.f15238a) {
                if (com.facebook.internal.t.a(this.f15240a, objA, r.f15239b)) {
                    return;
                }
            } else if (com.facebook.internal.t.a(this.f15240a, objA, r.f15238a)) {
                Result.a aVar = Result.f14927a;
                ((kotlinx.coroutines.n) objA).resumeWith(Result.b(z7.m.f18828a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.f15240a.getAndSet(r.f15238a);
        kotlin.jvm.internal.k.c(andSet);
        return andSet == r.f15239b;
    }
}
