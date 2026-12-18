package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import s9.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f16178f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o9.d f16181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f16182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConcurrentLinkedQueue f16183e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b extends o9.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // o9.a
        public long f() {
            return f.this.b(System.nanoTime());
        }
    }

    public f(o9.e taskRunner, int i10, long j10, TimeUnit timeUnit) {
        k.f(taskRunner, "taskRunner");
        k.f(timeUnit, "timeUnit");
        this.f16179a = i10;
        this.f16180b = timeUnit.toNanos(j10);
        this.f16181c = taskRunner.i();
        this.f16182d = new b(l9.d.f15531i + " ConnectionPool");
        this.f16183e = new ConcurrentLinkedQueue();
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j10).toString());
    }

    private final int d(RealConnection realConnection, long j10) {
        if (l9.d.f15530h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        List listN = realConnection.n();
        int i10 = 0;
        while (i10 < listN.size()) {
            Reference reference = (Reference) listN.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                k.d(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                j.f17352a.g().l("A connection to " + realConnection.z().a().l() + " was leaked. Did you forget to close a response body?", ((e.b) reference).a());
                listN.remove(i10);
                realConnection.C(true);
                if (listN.isEmpty()) {
                    realConnection.B(j10 - this.f16180b);
                    return 0;
                }
            }
        }
        return listN.size();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0033 A[SYNTHETIC] */
    public final boolean a(okhttp3.a address, e call, List list, boolean z10) {
        k.f(address, "address");
        k.f(call, "call");
        for (RealConnection connection : this.f16183e) {
            k.e(connection, "connection");
            synchronized (connection) {
                if (z10) {
                    try {
                        if (connection.v()) {
                            if (connection.t(address, list)) {
                                call.f(connection);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (connection.t(address, list)) {
                    call.f(connection);
                    return true;
                }
                m mVar = m.f18828a;
            }
        }
        return false;
    }

    public final long b(long j10) {
        int i10 = 0;
        long j11 = Long.MIN_VALUE;
        RealConnection realConnection = null;
        int i11 = 0;
        for (RealConnection connection : this.f16183e) {
            k.e(connection, "connection");
            synchronized (connection) {
                if (d(connection, j10) > 0) {
                    i11++;
                } else {
                    i10++;
                    long jO = j10 - connection.o();
                    if (jO > j11) {
                        realConnection = connection;
                        j11 = jO;
                    }
                    m mVar = m.f18828a;
                }
            }
        }
        long j12 = this.f16180b;
        if (j11 < j12 && i10 <= this.f16179a) {
            if (i10 > 0) {
                return j12 - j11;
            }
            if (i11 > 0) {
                return j12;
            }
            return -1L;
        }
        k.c(realConnection);
        synchronized (realConnection) {
            if (!realConnection.n().isEmpty()) {
                return 0L;
            }
            if (realConnection.o() + j11 != j10) {
                return 0L;
            }
            realConnection.C(true);
            this.f16183e.remove(realConnection);
            l9.d.n(realConnection.D());
            if (this.f16183e.isEmpty()) {
                this.f16181c.a();
            }
            return 0L;
        }
    }

    public final boolean c(RealConnection connection) {
        k.f(connection, "connection");
        if (l9.d.f15530h && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.p() && this.f16179a != 0) {
            o9.d.j(this.f16181c, this.f16182d, 0L, 2, null);
            return false;
        }
        connection.C(true);
        this.f16183e.remove(connection);
        if (this.f16183e.isEmpty()) {
            this.f16181c.a();
        }
        return true;
    }

    public final void e(RealConnection connection) {
        k.f(connection, "connection");
        if (!l9.d.f15530h || Thread.holdsLock(connection)) {
            this.f16183e.add(connection);
            o9.d.j(this.f16181c, this.f16182d, 0L, 2, null);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }
}
