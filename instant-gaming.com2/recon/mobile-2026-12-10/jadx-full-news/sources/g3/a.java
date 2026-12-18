package g3;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p3.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a implements u2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0169a f13463f = new C0169a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f13464g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0169a f13468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g3.b f13469e;

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class C0169a {
        C0169a() {
        }

        t2.a a(t2.a.InterfaceC0247a interfaceC0247a, t2.c cVar, ByteBuffer byteBuffer, int i10) {
            return new t2.e(interfaceC0247a, cVar, byteBuffer, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f13470a = l.g(0);

        b() {
        }

        synchronized t2.d a(ByteBuffer byteBuffer) {
            t2.d dVar;
            try {
                dVar = (t2.d) this.f13470a.poll();
                if (dVar == null) {
                    dVar = new t2.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVar.p(byteBuffer);
        }

        synchronized void b(t2.d dVar) {
            dVar.a();
            this.f13470a.offer(dVar);
        }
    }

    public a(Context context, List list, x2.d dVar, x2.b bVar) {
        this(context, list, dVar, bVar, f13464g, f13463f);
    }

    private e c(ByteBuffer byteBuffer, int i10, int i11, t2.d dVar, u2.d dVar2) {
        long jB = p3.g.b();
        try {
            t2.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = dVar2.c(i.f13510a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                t2.a aVarA = this.f13468d.a(this.f13469e, cVarC, byteBuffer, e(cVarC, i10, i11));
                aVarA.e(config);
                aVarA.b();
                Bitmap bitmapA = aVarA.a();
                if (bitmapA == null) {
                    return null;
                }
                return new e(new c(this.f13465a, aVarA, c3.j.c(), i10, i11, bitmapA));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                p3.g.a(jB);
            }
        }
    }

    private static int e(t2.c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.a() / i11, cVar.d() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            cVar.d();
            cVar.a();
        }
        return iMax;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(ByteBuffer byteBuffer, int i10, int i11, u2.d dVar) {
        t2.d dVarA = this.f13467c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, dVarA, dVar);
        } finally {
            this.f13467c.b(dVarA);
        }
    }

    @Override // u2.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, u2.d dVar) {
        return !((Boolean) dVar.c(i.f13511b)).booleanValue() && com.bumptech.glide.load.a.g(this.f13466b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List list, x2.d dVar, x2.b bVar, b bVar2, C0169a c0169a) {
        this.f13465a = context.getApplicationContext();
        this.f13466b = list;
        this.f13468d = c0169a;
        this.f13469e = new g3.b(dVar, bVar);
        this.f13467c = bVar2;
    }
}
