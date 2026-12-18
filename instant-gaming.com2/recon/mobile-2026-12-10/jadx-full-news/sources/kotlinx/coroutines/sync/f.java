package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import x8.x;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class f extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f15340e;

    public f(long j10, f fVar, int i10) {
        super(j10, fVar, i10);
        this.f15340e = new AtomicReferenceArray(e.f15339f);
    }

    @Override // x8.x
    public int r() {
        return e.f15339f;
    }

    @Override // x8.x
    public void s(int i10, Throwable th, kotlin.coroutines.d dVar) {
        v().set(i10, e.f15338e);
        t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f18586c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ AtomicReferenceArray v() {
        return this.f15340e;
    }
}
