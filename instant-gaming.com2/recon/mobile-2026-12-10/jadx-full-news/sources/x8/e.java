package x8;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements kotlinx.coroutines.l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.d f18537a;

    public e(kotlin.coroutines.d dVar) {
        this.f18537a = dVar;
    }

    @Override // kotlinx.coroutines.l0
    public kotlin.coroutines.d q() {
        return this.f18537a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + q() + ')';
    }
}
