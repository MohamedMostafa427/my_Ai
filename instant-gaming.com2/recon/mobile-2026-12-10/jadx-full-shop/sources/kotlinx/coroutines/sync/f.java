package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import x8.x;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class f extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f15356e;

    public f(long j10, f fVar, int i10) {
        super(j10, fVar, i10);
        this.f15356e = new AtomicReferenceArray(e.f15355f);
    }

    @Override // x8.x
    public int r() {
        return e.f15355f;
    }

    @Override // x8.x
    public void s(int i10, Throwable th, kotlin.coroutines.d dVar) {
        v().set(i10, e.f15354e);
        t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f18602c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ AtomicReferenceArray v() {
        return this.f15356e;
    }
}
