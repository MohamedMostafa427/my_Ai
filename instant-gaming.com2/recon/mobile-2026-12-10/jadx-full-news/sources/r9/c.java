package r9;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import okhttp3.Protocol;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.r;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import p9.i;
import w9.u;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p9.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f17161g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f17162h = l9.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List f17163i = l9.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RealConnection f17164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p9.g f17165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okhttp3.internal.http2.b f17166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f17167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Protocol f17168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f17169f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List a(x request) {
            k.f(request, "request");
            r rVarE = request.e();
            ArrayList arrayList = new ArrayList(rVarE.size() + 4);
            arrayList.add(new r9.a(r9.a.f17149g, request.g()));
            arrayList.add(new r9.a(r9.a.f17150h, i.f16659a.c(request.i())));
            String strD = request.d("Host");
            if (strD != null) {
                arrayList.add(new r9.a(r9.a.f17152j, strD));
            }
            arrayList.add(new r9.a(r9.a.f17151i, request.i().q()));
            int size = rVarE.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strF = rVarE.f(i10);
                Locale US = Locale.US;
                k.e(US, "US");
                String lowerCase = strF.toLowerCase(US);
                k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!c.f17162h.contains(lowerCase) || (k.a(lowerCase, "te") && k.a(rVarE.i(i10), "trailers"))) {
                    arrayList.add(new r9.a(lowerCase, rVarE.i(i10)));
                }
            }
            return arrayList;
        }

        public final z.a b(r headerBlock, Protocol protocol) throws ProtocolException {
            k.f(headerBlock, "headerBlock");
            k.f(protocol, "protocol");
            r.a aVar = new r.a();
            int size = headerBlock.size();
            p9.k kVarA = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strF = headerBlock.f(i10);
                String strI = headerBlock.i(i10);
                if (k.a(strF, ":status")) {
                    kVarA = p9.k.f16662d.a("HTTP/1.1 " + strI);
                } else if (!c.f17163i.contains(strF)) {
                    aVar.c(strF, strI);
                }
            }
            if (kVarA != null) {
                return new z.a().p(protocol).g(kVarA.f16664b).m(kVarA.f16665c).k(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private a() {
        }
    }

    public c(w client, RealConnection connection, p9.g chain, okhttp3.internal.http2.b http2Connection) {
        k.f(client, "client");
        k.f(connection, "connection");
        k.f(chain, "chain");
        k.f(http2Connection, "http2Connection");
        this.f17164a = connection;
        this.f17165b = chain;
        this.f17166c = http2Connection;
        List listY = client.y();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f17168e = listY.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // p9.d
    public void a() {
        d dVar = this.f17167d;
        k.c(dVar);
        dVar.n().close();
    }

    @Override // p9.d
    public void b(x request) throws IOException {
        k.f(request, "request");
        if (this.f17167d != null) {
            return;
        }
        this.f17167d = this.f17166c.K0(f17161g.a(request), request.a() != null);
        if (this.f17169f) {
            d dVar = this.f17167d;
            k.c(dVar);
            dVar.f(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        d dVar2 = this.f17167d;
        k.c(dVar2);
        w9.x xVarV = dVar2.v();
        long jH = this.f17165b.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xVarV.g(jH, timeUnit);
        d dVar3 = this.f17167d;
        k.c(dVar3);
        dVar3.E().g(this.f17165b.j(), timeUnit);
    }

    @Override // p9.d
    public w9.w c(z response) {
        k.f(response, "response");
        d dVar = this.f17167d;
        k.c(dVar);
        return dVar.p();
    }

    @Override // p9.d
    public void cancel() {
        this.f17169f = true;
        d dVar = this.f17167d;
        if (dVar != null) {
            dVar.f(ErrorCode.CANCEL);
        }
    }

    @Override // p9.d
    public z.a d(boolean z10) throws IOException {
        d dVar = this.f17167d;
        if (dVar == null) {
            throw new IOException("stream wasn't created");
        }
        z.a aVarB = f17161g.b(dVar.C(), this.f17168e);
        if (z10 && aVarB.h() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // p9.d
    public RealConnection e() {
        return this.f17164a;
    }

    @Override // p9.d
    public void f() {
        this.f17166c.flush();
    }

    @Override // p9.d
    public long g(z response) {
        k.f(response, "response");
        if (p9.e.b(response)) {
            return l9.d.v(response);
        }
        return 0L;
    }

    @Override // p9.d
    public u h(x request, long j10) {
        k.f(request, "request");
        d dVar = this.f17167d;
        k.c(dVar);
        return dVar.n();
    }
}
