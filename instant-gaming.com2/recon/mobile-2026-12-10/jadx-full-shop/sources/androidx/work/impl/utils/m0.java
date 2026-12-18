package androidx.work.impl.utils;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.work.impl.s f5834a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.impl.y f5835c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5836e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5837h;

    public m0(androidx.work.impl.s processor, androidx.work.impl.y token, boolean z10, int i10) {
        kotlin.jvm.internal.j.f(processor, "processor");
        kotlin.jvm.internal.j.f(token, "token");
        this.f5834a = processor;
        this.f5835c = token;
        this.f5836e = z10;
        this.f5837h = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zR = this.f5836e ? this.f5834a.r(this.f5835c, this.f5837h) : this.f5834a.s(this.f5835c, this.f5837h);
        androidx.work.t.e().a(androidx.work.t.i("StopWorkRunnable"), "StopWorkRunnable for " + this.f5835c.a().b() + "; Processor.stopWork = " + zR);
    }
}
