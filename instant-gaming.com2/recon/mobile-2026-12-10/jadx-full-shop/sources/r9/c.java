package r9;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import okhttp3.Protocol;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.r;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import p9.i;
import p9.k;
import w9.u;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p9.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f17177g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f17178h = l9.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List f17179i = l9.d.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RealConnection f17180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p9.g f17181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okhttp3.internal.http2.b f17182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f17183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Protocol f17184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f17185f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List a(x request) {
            j.f(request, "request");
            r rVarE = request.e();
            ArrayList arrayList = new ArrayList(rVarE.size() + 4);
            arrayList.add(new r9.a(r9.a.f17165g, request.g()));
            arrayList.add(new r9.a(r9.a.f17166h, i.f16675a.c(request.i())));
            String strD = request.d("Host");
            if (strD != null) {
                arrayList.add(new r9.a(r9.a.f17168j, strD));
            }
            arrayList.add(new r9.a(r9.a.f17167i, request.i().r()));
            int size = rVarE.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strF = rVarE.f(i10);
                Locale US = Locale.US;
                j.e(US, "US");
                String lowerCase = strF.toLowerCase(US);
                j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!c.f17178h.contains(lowerCase) || (j.a(lowerCase, "te") && j.a(rVarE.i(i10), "trailers"))) {
                    arrayList.add(new r9.a(lowerCase, rVarE.i(i10)));
                }
            }
            return arrayList;
        }

        public final z.a b(r headerBlock, Protocol protocol) throws ProtocolException {
            j.f(headerBlock, "headerBlock");
            j.f(protocol, "protocol");
            r.a aVar = new r.a();
            int size = headerBlock.size();
            k kVarA = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strF = headerBlock.f(i10);
                String strI = headerBlock.i(i10);
                if (j.a(strF, ":status")) {
                    kVarA = k.f16678d.a("HTTP/1.1 " + strI);
                } else if (!c.f17179i.contains(strF)) {
                    aVar.c(strF, strI);
                }
            }
            if (kVarA != null) {
                return new z.a().p(protocol).g(kVarA.f16680b).m(kVarA.f16681c).k(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private a() {
        }
    }

    public c(w client, RealConnection connection, p9.g chain, okhttp3.internal.http2.b http2Connection) {
        j.f(client, "client");
        j.f(connection, "connection");
        j.f(chain, "chain");
        j.f(http2Connection, "http2Connection");
        this.f17180a = connection;
        this.f17181b = chain;
        this.f17182c = http2Connection;
        List listY = client.y();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f17184e = listY.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // p9.d
    public void a() {
        d dVar = this.f17183d;
        j.c(dVar);
        dVar.n().close();
    }

    @Override // p9.d
    public void b(x request) throws IOException {
        j.f(request, "request");
        if (this.f17183d != null) {
            return;
        }
        this.f17183d = this.f17182c.K0(f17177g.a(request), request.a() != null);
        if (this.f17185f) {
            d dVar = this.f17183d;
            j.c(dVar);
            dVar.f(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        d dVar2 = this.f17183d;
        j.c(dVar2);
        w9.x xVarV = dVar2.v();
        long jH = this.f17181b.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xVarV.g(jH, timeUnit);
        d dVar3 = this.f17183d;
        j.c(dVar3);
        dVar3.E().g(this.f17181b.j(), timeUnit);
    }

    @Override // p9.d
    public w9.w c(z response) {
        j.f(response, "response");
        d dVar = this.f17183d;
        j.c(dVar);
        return dVar.p();
    }

    @Override // p9.d
    public void cancel() {
        this.f17185f = true;
        d dVar = this.f17183d;
        if (dVar != null) {
            dVar.f(ErrorCode.CANCEL);
        }
    }

    @Override // p9.d
    public z.a d(boolean z10) throws IOException {
        d dVar = this.f17183d;
        if (dVar == null) {
            throw new IOException("stream wasn't created");
        }
        z.a aVarB = f17177g.b(dVar.C(), this.f17184e);
        if (z10 && aVarB.h() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // p9.d
    public RealConnection e() {
        return this.f17180a;
    }

    @Override // p9.d
    public void f() {
        this.f17182c.flush();
    }

    @Override // p9.d
    public long g(z response) {
        j.f(response, "response");
        if (p9.e.b(response)) {
            return l9.d.v(response);
        }
        return 0L;
    }

    @Override // p9.d
    public u h(x request, long j10) {
        j.f(request, "request");
        d dVar = this.f17183d;
        j.c(dVar);
        return dVar.n();
    }
}
