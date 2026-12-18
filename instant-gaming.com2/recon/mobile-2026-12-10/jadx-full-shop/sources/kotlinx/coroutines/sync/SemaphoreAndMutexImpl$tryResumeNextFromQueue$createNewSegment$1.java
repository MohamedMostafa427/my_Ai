package kotlinx.coroutines.sync;

import kotlin.jvm.internal.FunctionReferenceImpl;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 extends FunctionReferenceImpl implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 f15340a = new SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1();

    SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1() {
        super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
    }

    public final f d(long j10, f fVar) {
        return e.j(j10, fVar);
    }

    @Override // m8.p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return d(((Number) obj).longValue(), (f) obj2);
    }
}
