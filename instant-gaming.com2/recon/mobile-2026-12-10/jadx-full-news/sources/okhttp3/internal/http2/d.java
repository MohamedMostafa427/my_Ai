package okhttp3.internal.http2;

import com.google.android.gms.common.api.Api;
import com.google.firebase.perf.util.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import r9.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f16315k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Logger f16316l = Logger.getLogger(r9.b.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w9.d f16317a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f16318c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w9.c f16319e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final okhttp3.internal.http2.a.b f16322j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    public d(w9.d sink, boolean z10) {
        k.f(sink, "sink");
        this.f16317a = sink;
        this.f16318c = z10;
        w9.c cVar = new w9.c();
        this.f16319e = cVar;
        this.f16320h = 16384;
        this.f16322j = new okhttp3.internal.http2.a.b(0, false, cVar, 3, null);
    }

    private final void F(int i10, long j10) {
        while (j10 > 0) {
            long jMin = Math.min(this.f16320h, j10);
            j10 -= jMin;
            f(i10, (int) jMin, 9, j10 == 0 ? 4 : 0);
            this.f16317a.r0(this.f16319e, jMin);
        }
    }

    public final synchronized void E(int i10, long j10) {
        if (this.f16321i) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        f(i10, 4, 8, 0);
        this.f16317a.writeInt((int) j10);
        this.f16317a.flush();
    }

    public final synchronized void a(g peerSettings) {
        try {
            k.f(peerSettings, "peerSettings");
            if (this.f16321i) {
                throw new IOException("closed");
            }
            this.f16320h = peerSettings.e(this.f16320h);
            if (peerSettings.b() != -1) {
                this.f16322j.e(peerSettings.b());
            }
            f(0, 0, 4, 1);
            this.f16317a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f16321i) {
                throw new IOException("closed");
            }
            if (this.f16318c) {
                Logger logger = f16316l;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(l9.d.t(">> CONNECTION " + r9.b.f17157b.k(), new Object[0]));
                }
                this.f16317a.t0(r9.b.f17157b);
                this.f16317a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f16321i = true;
        this.f16317a.close();
    }

    public final synchronized void d(boolean z10, int i10, w9.c cVar, int i11) {
        if (this.f16321i) {
            throw new IOException("closed");
        }
        e(i10, z10 ? 1 : 0, cVar, i11);
    }

    public final void e(int i10, int i11, w9.c cVar, int i12) {
        f(i10, i12, 0, i11);
        if (i12 > 0) {
            w9.d dVar = this.f16317a;
            k.c(cVar);
            dVar.r0(cVar, i12);
        }
    }

    public final void f(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        Logger logger = f16316l;
        if (logger.isLoggable(Level.FINE)) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            logger.fine(r9.b.f17156a.c(false, i14, i15, i16, i17));
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        if (i15 > this.f16320h) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f16320h + ": " + i15).toString());
        }
        if ((Integer.MIN_VALUE & i14) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i14).toString());
        }
        l9.d.Z(this.f16317a, i15);
        this.f16317a.writeByte(i16 & Constants.MAX_HOST_LENGTH);
        this.f16317a.writeByte(i17 & Constants.MAX_HOST_LENGTH);
        this.f16317a.writeInt(Integer.MAX_VALUE & i14);
    }

    public final synchronized void flush() {
        if (this.f16321i) {
            throw new IOException("closed");
        }
        this.f16317a.flush();
    }

    public final synchronized void k(int i10, ErrorCode errorCode, byte[] debugData) {
        try {
            k.f(errorCode, "errorCode");
            k.f(debugData, "debugData");
            if (this.f16321i) {
                throw new IOException("closed");
            }
            if (errorCode.b() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            f(0, debugData.length + 8, 7, 0);
            this.f16317a.writeInt(i10);
            this.f16317a.writeInt(errorCode.b());
            if (!(debugData.length == 0)) {
                this.f16317a.write(debugData);
            }
            this.f16317a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void n(boolean z10, int i10, List headerBlock) {
        k.f(headerBlock, "headerBlock");
        if (this.f16321i) {
            throw new IOException("closed");
        }
        this.f16322j.g(headerBlock);
        long size = this.f16319e.size();
        long jMin = Math.min(this.f16320h, size);
        int i11 = size == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        f(i10, (int) jMin, 1, i11);
        this.f16317a.r0(this.f16319e, jMin);
        if (size > jMin) {
            F(i10, size - jMin);
        }
    }

    public final int o() {
        return this.f16320h;
    }

    public final synchronized void p(boolean z10, int i10, int i11) {
        if (this.f16321i) {
            throw new IOException("closed");
        }
        f(0, 8, 6, z10 ? 1 : 0);
        this.f16317a.writeInt(i10);
        this.f16317a.writeInt(i11);
        this.f16317a.flush();
    }

    public final synchronized void x(int i10, int i11, List requestHeaders) {
        k.f(requestHeaders, "requestHeaders");
        if (this.f16321i) {
            throw new IOException("closed");
        }
        this.f16322j.g(requestHeaders);
        long size = this.f16319e.size();
        int iMin = (int) Math.min(((long) this.f16320h) - 4, size);
        long j10 = iMin;
        f(i10, iMin + 4, 5, size == j10 ? 4 : 0);
        this.f16317a.writeInt(i11 & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        this.f16317a.r0(this.f16319e, j10);
        if (size > j10) {
            F(i10, size - j10);
        }
    }

    public final synchronized void y(int i10, ErrorCode errorCode) {
        k.f(errorCode, "errorCode");
        if (this.f16321i) {
            throw new IOException("closed");
        }
        if (errorCode.b() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        f(i10, 4, 3, 0);
        this.f16317a.writeInt(errorCode.b());
        this.f16317a.flush();
    }

    public final synchronized void z(g settings) {
        int i10;
        try {
            k.f(settings, "settings");
            if (this.f16321i) {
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
                    this.f16317a.writeShort(i10);
                    this.f16317a.writeInt(settings.a(i11));
                }
                i11++;
            }
            this.f16317a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }
}
