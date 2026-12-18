package w9;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f18089d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f18090e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18093c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public x a() {
        this.f18091a = false;
        return this;
    }

    public x b() {
        this.f18093c = 0L;
        return this;
    }

    public long c() {
        if (this.f18091a) {
            return this.f18092b;
        }
        throw new IllegalStateException("No deadline");
    }

    public x d(long j10) {
        this.f18091a = true;
        this.f18092b = j10;
        return this;
    }

    public boolean e() {
        return this.f18091a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f18091a && this.f18092b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public x g(long j10, TimeUnit unit) {
        kotlin.jvm.internal.k.f(unit, "unit");
        if (j10 >= 0) {
            this.f18093c = unit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j10).toString());
    }

    public long h() {
        return this.f18093c;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends x {
        a() {
        }

        @Override // w9.x
        public x g(long j10, TimeUnit unit) {
            kotlin.jvm.internal.k.f(unit, "unit");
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
