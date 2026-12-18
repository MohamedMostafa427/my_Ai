package okhttp3.internal.connection;

import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.jvm.internal.j;
import okhttp3.b0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.q;
import okhttp3.s;
import okhttp3.w;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f16161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.a f16162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f16163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f16164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.b f16165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f16166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b0 f16170j;

    public d(f connectionPool, okhttp3.a address, e call, q eventListener) {
        j.f(connectionPool, "connectionPool");
        j.f(address, "address");
        j.f(call, "call");
        j.f(eventListener, "eventListener");
        this.f16161a = connectionPool;
        this.f16162b = address;
        this.f16163c = call;
        this.f16164d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final RealConnection b(int i10, int i11, int i12, int i13, boolean z10) throws IOException {
        List listA;
        RealConnection realConnection;
        Socket socketY;
        if (this.f16163c.u()) {
            throw new IOException("Canceled");
        }
        RealConnection realConnectionN = this.f16163c.n();
        if (realConnectionN != null) {
            synchronized (realConnectionN) {
                try {
                    socketY = (realConnectionN.p() || !g(realConnectionN.z().a().l())) ? this.f16163c.y() : null;
                    m mVar = m.f18844a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f16163c.n() != null) {
                if (socketY == null) {
                    return realConnectionN;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (socketY != null) {
                l9.d.n(socketY);
            }
            this.f16164d.k(this.f16163c, realConnectionN);
        }
        this.f16167g = 0;
        this.f16168h = 0;
        this.f16169i = 0;
        if (this.f16161a.a(this.f16162b, this.f16163c, null, false)) {
            RealConnection realConnectionN2 = this.f16163c.n();
            j.c(realConnectionN2);
            this.f16164d.j(this.f16163c, realConnectionN2);
            return realConnectionN2;
        }
        b0 b0VarC = this.f16170j;
        try {
            if (b0VarC == null) {
                h.b bVar = this.f16165e;
                if (bVar != null) {
                    j.c(bVar);
                    if (bVar.b()) {
                        h.b bVar2 = this.f16165e;
                        j.c(bVar2);
                        b0VarC = bVar2.c();
                    }
                    realConnection = new RealConnection(this.f16161a, b0VarC);
                    this.f16163c.A(realConnection);
                    realConnection.f(i10, i11, i12, i13, z10, this.f16163c, this.f16164d);
                    this.f16163c.A(null);
                    this.f16163c.m().s().a(realConnection.z());
                    if (this.f16161a.a(this.f16162b, this.f16163c, listA, true)) {
                        RealConnection realConnectionN3 = this.f16163c.n();
                        j.c(realConnectionN3);
                        this.f16170j = b0VarC;
                        l9.d.n(realConnection.D());
                        this.f16164d.j(this.f16163c, realConnectionN3);
                        return realConnectionN3;
                    }
                    synchronized (realConnection) {
                        this.f16161a.e(realConnection);
                        this.f16163c.f(realConnection);
                        m mVar2 = m.f18844a;
                    }
                    this.f16164d.j(this.f16163c, realConnection);
                    return realConnection;
                }
                h hVar = this.f16166f;
                if (hVar == null) {
                    hVar = new h(this.f16162b, this.f16163c.m().s(), this.f16163c, this.f16164d);
                    this.f16166f = hVar;
                }
                h.b bVarC = hVar.c();
                this.f16165e = bVarC;
                listA = bVarC.a();
                if (this.f16163c.u()) {
                    throw new IOException("Canceled");
                }
                if (this.f16161a.a(this.f16162b, this.f16163c, listA, false)) {
                    RealConnection realConnectionN4 = this.f16163c.n();
                    j.c(realConnectionN4);
                    this.f16164d.j(this.f16163c, realConnectionN4);
                    return realConnectionN4;
                }
                b0VarC = bVarC.c();
                realConnection = new RealConnection(this.f16161a, b0VarC);
                this.f16163c.A(realConnection);
                realConnection.f(i10, i11, i12, i13, z10, this.f16163c, this.f16164d);
                this.f16163c.A(null);
                this.f16163c.m().s().a(realConnection.z());
                if (this.f16161a.a(this.f16162b, this.f16163c, listA, true)) {
                    RealConnection realConnectionN5 = this.f16163c.n();
                    j.c(realConnectionN5);
                    this.f16170j = b0VarC;
                    l9.d.n(realConnection.D());
                    this.f16164d.j(this.f16163c, realConnectionN5);
                    return realConnectionN5;
                }
                synchronized (realConnection) {
                    this.f16161a.e(realConnection);
                    this.f16163c.f(realConnection);
                    m mVar3 = m.f18844a;
                    this.f16164d.j(this.f16163c, realConnection);
                    return realConnection;
                }
            }
            j.c(b0VarC);
            this.f16170j = null;
            realConnection.f(i10, i11, i12, i13, z10, this.f16163c, this.f16164d);
            this.f16163c.A(null);
            this.f16163c.m().s().a(realConnection.z());
            if (this.f16161a.a(this.f16162b, this.f16163c, listA, true)) {
                RealConnection realConnectionN6 = this.f16163c.n();
                j.c(realConnectionN6);
                this.f16170j = b0VarC;
                l9.d.n(realConnection.D());
                this.f16164d.j(this.f16163c, realConnectionN6);
                return realConnectionN6;
            }
            synchronized (realConnection) {
                this.f16161a.e(realConnection);
                this.f16163c.f(realConnection);
                m mVar4 = m.f18844a;
                this.f16164d.j(this.f16163c, realConnection);
                return realConnection;
            }
        } catch (Throwable th2) {
            this.f16163c.A(null);
            throw th2;
        }
        listA = null;
        realConnection = new RealConnection(this.f16161a, b0VarC);
        this.f16163c.A(realConnection);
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
            if (this.f16170j == null) {
                h.b bVar = this.f16165e;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    h hVar = this.f16166f;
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
        if (this.f16167g > 1 || this.f16168h > 1 || this.f16169i > 0 || (realConnectionN = this.f16163c.n()) == null) {
            return null;
        }
        synchronized (realConnectionN) {
            if (realConnectionN.q() != 0) {
                return null;
            }
            if (l9.d.j(realConnectionN.z().a().l(), this.f16162b.l())) {
                return realConnectionN.z();
            }
            return null;
        }
    }

    public final p9.d a(w client, p9.g chain) {
        j.f(client, "client");
        j.f(chain, "chain");
        try {
            try {
                return c(chain.f(), chain.h(), chain.j(), client.x(), client.D(), !j.a(chain.i().g(), FirebasePerformance.HttpMethod.GET)).w(client, chain);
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
        return this.f16162b;
    }

    public final boolean e() {
        h hVar;
        if (this.f16167g == 0 && this.f16168h == 0 && this.f16169i == 0) {
            return false;
        }
        if (this.f16170j != null) {
            return true;
        }
        b0 b0VarF = f();
        if (b0VarF != null) {
            this.f16170j = b0VarF;
            return true;
        }
        h.b bVar = this.f16165e;
        if ((bVar == null || !bVar.b()) && (hVar = this.f16166f) != null) {
            return hVar.a();
        }
        return true;
    }

    public final boolean g(s url) {
        j.f(url, "url");
        s sVarL = this.f16162b.l();
        return url.n() == sVarL.n() && j.a(url.h(), sVarL.h());
    }

    public final void h(IOException e10) {
        j.f(e10, "e");
        this.f16170j = null;
        if ((e10 instanceof StreamResetException) && ((StreamResetException) e10).errorCode == ErrorCode.REFUSED_STREAM) {
            this.f16167g++;
        } else if (e10 instanceof ConnectionShutdownException) {
            this.f16168h++;
        } else {
            this.f16169i++;
        }
    }
}
