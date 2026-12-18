package okhttp3.internal.http2;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.common.api.Api;
import com.google.firebase.perf.util.Constants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import okio.ByteString;
import r9.g;
import w9.e;
import w9.w;
import w9.x;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f16319i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f16320j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f16321a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f16322c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f16323e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final okhttp3.internal.http2.a.C0212a f16324h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final Logger a() {
            return c.f16320j;
        }

        public final int b(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i12 + " > remaining length " + i10);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.http2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface InterfaceC0217c {
        void a(boolean z10, g gVar);

        void b();

        void c(boolean z10, int i10, int i11, List list);

        void d(int i10, long j10);

        void g(boolean z10, int i10, int i11);

        void h(int i10, int i11, int i12, boolean z10);

        void i(int i10, ErrorCode errorCode);

        void k(boolean z10, int i10, e eVar, int i11);

        void l(int i10, int i11, List list);

        void m(int i10, ErrorCode errorCode, ByteString byteString);
    }

    static {
        Logger logger = Logger.getLogger(r9.b.class.getName());
        j.e(logger, "getLogger(Http2::class.java.name)");
        f16320j = logger;
    }

    public c(e source, boolean z10) {
        j.f(source, "source");
        this.f16321a = source;
        this.f16322c = z10;
        b bVar = new b(source);
        this.f16323e = bVar;
        this.f16324h = new okhttp3.internal.http2.a.C0212a(bVar, BlockstoreClient.MAX_SIZE, 0, 4, null);
    }

    private final void E(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i12 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i11 & 1) != 0) {
            if (i10 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            interfaceC0217c.b();
            return;
        }
        if (i10 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i10);
        }
        g gVar = new g();
        r8.d dVarJ = r8.g.j(r8.g.k(0, i10), 6);
        int iC = dVarJ.c();
        int iF = dVarJ.f();
        int iG = dVarJ.g();
        if ((iG > 0 && iC <= iF) || (iG < 0 && iF <= iC)) {
            while (true) {
                int iE = l9.d.e(this.f16321a.readShort(), 65535);
                int i13 = this.f16321a.readInt();
                if (iE != 2) {
                    if (iE == 3) {
                        iE = 4;
                    } else if (iE != 4) {
                        if (iE == 5 && (i13 < 16384 || i13 > 16777215)) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i13);
                        }
                    } else {
                        if (i13 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iE = 7;
                    }
                } else if (i13 != 0 && i13 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                gVar.h(iE, i13);
                if (iC != iF) {
                    iC += iG;
                }
            }
        }
        interfaceC0217c.a(false, gVar);
    }

    private final void F(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i10);
        }
        long jF = l9.d.f(this.f16321a.readInt(), 2147483647L);
        if (jF == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        interfaceC0217c.d(i12, jF);
    }

    private final void e(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iD = (i11 & 8) != 0 ? l9.d.d(this.f16321a.readByte(), Constants.MAX_HOST_LENGTH) : 0;
        interfaceC0217c.k(z10, i12, this.f16321a, f16319i.b(i10, i11, iD));
        this.f16321a.skip(iD);
    }

    private final void f(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i10 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i13 = this.f16321a.readInt();
        int i14 = this.f16321a.readInt();
        int i15 = i10 - 8;
        ErrorCode errorCodeA = ErrorCode.f16213a.a(i14);
        if (errorCodeA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i14);
        }
        ByteString byteStringU = ByteString.f16536h;
        if (i15 > 0) {
            byteStringU = this.f16321a.u(i15);
        }
        interfaceC0217c.m(i13, errorCodeA, byteStringU);
    }

    private final List k(int i10, int i11, int i12, int i13) throws IOException {
        this.f16323e.e(i10);
        b bVar = this.f16323e;
        bVar.f(bVar.a());
        this.f16323e.k(i11);
        this.f16323e.d(i12);
        this.f16323e.n(i13);
        this.f16324h.k();
        return this.f16324h.e();
    }

    private final void n(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        int iD = (i11 & 8) != 0 ? l9.d.d(this.f16321a.readByte(), Constants.MAX_HOST_LENGTH) : 0;
        if ((i11 & 32) != 0) {
            p(interfaceC0217c, i12);
            i10 -= 5;
        }
        interfaceC0217c.c(z10, i12, -1, k(f16319i.b(i10, i11, iD), iD, i11, i12));
    }

    private final void o(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i10 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        interfaceC0217c.g((i11 & 1) != 0, this.f16321a.readInt(), this.f16321a.readInt());
    }

    private final void p(InterfaceC0217c interfaceC0217c, int i10) {
        int i11 = this.f16321a.readInt();
        interfaceC0217c.h(i10, i11 & Api.BaseClientBuilder.API_PRIORITY_OTHER, l9.d.d(this.f16321a.readByte(), Constants.MAX_HOST_LENGTH) + 1, (Integer.MIN_VALUE & i11) != 0);
    }

    private final void x(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i10 == 5) {
            if (i12 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            p(interfaceC0217c, i12);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i10 + " != 5");
        }
    }

    private final void y(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iD = (i11 & 8) != 0 ? l9.d.d(this.f16321a.readByte(), Constants.MAX_HOST_LENGTH) : 0;
        interfaceC0217c.l(i12, this.f16321a.readInt() & Api.BaseClientBuilder.API_PRIORITY_OTHER, k(f16319i.b(i10 - 4, i11, iD), iD, i11, i12));
    }

    private final void z(InterfaceC0217c interfaceC0217c, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i10 + " != 4");
        }
        if (i12 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i13 = this.f16321a.readInt();
        ErrorCode errorCodeA = ErrorCode.f16213a.a(i13);
        if (errorCodeA != null) {
            interfaceC0217c.i(i12, errorCodeA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i13);
    }

    public final boolean b(boolean z10, InterfaceC0217c handler) throws IOException {
        j.f(handler, "handler");
        try {
            this.f16321a.B0(9L);
            int iJ = l9.d.J(this.f16321a);
            if (iJ > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iJ);
            }
            int iD = l9.d.d(this.f16321a.readByte(), Constants.MAX_HOST_LENGTH);
            int iD2 = l9.d.d(this.f16321a.readByte(), Constants.MAX_HOST_LENGTH);
            int i10 = this.f16321a.readInt() & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            Logger logger = f16320j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(r9.b.f17172a.c(true, i10, iJ, iD, iD2));
            }
            if (z10 && iD != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + r9.b.f17172a.b(iD));
            }
            switch (iD) {
                case 0:
                    e(handler, iJ, iD2, i10);
                    return true;
                case 1:
                    n(handler, iJ, iD2, i10);
                    return true;
                case 2:
                    x(handler, iJ, iD2, i10);
                    return true;
                case 3:
                    z(handler, iJ, iD2, i10);
                    return true;
                case 4:
                    E(handler, iJ, iD2, i10);
                    return true;
                case 5:
                    y(handler, iJ, iD2, i10);
                    return true;
                case 6:
                    o(handler, iJ, iD2, i10);
                    return true;
                case 7:
                    f(handler, iJ, iD2, i10);
                    return true;
                case 8:
                    F(handler, iJ, iD2, i10);
                    return true;
                default:
                    this.f16321a.skip(iJ);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f16321a.close();
    }

    public final void d(InterfaceC0217c handler) throws IOException {
        j.f(handler, "handler");
        if (this.f16322c) {
            if (!b(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        e eVar = this.f16321a;
        ByteString byteString = r9.b.f17173b;
        ByteString byteStringU = eVar.u(byteString.t());
        Logger logger = f16320j;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(l9.d.t("<< CONNECTION " + byteStringU.k(), new Object[0]));
        }
        if (j.a(byteString, byteStringU)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + byteStringU.w());
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f16325a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16326c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16327e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f16328h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f16329i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f16330j;

        public b(e source) {
            j.f(source, "source");
            this.f16325a = source;
        }

        private final void b() throws IOException {
            int i10 = this.f16328h;
            int iJ = l9.d.J(this.f16325a);
            this.f16329i = iJ;
            this.f16326c = iJ;
            int iD = l9.d.d(this.f16325a.readByte(), Constants.MAX_HOST_LENGTH);
            this.f16327e = l9.d.d(this.f16325a.readByte(), Constants.MAX_HOST_LENGTH);
            a aVar = c.f16319i;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(r9.b.f17172a.c(true, this.f16328h, this.f16326c, iD, this.f16327e));
            }
            int i11 = this.f16325a.readInt() & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f16328h = i11;
            if (iD == 9) {
                if (i11 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iD + " != TYPE_CONTINUATION");
            }
        }

        public final int a() {
            return this.f16329i;
        }

        public final void d(int i10) {
            this.f16327e = i10;
        }

        public final void e(int i10) {
            this.f16329i = i10;
        }

        public final void f(int i10) {
            this.f16326c = i10;
        }

        @Override // w9.w
        public long h0(w9.c sink, long j10) throws IOException {
            j.f(sink, "sink");
            while (true) {
                int i10 = this.f16329i;
                if (i10 != 0) {
                    long jH0 = this.f16325a.h0(sink, Math.min(j10, i10));
                    if (jH0 == -1) {
                        return -1L;
                    }
                    this.f16329i -= (int) jH0;
                    return jH0;
                }
                this.f16325a.skip(this.f16330j);
                this.f16330j = 0;
                if ((this.f16327e & 4) != 0) {
                    return -1L;
                }
                b();
            }
        }

        @Override // w9.w
        public x i() {
            return this.f16325a.i();
        }

        public final void k(int i10) {
            this.f16330j = i10;
        }

        public final void n(int i10) {
            this.f16328h = i10;
        }

        @Override // w9.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
