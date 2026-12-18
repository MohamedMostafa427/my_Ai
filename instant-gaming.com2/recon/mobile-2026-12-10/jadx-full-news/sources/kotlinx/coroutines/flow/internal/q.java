package kotlinx.coroutines.flow.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements kotlinx.coroutines.flow.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlinx.coroutines.channels.q f15230a;

    public q(kotlinx.coroutines.channels.q qVar) {
        this.f15230a = qVar;
    }

    @Override // kotlinx.coroutines.flow.c
    public Object emit(Object obj, e8.c cVar) {
        Object objI = this.f15230a.i(obj, cVar);
        return objI == kotlin.coroutines.intrinsics.a.f() ? objI : z7.m.f18828a;
    }
}
