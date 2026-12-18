package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class s1 extends x1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15285j = AtomicIntegerFieldUpdater.newUpdater(s1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m8.l f15286i;

    public s1(m8.l lVar) {
        this.f15286i = lVar;
    }

    @Override // kotlinx.coroutines.x1
    public boolean w() {
        return true;
    }

    @Override // kotlinx.coroutines.x1
    public void x(Throwable th) {
        if (f15285j.compareAndSet(this, 0, 1)) {
            this.f15286i.invoke(th);
        }
    }
}
