package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class s extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f15256a = new AtomicReference(null);

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(StateFlowImpl stateFlowImpl) {
        if (x8.d.a(this.f15256a) != null) {
            return false;
        }
        x8.d.b(this.f15256a, r.f15254a);
        return true;
    }

    public final Object e(e8.c cVar) {
        kotlinx.coroutines.n nVar = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.a.d(cVar), 1);
        nVar.E();
        if (!com.facebook.internal.t.a(this.f15256a, r.f15254a, nVar)) {
            Result.a aVar = Result.f14944a;
            nVar.resumeWith(Result.b(z7.m.f18844a));
        }
        Object objY = nVar.y();
        if (objY == kotlin.coroutines.intrinsics.a.f()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objY == kotlin.coroutines.intrinsics.a.f() ? objY : z7.m.f18844a;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e8.c[] b(StateFlowImpl stateFlowImpl) {
        x8.d.b(this.f15256a, null);
        return kotlinx.coroutines.flow.internal.b.f15236a;
    }

    public final void g() {
        AtomicReference atomicReference = this.f15256a;
        while (true) {
            Object objA = x8.d.a(atomicReference);
            if (objA == null || objA == r.f15255b) {
                return;
            }
            if (objA == r.f15254a) {
                if (com.facebook.internal.t.a(this.f15256a, objA, r.f15255b)) {
                    return;
                }
            } else if (com.facebook.internal.t.a(this.f15256a, objA, r.f15254a)) {
                Result.a aVar = Result.f14944a;
                ((kotlinx.coroutines.n) objA).resumeWith(Result.b(z7.m.f18844a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.f15256a.getAndSet(r.f15254a);
        kotlin.jvm.internal.j.c(andSet);
        return andSet == r.f15255b;
    }
}
