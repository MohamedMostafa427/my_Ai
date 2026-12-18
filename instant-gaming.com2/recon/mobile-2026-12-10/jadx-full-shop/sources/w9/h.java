package w9;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class h extends x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x f18066f;

    public h(x delegate) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f18066f = delegate;
    }

    @Override // w9.x
    public x a() {
        return this.f18066f.a();
    }

    @Override // w9.x
    public x b() {
        return this.f18066f.b();
    }

    @Override // w9.x
    public long c() {
        return this.f18066f.c();
    }

    @Override // w9.x
    public x d(long j10) {
        return this.f18066f.d(j10);
    }

    @Override // w9.x
    public boolean e() {
        return this.f18066f.e();
    }

    @Override // w9.x
    public void f() throws InterruptedIOException {
        this.f18066f.f();
    }

    @Override // w9.x
    public x g(long j10, TimeUnit unit) {
        kotlin.jvm.internal.j.f(unit, "unit");
        return this.f18066f.g(j10, unit);
    }

    public final x i() {
        return this.f18066f;
    }

    public final h j(x delegate) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f18066f = delegate;
        return this;
    }
}
