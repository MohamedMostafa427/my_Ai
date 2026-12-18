package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class r implements e8.c, kotlin.coroutines.jvm.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e8.c f15231a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.coroutines.d f15232c;

    public r(e8.c cVar, kotlin.coroutines.d dVar) {
        this.f15231a = cVar;
        this.f15232c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        e8.c cVar = this.f15231a;
        if (cVar instanceof kotlin.coroutines.jvm.internal.c) {
            return (kotlin.coroutines.jvm.internal.c) cVar;
        }
        return null;
    }

    @Override // e8.c
    public kotlin.coroutines.d getContext() {
        return this.f15232c;
    }

    @Override // e8.c
    public void resumeWith(Object obj) {
        this.f15231a.resumeWith(obj);
    }
}
