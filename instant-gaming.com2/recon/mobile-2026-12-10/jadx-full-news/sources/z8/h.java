package z8;

import kotlinx.coroutines.n0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class h extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f18840e;

    public h(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f18840e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18840e.run();
    }

    public String toString() {
        return "Task[" + n0.a(this.f18840e) + '@' + n0.b(this.f18840e) + ", " + this.f18838a + ", " + i.c(this.f18839c) + ']';
    }
}
