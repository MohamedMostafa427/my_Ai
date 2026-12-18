package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.j;
import okhttp3.a0;
import okhttp3.q;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;
import w9.l;
import w9.u;
import w9.w;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f16143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f16144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f16145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p9.d f16146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final RealConnection f16149g;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class a extends w9.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f16150c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16151e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f16152h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f16153i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ c f16154j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, u delegate, long j10) {
            super(delegate);
            j.f(delegate, "delegate");
            this.f16154j = cVar;
            this.f16150c = j10;
        }

        private final IOException a(IOException iOException) {
            if (this.f16151e) {
                return iOException;
            }
            this.f16151e = true;
            return this.f16154j.a(this.f16152h, false, true, iOException);
        }

        @Override // w9.f, w9.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f16153i) {
                return;
            }
            this.f16153i = true;
            long j10 = this.f16150c;
            if (j10 != -1 && this.f16152h != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // w9.f, w9.u, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // w9.f, w9.u
        public void r0(w9.c source, long j10) throws IOException {
            j.f(source, "source");
            if (this.f16153i) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f16150c;
            if (j11 == -1 || this.f16152h + j10 <= j11) {
                try {
                    super.r0(source, j10);
                    this.f16152h += j10;
                    return;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new ProtocolException("expected " + this.f16150c + " bytes but received " + (this.f16152h + j10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public final class b extends w9.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f16155c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f16156e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f16157h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f16158i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f16159j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ c f16160k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, w delegate, long j10) {
            super(delegate);
            j.f(delegate, "delegate");
            this.f16160k = cVar;
            this.f16155c = j10;
            this.f16157h = true;
            if (j10 == 0) {
                b(null);
            }
        }

        public final IOException b(IOException iOException) {
            if (this.f16158i) {
                return iOException;
            }
            this.f16158i = true;
            if (iOException == null && this.f16157h) {
                this.f16157h = false;
                this.f16160k.i().v(this.f16160k.g());
            }
            return this.f16160k.a(this.f16156e, true, false, iOException);
        }

        @Override // w9.g, w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f16159j) {
                return;
            }
            this.f16159j = true;
            try {
                super.close();
                b(null);
            } catch (IOException e10) {
                throw b(e10);
            }
        }

        @Override // w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            j.f(sink, "sink");
            if (this.f16159j) {
                throw new IllegalStateException("closed");
            }
            try {
                long jH0 = a().h0(sink, j10);
                if (this.f16157h) {
                    this.f16157h = false;
                    this.f16160k.i().v(this.f16160k.g());
                }
                if (jH0 == -1) {
                    b(null);
                    return -1L;
                }
                long j11 = this.f16156e + jH0;
                long j12 = this.f16155c;
                if (j12 != -1 && j11 > j12) {
                    throw new ProtocolException("expected " + this.f16155c + " bytes but received " + j11);
                }
                this.f16156e = j11;
                if (j11 == j12) {
                    b(null);
                }
                return jH0;
            } catch (IOException e10) {
                throw b(e10);
            }
        }
    }

    public c(e call, q eventListener, d finder, p9.d codec) {
        j.f(call, "call");
        j.f(eventListener, "eventListener");
        j.f(finder, "finder");
        j.f(codec, "codec");
        this.f16143a = call;
        this.f16144b = eventListener;
        this.f16145c = finder;
        this.f16146d = codec;
        this.f16149g = codec.e();
    }

    private final void t(IOException iOException) {
        this.f16148f = true;
        this.f16145c.h(iOException);
        this.f16146d.e().G(this.f16143a, iOException);
    }

    public final IOException a(long j10, boolean z10, boolean z11, IOException iOException) {
        if (iOException != null) {
            t(iOException);
        }
        if (z11) {
            if (iOException != null) {
                this.f16144b.r(this.f16143a, iOException);
            } else {
                this.f16144b.p(this.f16143a, j10);
            }
        }
        if (z10) {
            if (iOException != null) {
                this.f16144b.w(this.f16143a, iOException);
            } else {
                this.f16144b.u(this.f16143a, j10);
            }
        }
        return this.f16143a.v(this, z11, z10, iOException);
    }

    public final void b() {
        this.f16146d.cancel();
    }

    public final u c(x request, boolean z10) {
        j.f(request, "request");
        this.f16147e = z10;
        y yVarA = request.a();
        j.c(yVarA);
        long jA = yVarA.a();
        this.f16144b.q(this.f16143a);
        return new a(this, this.f16146d.h(request, jA), jA);
    }

    public final void d() {
        this.f16146d.cancel();
        this.f16143a.v(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f16146d.a();
        } catch (IOException e10) {
            this.f16144b.r(this.f16143a, e10);
            t(e10);
            throw e10;
        }
    }

    public final void f() throws IOException {
        try {
            this.f16146d.f();
        } catch (IOException e10) {
            this.f16144b.r(this.f16143a, e10);
            t(e10);
            throw e10;
        }
    }

    public final e g() {
        return this.f16143a;
    }

    public final RealConnection h() {
        return this.f16149g;
    }

    public final q i() {
        return this.f16144b;
    }

    public final d j() {
        return this.f16145c;
    }

    public final boolean k() {
        return this.f16148f;
    }

    public final boolean l() {
        return !j.a(this.f16145c.d().l().h(), this.f16149g.z().a().l().h());
    }

    public final boolean m() {
        return this.f16147e;
    }

    public final void n() {
        this.f16146d.e().y();
    }

    public final void o() {
        this.f16143a.v(this, true, false, null);
    }

    public final a0 p(z response) throws IOException {
        j.f(response, "response");
        try {
            String strP = z.p(response, "Content-Type", null, 2, null);
            long jG = this.f16146d.g(response);
            return new p9.h(strP, jG, l.b(new b(this, this.f16146d.c(response), jG)));
        } catch (IOException e10) {
            this.f16144b.w(this.f16143a, e10);
            t(e10);
            throw e10;
        }
    }

    public final z.a q(boolean z10) throws IOException {
        try {
            z.a aVarD = this.f16146d.d(z10);
            if (aVarD == null) {
                return aVarD;
            }
            aVarD.l(this);
            return aVarD;
        } catch (IOException e10) {
            this.f16144b.w(this.f16143a, e10);
            t(e10);
            throw e10;
        }
    }

    public final void r(z response) {
        j.f(response, "response");
        this.f16144b.x(this.f16143a, response);
    }

    public final void s() {
        this.f16144b.y(this.f16143a);
    }

    public final void u(x request) throws IOException {
        j.f(request, "request");
        try {
            this.f16144b.t(this.f16143a);
            this.f16146d.b(request);
            this.f16144b.s(this.f16143a, request);
        } catch (IOException e10) {
            this.f16144b.r(this.f16143a, e10);
            t(e10);
            throw e10;
        }
    }
}
