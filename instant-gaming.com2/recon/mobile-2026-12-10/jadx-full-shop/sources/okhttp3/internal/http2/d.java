package okhttp3.internal.http2;

import com.google.android.gms.common.api.Api;
import com.google.firebase.perf.util.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import r9.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f16331k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Logger f16332l = Logger.getLogger(r9.b.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w9.d f16333a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f16334c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w9.c f16335e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final okhttp3.internal.http2.a.b f16338j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    public d(w9.d sink, boolean z10) {
        j.f(sink, "sink");
        this.f16333a = sink;
        this.f16334c = z10;
        w9.c cVar = new w9.c();
        this.f16335e = cVar;
        this.f16336h = 16384;
        this.f16338j = new okhttp3.internal.http2.a.b(0, false, cVar, 3, null);
    }

    private final void F(int i10, long j10) {
        while (j10 > 0) {
            long jMin = Math.min(this.f16336h, j10);
            j10 -= jMin;
            f(i10, (int) jMin, 9, j10 == 0 ? 4 : 0);
            this.f16333a.r0(this.f16335e, jMin);
        }
    }

    public final synchronized void E(int i10, long j10) {
        if (this.f16337i) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        f(i10, 4, 8, 0);
        this.f16333a.writeInt((int) j10);
        this.f16333a.flush();
    }

    public final synchronized void a(g peerSettings) {
        try {
            j.f(peerSettings, "peerSettings");
            if (this.f16337i) {
                throw new IOException("closed");
            }
            this.f16336h = peerSettings.e(this.f16336h);
            if (peerSettings.b() != -1) {
                this.f16338j.e(peerSettings.b());
            }
            f(0, 0, 4, 1);
            this.f16333a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f16337i) {
                throw new IOException("closed");
            }
            if (this.f16334c) {
                Logger logger = f16332l;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(l9.d.t(">> CONNECTION " + r9.b.f17173b.k(), new Object[0]));
                }
                this.f16333a.t0(r9.b.f17173b);
                this.f16333a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f16337i = true;
        this.f16333a.close();
    }

    public final synchronized void d(boolean z10, int i10, w9.c cVar, int i11) {
        if (this.f16337i) {
            throw new IOException("closed");
        }
        e(i10, z10 ? 1 : 0, cVar, i11);
    }

    public final void e(int i10, int i11, w9.c cVar, int i12) {
        f(i10, i12, 0, i11);
        if (i12 > 0) {
            w9.d dVar = this.f16333a;
            j.c(cVar);
            dVar.r0(cVar, i12);
        }
    }

    public final void f(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        Logger logger = f16332l;
        if (logger.isLoggable(Level.FINE)) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            logger.fine(r9.b.f17172a.c(false, i14, i15, i16, i17));
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        if (i15 > this.f16336h) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f16336h + ": " + i15).toString());
        }
        if ((Integer.MIN_VALUE & i14) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i14).toString());
        }
        l9.d.Z(this.f16333a, i15);
        this.f16333a.writeByte(i16 & Constants.MAX_HOST_LENGTH);
        this.f16333a.writeByte(i17 & Constants.MAX_HOST_LENGTH);
        this.f16333a.writeInt(Integer.MAX_VALUE & i14);
    }

    public final synchronized void flush() {
        if (this.f16337i) {
            throw new IOException("closed");
        }
        this.f16333a.flush();
    }

    public final synchronized void k(int i10, ErrorCode errorCode, byte[] debugData) {
        try {
            j.f(errorCode, "errorCode");
            j.f(debugData, "debugData");
            if (this.f16337i) {
                throw new IOException("closed");
            }
            if (errorCode.b() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            f(0, debugData.length + 8, 7, 0);
            this.f16333a.writeInt(i10);
            this.f16333a.writeInt(errorCode.b());
            if (!(debugData.length == 0)) {
                this.f16333a.write(debugData);
            }
            this.f16333a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void n(boolean z10, int i10, List headerBlock) {
        j.f(headerBlock, "headerBlock");
        if (this.f16337i) {
            throw new IOException("closed");
        }
        this.f16338j.g(headerBlock);
        long size = this.f16335e.size();
        long jMin = Math.min(this.f16336h, size);
        int i11 = size == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        f(i10, (int) jMin, 1, i11);
        this.f16333a.r0(this.f16335e, jMin);
        if (size > jMin) {
            F(i10, size - jMin);
        }
    }

    public final int o() {
        return this.f16336h;
    }

    public final synchronized void p(boolean z10, int i10, int i11) {
        if (this.f16337i) {
            throw new IOException("closed");
        }
        f(0, 8, 6, z10 ? 1 : 0);
        this.f16333a.writeInt(i10);
        this.f16333a.writeInt(i11);
        this.f16333a.flush();
    }

    public final synchronized void x(int i10, int i11, List requestHeaders) {
        j.f(requestHeaders, "requestHeaders");
        if (this.f16337i) {
            throw new IOException("closed");
        }
        this.f16338j.g(requestHeaders);
        long size = this.f16335e.size();
        int iMin = (int) Math.min(((long) this.f16336h) - 4, size);
        long j10 = iMin;
        f(i10, iMin + 4, 5, size == j10 ? 4 : 0);
        this.f16333a.writeInt(i11 & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        this.f16333a.r0(this.f16335e, j10);
        if (size > j10) {
            F(i10, size - j10);
        }
    }

    public final synchronized void y(int i10, ErrorCode errorCode) {
        j.f(errorCode, "errorCode");
        if (this.f16337i) {
            throw new IOException("closed");
        }
        if (errorCode.b() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        f(i10, 4, 3, 0);
        this.f16333a.writeInt(errorCode.b());
        this.f16333a.flush();
    }

    public final synchronized void z(g settings) {
        int i10;
        try {
            j.f(settings, "settings");
            if (this.f16337i) {
                throw new IOException("closed");
            }
            int i11 = 0;
            f(0, settings.i() * 6, 4, 0);
            while (i11 < 10) {
                if (settings.f(i11)) {
                    if (i11 != 4) {
                        i10 = i11 != 7 ? i11 : 4;
                    } else {
                        i10 = 3;
                    }
                    this.f16333a.writeShort(i10);
                    this.f16333a.writeInt(settings.a(i11));
                }
                i11++;
            }
            this.f16333a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }
}
