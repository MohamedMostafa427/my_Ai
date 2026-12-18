package w9;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class b extends x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f18026i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f18027j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Condition f18028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f18029l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f18030m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static b f18031n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f18033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f18034h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(b bVar) {
            ReentrantLock reentrantLockF = b.f18026i.f();
            reentrantLockF.lock();
            try {
                if (!bVar.f18032f) {
                    return false;
                }
                bVar.f18032f = false;
                for (b bVar2 = b.f18031n; bVar2 != null; bVar2 = bVar2.f18033g) {
                    if (bVar2.f18033g == bVar) {
                        bVar2.f18033g = bVar.f18033g;
                        bVar.f18033g = null;
                        return false;
                    }
                }
                return true;
            } finally {
                reentrantLockF.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(b bVar, long j10, boolean z10) {
            ReentrantLock reentrantLockF = b.f18026i.f();
            reentrantLockF.lock();
            try {
                if (bVar.f18032f) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                bVar.f18032f = true;
                if (b.f18031n == null) {
                    b.f18031n = new b();
                    new C0266b().start();
                }
                long jNanoTime = System.nanoTime();
                if (j10 != 0 && z10) {
                    bVar.f18034h = Math.min(j10, bVar.c() - jNanoTime) + jNanoTime;
                } else if (j10 != 0) {
                    bVar.f18034h = j10 + jNanoTime;
                } else {
                    if (!z10) {
                        throw new AssertionError();
                    }
                    bVar.f18034h = bVar.c();
                }
                long jY = bVar.y(jNanoTime);
                b bVar2 = b.f18031n;
                kotlin.jvm.internal.k.c(bVar2);
                while (bVar2.f18033g != null) {
                    b bVar3 = bVar2.f18033g;
                    kotlin.jvm.internal.k.c(bVar3);
                    if (jY < bVar3.y(jNanoTime)) {
                        break;
                    }
                    bVar2 = bVar2.f18033g;
                    kotlin.jvm.internal.k.c(bVar2);
                }
                bVar.f18033g = bVar2.f18033g;
                bVar2.f18033g = bVar;
                if (bVar2 == b.f18031n) {
                    b.f18026i.e().signal();
                }
                z7.m mVar = z7.m.f18828a;
                reentrantLockF.unlock();
            } catch (Throwable th) {
                reentrantLockF.unlock();
                throw th;
            }
        }

        public final b c() throws InterruptedException {
            b bVar = b.f18031n;
            kotlin.jvm.internal.k.c(bVar);
            b bVar2 = bVar.f18033g;
            if (bVar2 == null) {
                long jNanoTime = System.nanoTime();
                e().await(b.f18029l, TimeUnit.MILLISECONDS);
                b bVar3 = b.f18031n;
                kotlin.jvm.internal.k.c(bVar3);
                if (bVar3.f18033g != null || System.nanoTime() - jNanoTime < b.f18030m) {
                    return null;
                }
                return b.f18031n;
            }
            long jY = bVar2.y(System.nanoTime());
            if (jY > 0) {
                e().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            b bVar4 = b.f18031n;
            kotlin.jvm.internal.k.c(bVar4);
            bVar4.f18033g = bVar2.f18033g;
            bVar2.f18033g = null;
            return bVar2;
        }

        public final Condition e() {
            return b.f18028k;
        }

        public final ReentrantLock f() {
            return b.f18027j;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: w9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class C0266b extends Thread {
        public C0266b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    a aVar = b.f18026i;
                    ReentrantLock reentrantLockF = aVar.f();
                    reentrantLockF.lock();
                    try {
                        b bVarC = aVar.c();
                        if (bVarC == b.f18031n) {
                            b.f18031n = null;
                            reentrantLockF.unlock();
                            return;
                        } else {
                            z7.m mVar = z7.m.f18828a;
                            reentrantLockF.unlock();
                            if (bVarC != null) {
                                bVarC.B();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockF.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c implements u {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u f18036c;

        c(u uVar) {
            this.f18036c = uVar;
        }

        @Override // w9.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b i() {
            return b.this;
        }

        @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            b bVar = b.this;
            u uVar = this.f18036c;
            bVar.v();
            try {
                try {
                    uVar.close();
                    z7.m mVar = z7.m.f18828a;
                    if (bVar.w()) {
                        throw bVar.p(null);
                    }
                } catch (IOException e10) {
                    if (!bVar.w()) {
                        throw e10;
                    }
                    throw bVar.p(e10);
                }
            } catch (Throwable th) {
                bVar.w();
                throw th;
            }
        }

        @Override // w9.u, java.io.Flushable
        public void flush() throws IOException {
            b bVar = b.this;
            u uVar = this.f18036c;
            bVar.v();
            try {
                try {
                    uVar.flush();
                    z7.m mVar = z7.m.f18828a;
                    if (bVar.w()) {
                        throw bVar.p(null);
                    }
                } catch (IOException e10) {
                    if (!bVar.w()) {
                        throw e10;
                    }
                    throw bVar.p(e10);
                }
            } catch (Throwable th) {
                bVar.w();
                throw th;
            }
        }

        @Override // w9.u
        public void r0(w9.c source, long j10) throws IOException {
            kotlin.jvm.internal.k.f(source, "source");
            w9.a.b(source.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                s sVar = source.f18039a;
                kotlin.jvm.internal.k.c(sVar);
                while (j11 < 65536) {
                    j11 += (long) (sVar.f18078c - sVar.f18077b);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        sVar = sVar.f18081f;
                        kotlin.jvm.internal.k.c(sVar);
                    }
                }
                b bVar = b.this;
                u uVar = this.f18036c;
                bVar.v();
                try {
                    try {
                        uVar.r0(source, j11);
                        z7.m mVar = z7.m.f18828a;
                        if (bVar.w()) {
                            throw bVar.p(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!bVar.w()) {
                            throw e10;
                        }
                        throw bVar.p(e10);
                    }
                } catch (Throwable th) {
                    bVar.w();
                    throw th;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f18036c + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d implements w {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w f18038c;

        d(w wVar) {
            this.f18038c = wVar;
        }

        @Override // w9.w
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b i() {
            return b.this;
        }

        @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            b bVar = b.this;
            w wVar = this.f18038c;
            bVar.v();
            try {
                try {
                    wVar.close();
                    z7.m mVar = z7.m.f18828a;
                    if (bVar.w()) {
                        throw bVar.p(null);
                    }
                } catch (IOException e10) {
                    if (!bVar.w()) {
                        throw e10;
                    }
                    throw bVar.p(e10);
                }
            } catch (Throwable th) {
                bVar.w();
                throw th;
            }
        }

        @Override // w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            kotlin.jvm.internal.k.f(sink, "sink");
            b bVar = b.this;
            w wVar = this.f18038c;
            bVar.v();
            try {
                try {
                    long jH0 = wVar.h0(sink, j10);
                    if (bVar.w()) {
                        throw bVar.p(null);
                    }
                    return jH0;
                } catch (IOException e10) {
                    if (bVar.w()) {
                        throw bVar.p(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th) {
                bVar.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f18038c + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f18027j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.k.e(conditionNewCondition, "newCondition(...)");
        f18028k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f18029l = millis;
        f18030m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long j10) {
        return this.f18034h - j10;
    }

    public final w A(w source) {
        kotlin.jvm.internal.k.f(source, "source");
        return new d(source);
    }

    public final IOException p(IOException iOException) {
        return x(iOException);
    }

    public final void v() {
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            f18026i.g(this, jH, zE);
        }
    }

    public final boolean w() {
        return f18026i.d(this);
    }

    protected IOException x(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final u z(u sink) {
        kotlin.jvm.internal.k.f(sink, "sink");
        return new c(sink);
    }

    protected void B() {
    }
}
