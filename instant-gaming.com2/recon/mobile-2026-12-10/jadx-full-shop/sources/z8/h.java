package z8;

import kotlinx.coroutines.n0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class h extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f18856e;

    public h(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f18856e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18856e.run();
    }

    public String toString() {
        return "Task[" + n0.a(this.f18856e) + '@' + n0.b(this.f18856e) + ", " + this.f18854a + ", " + i.c(this.f18855c) + ']';
    }
}
