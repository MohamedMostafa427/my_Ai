package okhttp3.internal.connection;

import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.jvm.internal.k;
import okhttp3.b0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.q;
import okhttp3.s;
import okhttp3.w;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f16145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.a f16146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f16147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f16148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.b f16149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f16150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b0 f16154j;

    public d(f connectionPool, okhttp3.a address, e call, q eventListener) {
        k.f(connectionPool, "connectionPool");
        k.f(address, "address");
        k.f(call, "call");
        k.f(eventListener, "eventListener");
        this.f16145a = connectionPool;
        this.f16146b = address;
        this.f16147c = call;
        this.f16148d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final RealConnection b(int i10, int i11, int i12, int i13, boolean z10) throws IOException {
        List listA;
        RealConnection realConnection;
        Socket socketY;
        if (this.f16147c.u()) {
            throw new IOException("Canceled");
        }
        RealConnection realConnectionN = this.f16147c.n();
        if (realConnectionN != null) {
            synchronized (realConnectionN) {
                try {
                    socketY = (realConnectionN.p() || !g(realConnectionN.z().a().l())) ? this.f16147c.y() : null;
                    m mVar = m.f18828a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f16147c.n() != null) {
                if (socketY == null) {
                    return realConnectionN;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (socketY != null) {
                l9.d.n(socketY);
            }
            this.f16148d.k(this.f16147c, realConnectionN);
        }
        this.f16151g = 0;
        this.f16152h = 0;
        this.f16153i = 0;
        if (this.f16145a.a(this.f16146b, this.f16147c, null, false)) {
            RealConnection realConnectionN2 = this.f16147c.n();
            k.c(realConnectionN2);
            this.f16148d.j(this.f16147c, realConnectionN2);
            return realConnectionN2;
        }
        b0 b0VarC = this.f16154j;
        try {
            if (b0VarC == null) {
                h.b bVar = this.f16149e;
                if (bVar != null) {
                    k.c(bVar);
                    if (bVar.b()) {
                        h.b bVar2 = this.f16149e;
                        k.c(bVar2);
                        b0VarC = bVar2.c();
                    }
                    realConnection = new RealConnection(this.f16145a, b0VarC);
                    this.f16147c.A(realConnection);
                    realConnection.f(i10, i11, i12, i13, z10, this.f16147c, this.f16148d);
                    this.f16147c.A(null);
                    this.f16147c.m().s().a(realConnection.z());
                    if (this.f16145a.a(this.f16146b, this.f16147c, listA, true)) {
                        RealConnection realConnectionN3 = this.f16147c.n();
                        k.c(realConnectionN3);
                        this.f16154j = b0VarC;
                        l9.d.n(realConnection.D());
                        this.f16148d.j(this.f16147c, realConnectionN3);
                        return realConnectionN3;
                    }
                    synchronized (realConnection) {
                        this.f16145a.e(realConnection);
                        this.f16147c.f(realConnection);
                        m mVar2 = m.f18828a;
                    }
                    this.f16148d.j(this.f16147c, realConnection);
                    return realConnection;
                }
                h hVar = this.f16150f;
                if (hVar == null) {
                    hVar = new h(this.f16146b, this.f16147c.m().s(), this.f16147c, this.f16148d);
                    this.f16150f = hVar;
                }
                h.b bVarC = hVar.c();
                this.f16149e = bVarC;
                listA = bVarC.a();
                if (this.f16147c.u()) {
                    throw new IOException("Canceled");
                }
                if (this.f16145a.a(this.f16146b, this.f16147c, listA, false)) {
                    RealConnection realConnectionN4 = this.f16147c.n();
                    k.c(realConnectionN4);
                    this.f16148d.j(this.f16147c, realConnectionN4);
                    return realConnectionN4;
                }
                b0VarC = bVarC.c();
                realConnection = new RealConnection(this.f16145a, b0VarC);
                this.f16147c.A(realConnection);
                realConnection.f(i10, i11, i12, i13, z10, this.f16147c, this.f16148d);
                this.f16147c.A(null);
                this.f16147c.m().s().a(realConnection.z());
                if (this.f16145a.a(this.f16146b, this.f16147c, listA, true)) {
                    RealConnection realConnectionN5 = this.f16147c.n();
                    k.c(realConnectionN5);
                    this.f16154j = b0VarC;
                    l9.d.n(realConnection.D());
                    this.f16148d.j(this.f16147c, realConnectionN5);
                    return realConnectionN5;
                }
                synchronized (realConnection) {
                    this.f16145a.e(realConnection);
                    this.f16147c.f(realConnection);
                    m mVar3 = m.f18828a;
                    this.f16148d.j(this.f16147c, realConnection);
                    return realConnection;
                }
            }
            k.c(b0VarC);
            this.f16154j = null;
            realConnection.f(i10, i11, i12, i13, z10, this.f16147c, this.f16148d);
            this.f16147c.A(null);
            this.f16147c.m().s().a(realConnection.z());
            if (this.f16145a.a(this.f16146b, this.f16147c, listA, true)) {
                RealConnection realConnectionN6 = this.f16147c.n();
                k.c(realConnectionN6);
                this.f16154j = b0VarC;
                l9.d.n(realConnection.D());
                this.f16148d.j(this.f16147c, realConnectionN6);
                return realConnectionN6;
            }
            synchronized (realConnection) {
                this.f16145a.e(realConnection);
                this.f16147c.f(realConnection);
                m mVar4 = m.f18828a;
                this.f16148d.j(this.f16147c, realConnection);
                return realConnection;
            }
        } catch (Throwable th2) {
            this.f16147c.A(null);
            throw th2;
        }
        listA = null;
        realConnection = new RealConnection(this.f16145a, b0VarC);
        this.f16147c.A(realConnection);
    }

    private final RealConnection c(int i10, int i11, int i12, int i13, boolean z10, boolean z11) throws IOException {
        while (true) {
            RealConnection realConnectionB = b(i10, i11, i12, i13, z10);
            boolean z12 = z10;
            int i14 = i13;
            int i15 = i12;
            int i16 = i11;
            int i17 = i10;
            if (realConnectionB.u(z11)) {
                return realConnectionB;
            }
            realConnectionB.y();
            if (this.f16154j == null) {
                h.b bVar = this.f16149e;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    h hVar = this.f16150f;
                    if (!(hVar != null ? hVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
            i10 = i17;
            i11 = i16;
            i12 = i15;
            i13 = i14;
            z10 = z12;
        }
    }

    private final b0 f() {
        RealConnection realConnectionN;
        if (this.f16151g > 1 || this.f16152h > 1 || this.f16153i > 0 || (realConnectionN = this.f16147c.n()) == null) {
            return null;
        }
        synchronized (realConnectionN) {
            if (realConnectionN.q() != 0) {
                return null;
            }
            if (l9.d.j(realConnectionN.z().a().l(), this.f16146b.l())) {
                return realConnectionN.z();
            }
            return null;
        }
    }

    public final p9.d a(w client, p9.g chain) {
        k.f(client, "client");
        k.f(chain, "chain");
        try {
            try {
                return c(chain.f(), chain.h(), chain.j(), client.x(), client.D(), !k.a(chain.i().g(), FirebasePerformance.HttpMethod.GET)).w(client, chain);
            } catch (IOException e10) {
                e = e10;
                IOException iOException = e;
                h(iOException);
                throw new RouteException(iOException);
            } catch (RouteException e11) {
                e = e11;
                RouteException routeException = e;
                h(routeException.c());
                throw routeException;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (RouteException e13) {
            e = e13;
        }
    }

    public final okhttp3.a d() {
        return this.f16146b;
    }

    public final boolean e() {
        h hVar;
        if (this.f16151g == 0 && this.f16152h == 0 && this.f16153i == 0) {
            return false;
        }
        if (this.f16154j != null) {
            return true;
        }
        b0 b0VarF = f();
        if (b0VarF != null) {
            this.f16154j = b0VarF;
            return true;
        }
        h.b bVar = this.f16149e;
        if ((bVar == null || !bVar.b()) && (hVar = this.f16150f) != null) {
            return hVar.a();
        }
        return true;
    }

    public final boolean g(s url) {
        k.f(url, "url");
        s sVarL = this.f16146b.l();
        return url.m() == sVarL.m() && k.a(url.h(), sVarL.h());
    }

    public final void h(IOException e10) {
        k.f(e10, "e");
        this.f16154j = null;
        if ((e10 instanceof StreamResetException) && ((StreamResetException) e10).errorCode == ErrorCode.REFUSED_STREAM) {
            this.f16151g++;
        } else if (e10 instanceof ConnectionShutdownException) {
            this.f16152h++;
        } else {
            this.f16153i++;
        }
    }
}
