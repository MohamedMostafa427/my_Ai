package q9;

import com.google.android.gms.common.api.Api;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import okhttp3.internal.connection.RealConnection;
import okhttp3.m;
import okhttp3.r;
import okhttp3.s;
import okhttp3.w;
import okhttp3.z;
import p9.i;
import p9.k;
import w9.h;
import w9.u;
import w9.x;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements p9.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f17034h = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f17035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RealConnection f17036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w9.e f17037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w9.d f17038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q9.a f17040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f17041g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private abstract class a implements w9.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f17042a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17043c;

        public a() {
            this.f17042a = new h(b.this.f17037c.i());
        }

        protected final boolean a() {
            return this.f17043c;
        }

        public final void b() {
            if (b.this.f17039e == 6) {
                return;
            }
            if (b.this.f17039e == 5) {
                b.this.r(this.f17042a);
                b.this.f17039e = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.f17039e);
            }
        }

        protected final void d(boolean z10) {
            this.f17043c = z10;
        }

        @Override // w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            j.f(sink, "sink");
            try {
                return b.this.f17037c.h0(sink, j10);
            } catch (IOException e10) {
                b.this.e().y();
                b();
                throw e10;
            }
        }

        @Override // w9.w
        public x i() {
            return this.f17042a;
        }
    }

    /* JADX INFO: renamed from: q9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class C0233b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f17045a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17046c;

        public C0233b() {
            this.f17045a = new h(b.this.f17038d.i());
        }

        @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f17046c) {
                return;
            }
            this.f17046c = true;
            b.this.f17038d.S("0\r\n\r\n");
            b.this.r(this.f17045a);
            b.this.f17039e = 3;
        }

        @Override // w9.u, java.io.Flushable
        public synchronized void flush() {
            if (this.f17046c) {
                return;
            }
            b.this.f17038d.flush();
        }

        @Override // w9.u
        public x i() {
            return this.f17045a;
        }

        @Override // w9.u
        public void r0(w9.c source, long j10) {
            j.f(source, "source");
            if (this.f17046c) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            b.this.f17038d.a0(j10);
            b.this.f17038d.S("\r\n");
            b.this.f17038d.r0(source, j10);
            b.this.f17038d.S("\r\n");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class c extends a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final s f17048h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f17049i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f17050j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ b f17051k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, s url) {
            super();
            j.f(url, "url");
            this.f17051k = bVar;
            this.f17048h = url;
            this.f17049i = -1L;
            this.f17050j = true;
        }

        private final void e() throws ProtocolException {
            if (this.f17049i != -1) {
                this.f17051k.f17037c.k0();
            }
            try {
                this.f17049i = this.f17051k.f17037c.D0();
                String string = kotlin.text.f.M0(this.f17051k.f17037c.k0()).toString();
                if (this.f17049i < 0 || (string.length() > 0 && !kotlin.text.f.L(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f17049i + string + '\"');
                }
                if (this.f17049i == 0) {
                    this.f17050j = false;
                    b bVar = this.f17051k;
                    bVar.f17041g = bVar.f17040f.a();
                    w wVar = this.f17051k.f17035a;
                    j.c(wVar);
                    m mVarM = wVar.m();
                    s sVar = this.f17048h;
                    r rVar = this.f17051k.f17041g;
                    j.c(rVar);
                    p9.e.f(mVarM, sVar, rVar);
                    b();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f17050j && !l9.d.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.f17051k.e().y();
                b();
            }
            d(true);
        }

        @Override // q9.b.a, w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            j.f(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (!this.f17050j) {
                return -1L;
            }
            long j11 = this.f17049i;
            if (j11 == 0 || j11 == -1) {
                e();
                if (!this.f17050j) {
                    return -1L;
                }
            }
            long jH0 = super.h0(sink, Math.min(j10, this.f17049i));
            if (jH0 != -1) {
                this.f17049i -= jH0;
                return jH0;
            }
            this.f17051k.e().y();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d {
        public /* synthetic */ d(kotlin.jvm.internal.f fVar) {
            this();
        }

        private d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class e extends a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f17052h;

        public e(long j10) {
            super();
            this.f17052h = j10;
            if (j10 == 0) {
                b();
            }
        }

        @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f17052h != 0 && !l9.d.s(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.e().y();
                b();
            }
            d(true);
        }

        @Override // q9.b.a, w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            j.f(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f17052h;
            if (j11 == 0) {
                return -1L;
            }
            long jH0 = super.h0(sink, Math.min(j11, j10));
            if (jH0 == -1) {
                b.this.e().y();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                b();
                throw protocolException;
            }
            long j12 = this.f17052h - jH0;
            this.f17052h = j12;
            if (j12 == 0) {
                b();
            }
            return jH0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class f implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f17054a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f17055c;

        public f() {
            this.f17054a = new h(b.this.f17038d.i());
        }

        @Override // w9.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f17055c) {
                return;
            }
            this.f17055c = true;
            b.this.r(this.f17054a);
            b.this.f17039e = 3;
        }

        @Override // w9.u, java.io.Flushable
        public void flush() {
            if (this.f17055c) {
                return;
            }
            b.this.f17038d.flush();
        }

        @Override // w9.u
        public x i() {
            return this.f17054a;
        }

        @Override // w9.u
        public void r0(w9.c source, long j10) {
            j.f(source, "source");
            if (this.f17055c) {
                throw new IllegalStateException("closed");
            }
            l9.d.l(source.size(), 0L, j10);
            b.this.f17038d.r0(source, j10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class g extends a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f17057h;

        public g() {
            super();
        }

        @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.f17057h) {
                b();
            }
            d(true);
        }

        @Override // q9.b.a, w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            j.f(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (this.f17057h) {
                return -1L;
            }
            long jH0 = super.h0(sink, j10);
            if (jH0 != -1) {
                return jH0;
            }
            this.f17057h = true;
            b();
            return -1L;
        }
    }

    public b(w wVar, RealConnection connection, w9.e source, w9.d sink) {
        j.f(connection, "connection");
        j.f(source, "source");
        j.f(sink, "sink");
        this.f17035a = wVar;
        this.f17036b = connection;
        this.f17037c = source;
        this.f17038d = sink;
        this.f17040f = new q9.a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(h hVar) {
        x xVarI = hVar.i();
        hVar.j(x.f18106e);
        xVarI.a();
        xVarI.b();
    }

    private final boolean s(okhttp3.x xVar) {
        return kotlin.text.f.A("chunked", xVar.d("Transfer-Encoding"), true);
    }

    private final boolean t(z zVar) {
        return kotlin.text.f.A("chunked", z.p(zVar, "Transfer-Encoding", null, 2, null), true);
    }

    private final u u() {
        if (this.f17039e == 1) {
            this.f17039e = 2;
            return new C0233b();
        }
        throw new IllegalStateException(("state: " + this.f17039e).toString());
    }

    private final w9.w v(s sVar) {
        if (this.f17039e == 4) {
            this.f17039e = 5;
            return new c(this, sVar);
        }
        throw new IllegalStateException(("state: " + this.f17039e).toString());
    }

    private final w9.w w(long j10) {
        if (this.f17039e == 4) {
            this.f17039e = 5;
            return new e(j10);
        }
        throw new IllegalStateException(("state: " + this.f17039e).toString());
    }

    private final u x() {
        if (this.f17039e == 1) {
            this.f17039e = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f17039e).toString());
    }

    private final w9.w y() {
        if (this.f17039e == 4) {
            this.f17039e = 5;
            e().y();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f17039e).toString());
    }

    public final void A(r headers, String requestLine) {
        j.f(headers, "headers");
        j.f(requestLine, "requestLine");
        if (this.f17039e != 0) {
            throw new IllegalStateException(("state: " + this.f17039e).toString());
        }
        this.f17038d.S(requestLine).S("\r\n");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f17038d.S(headers.f(i10)).S(": ").S(headers.i(i10)).S("\r\n");
        }
        this.f17038d.S("\r\n");
        this.f17039e = 1;
    }

    @Override // p9.d
    public void a() {
        this.f17038d.flush();
    }

    @Override // p9.d
    public void b(okhttp3.x request) {
        j.f(request, "request");
        i iVar = i.f16675a;
        Proxy.Type type = e().z().b().type();
        j.e(type, "connection.route().proxy.type()");
        A(request.e(), iVar.a(request, type));
    }

    @Override // p9.d
    public w9.w c(z response) {
        j.f(response, "response");
        if (!p9.e.b(response)) {
            return w(0L);
        }
        if (t(response)) {
            return v(response.Z().i());
        }
        long jV = l9.d.v(response);
        return jV != -1 ? w(jV) : y();
    }

    @Override // p9.d
    public void cancel() {
        e().d();
    }

    @Override // p9.d
    public z.a d(boolean z10) {
        int i10 = this.f17039e;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.f17039e).toString());
        }
        try {
            k kVarA = k.f16678d.a(this.f17040f.b());
            z.a aVarK = new z.a().p(kVarA.f16679a).g(kVarA.f16680b).m(kVarA.f16681c).k(this.f17040f.a());
            if (z10 && kVarA.f16680b == 100) {
                return null;
            }
            int i11 = kVarA.f16680b;
            if (i11 == 100) {
                this.f17039e = 3;
                return aVarK;
            }
            if (102 > i11 || i11 >= 200) {
                this.f17039e = 4;
                return aVarK;
            }
            this.f17039e = 3;
            return aVarK;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + e().z().a().l().p(), e10);
        }
    }

    @Override // p9.d
    public RealConnection e() {
        return this.f17036b;
    }

    @Override // p9.d
    public void f() {
        this.f17038d.flush();
    }

    @Override // p9.d
    public long g(z response) {
        j.f(response, "response");
        if (!p9.e.b(response)) {
            return 0L;
        }
        if (t(response)) {
            return -1L;
        }
        return l9.d.v(response);
    }

    @Override // p9.d
    public u h(okhttp3.x request, long j10) throws ProtocolException {
        j.f(request, "request");
        if (request.a() != null && request.a().f()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(request)) {
            return u();
        }
        if (j10 != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public final void z(z response) {
        j.f(response, "response");
        long jV = l9.d.v(response);
        if (jV == -1) {
            return;
        }
        w9.w wVarW = w(jV);
        l9.d.L(wVarW, Api.BaseClientBuilder.API_PRIORITY_OTHER, TimeUnit.MILLISECONDS);
        wVarW.close();
    }
}
