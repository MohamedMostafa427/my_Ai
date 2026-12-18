package w9;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f18105d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f18106e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18109c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public x a() {
        this.f18107a = false;
        return this;
    }

    public x b() {
        this.f18109c = 0L;
        return this;
    }

    public long c() {
        if (this.f18107a) {
            return this.f18108b;
        }
        throw new IllegalStateException("No deadline");
    }

    public x d(long j10) {
        this.f18107a = true;
        this.f18108b = j10;
        return this;
    }

    public boolean e() {
        return this.f18107a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f18107a && this.f18108b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public x g(long j10, TimeUnit unit) {
        kotlin.jvm.internal.j.f(unit, "unit");
        if (j10 >= 0) {
            this.f18109c = unit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j10).toString());
    }

    public long h() {
        return this.f18109c;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends x {
        a() {
        }

        @Override // w9.x
        public x g(long j10, TimeUnit unit) {
            kotlin.jvm.internal.j.f(unit, "unit");
            return this;
        }

        @Override // w9.x
        public void f() {
        }

        @Override // w9.x
        public x d(long j10) {
            return this;
        }
    }
}
