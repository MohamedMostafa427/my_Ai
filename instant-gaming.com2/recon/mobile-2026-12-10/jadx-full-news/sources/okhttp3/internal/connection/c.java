package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.k;
import okhttp3.a0;
import okhttp3.q;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;
import w9.l;
import w9.u;
import w9.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f16127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f16128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f16129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p9.d f16130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final RealConnection f16133g;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class a extends w9.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f16134c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16135e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f16136h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f16137i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ c f16138j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, u delegate, long j10) {
            super(delegate);
            k.f(delegate, "delegate");
            this.f16138j = cVar;
            this.f16134c = j10;
        }

        private final IOException a(IOException iOException) {
            if (this.f16135e) {
                return iOException;
            }
            this.f16135e = true;
            return this.f16138j.a(this.f16136h, false, true, iOException);
        }

        @Override // w9.f, w9.u, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f16137i) {
                return;
            }
            this.f16137i = true;
            long j10 = this.f16134c;
            if (j10 != -1 && this.f16136h != j10) {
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
            k.f(source, "source");
            if (this.f16137i) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f16134c;
            if (j11 == -1 || this.f16136h + j10 <= j11) {
                try {
                    super.r0(source, j10);
                    this.f16136h += j10;
                    return;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new ProtocolException("expected " + this.f16134c + " bytes but received " + (this.f16136h + j10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public final class b extends w9.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f16139c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f16140e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f16141h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f16142i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f16143j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ c f16144k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, w delegate, long j10) {
            super(delegate);
            k.f(delegate, "delegate");
            this.f16144k = cVar;
            this.f16139c = j10;
            this.f16141h = true;
            if (j10 == 0) {
                b(null);
            }
        }

        public final IOException b(IOException iOException) {
            if (this.f16142i) {
                return iOException;
            }
            this.f16142i = true;
            if (iOException == null && this.f16141h) {
                this.f16141h = false;
                this.f16144k.i().v(this.f16144k.g());
            }
            return this.f16144k.a(this.f16140e, true, false, iOException);
        }

        @Override // w9.g, w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f16143j) {
                return;
            }
            this.f16143j = true;
            try {
                super.close();
                b(null);
            } catch (IOException e10) {
                throw b(e10);
            }
        }

        @Override // w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            k.f(sink, "sink");
            if (this.f16143j) {
                throw new IllegalStateException("closed");
            }
            try {
                long jH0 = a().h0(sink, j10);
                if (this.f16141h) {
                    this.f16141h = false;
                    this.f16144k.i().v(this.f16144k.g());
                }
                if (jH0 == -1) {
                    b(null);
                    return -1L;
                }
                long j11 = this.f16140e + jH0;
                long j12 = this.f16139c;
                if (j12 != -1 && j11 > j12) {
                    throw new ProtocolException("expected " + this.f16139c + " bytes but received " + j11);
                }
                this.f16140e = j11;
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
        k.f(call, "call");
        k.f(eventListener, "eventListener");
        k.f(finder, "finder");
        k.f(codec, "codec");
        this.f16127a = call;
        this.f16128b = eventListener;
        this.f16129c = finder;
        this.f16130d = codec;
        this.f16133g = codec.e();
    }

    private final void t(IOException iOException) {
        this.f16132f = true;
        this.f16129c.h(iOException);
        this.f16130d.e().G(this.f16127a, iOException);
    }

    public final IOException a(long j10, boolean z10, boolean z11, IOException iOException) {
        if (iOException != null) {
            t(iOException);
        }
        if (z11) {
            if (iOException != null) {
                this.f16128b.r(this.f16127a, iOException);
            } else {
                this.f16128b.p(this.f16127a, j10);
            }
        }
        if (z10) {
            if (iOException != null) {
                this.f16128b.w(this.f16127a, iOException);
            } else {
                this.f16128b.u(this.f16127a, j10);
            }
        }
        return this.f16127a.v(this, z11, z10, iOException);
    }

    public final void b() {
        this.f16130d.cancel();
    }

    public final u c(x request, boolean z10) {
        k.f(request, "request");
        this.f16131e = z10;
        y yVarA = request.a();
        k.c(yVarA);
        long jA = yVarA.a();
        this.f16128b.q(this.f16127a);
        return new a(this, this.f16130d.h(request, jA), jA);
    }

    public final void d() {
        this.f16130d.cancel();
        this.f16127a.v(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f16130d.a();
        } catch (IOException e10) {
            this.f16128b.r(this.f16127a, e10);
            t(e10);
            throw e10;
        }
    }

    public final void f() throws IOException {
        try {
            this.f16130d.f();
        } catch (IOException e10) {
            this.f16128b.r(this.f16127a, e10);
            t(e10);
            throw e10;
        }
    }

    public final e g() {
        return this.f16127a;
    }

    public final RealConnection h() {
        return this.f16133g;
    }

    public final q i() {
        return this.f16128b;
    }

    public final d j() {
        return this.f16129c;
    }

    public final boolean k() {
        return this.f16132f;
    }

    public final boolean l() {
        return !k.a(this.f16129c.d().l().h(), this.f16133g.z().a().l().h());
    }

    public final boolean m() {
        return this.f16131e;
    }

    public final void n() {
        this.f16130d.e().y();
    }

    public final void o() {
        this.f16127a.v(this, true, false, null);
    }

    public final a0 p(z response) throws IOException {
        k.f(response, "response");
        try {
            String strP = z.p(response, "Content-Type", null, 2, null);
            long jG = this.f16130d.g(response);
            return new p9.h(strP, jG, l.b(new b(this, this.f16130d.c(response), jG)));
        } catch (IOException e10) {
            this.f16128b.w(this.f16127a, e10);
            t(e10);
            throw e10;
        }
    }

    public final z.a q(boolean z10) throws IOException {
        try {
            z.a aVarD = this.f16130d.d(z10);
            if (aVarD == null) {
                return aVarD;
            }
            aVarD.l(this);
            return aVarD;
        } catch (IOException e10) {
            this.f16128b.w(this.f16127a, e10);
            t(e10);
            throw e10;
        }
    }

    public final void r(z response) {
        k.f(response, "response");
        this.f16128b.x(this.f16127a, response);
    }

    public final void s() {
        this.f16128b.y(this.f16127a);
    }

    public final void u(x request) throws IOException {
        k.f(request, "request");
        try {
            this.f16128b.t(this.f16127a);
            this.f16130d.b(request);
            this.f16128b.s(this.f16127a, request);
        } catch (IOException e10) {
            this.f16128b.r(this.f16127a, e10);
            t(e10);
            throw e10;
        }
    }
}
