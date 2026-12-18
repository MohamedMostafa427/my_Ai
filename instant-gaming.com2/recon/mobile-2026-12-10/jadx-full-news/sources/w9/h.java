package w9;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class h extends x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x f18050f;

    public h(x delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f18050f = delegate;
    }

    @Override // w9.x
    public x a() {
        return this.f18050f.a();
    }

    @Override // w9.x
    public x b() {
        return this.f18050f.b();
    }

    @Override // w9.x
    public long c() {
        return this.f18050f.c();
    }

    @Override // w9.x
    public x d(long j10) {
        return this.f18050f.d(j10);
    }

    @Override // w9.x
    public boolean e() {
        return this.f18050f.e();
    }

    @Override // w9.x
    public void f() throws InterruptedIOException {
        this.f18050f.f();
    }

    @Override // w9.x
    public x g(long j10, TimeUnit unit) {
        kotlin.jvm.internal.k.f(unit, "unit");
        return this.f18050f.g(j10, unit);
    }

    public final x i() {
        return this.f18050f;
    }

    public final h j(x delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f18050f = delegate;
        return this;
    }
}
