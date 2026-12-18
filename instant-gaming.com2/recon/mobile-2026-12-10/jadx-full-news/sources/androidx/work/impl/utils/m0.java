package androidx.work.impl.utils;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.work.impl.s f5839a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.impl.y f5840c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5841e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5842h;

    public m0(androidx.work.impl.s processor, androidx.work.impl.y token, boolean z10, int i10) {
        kotlin.jvm.internal.k.f(processor, "processor");
        kotlin.jvm.internal.k.f(token, "token");
        this.f5839a = processor;
        this.f5840c = token;
        this.f5841e = z10;
        this.f5842h = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zR = this.f5841e ? this.f5839a.r(this.f5840c, this.f5842h) : this.f5839a.s(this.f5840c, this.f5842h);
        androidx.work.t.e().a(androidx.work.t.i("StopWorkRunnable"), "StopWorkRunnable for " + this.f5840c.a().b() + "; Processor.stopWork = " + zR);
    }
}
