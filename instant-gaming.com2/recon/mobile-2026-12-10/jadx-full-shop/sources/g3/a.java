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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a implements u2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0170a f13480f = new C0170a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f13481g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0170a f13485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g3.b f13486e;

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class C0170a {
        C0170a() {
        }

        t2.a a(t2.a.InterfaceC0248a interfaceC0248a, t2.c cVar, ByteBuffer byteBuffer, int i10) {
            return new t2.e(interfaceC0248a, cVar, byteBuffer, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f13487a = l.g(0);

        b() {
        }

        synchronized t2.d a(ByteBuffer byteBuffer) {
            t2.d dVar;
            try {
                dVar = (t2.d) this.f13487a.poll();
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
            this.f13487a.offer(dVar);
        }
    }

    public a(Context context, List list, x2.d dVar, x2.b bVar) {
        this(context, list, dVar, bVar, f13481g, f13480f);
    }

    private e c(ByteBuffer byteBuffer, int i10, int i11, t2.d dVar, u2.d dVar2) {
        long jB = p3.g.b();
        try {
            t2.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = dVar2.c(i.f13527a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                t2.a aVarA = this.f13485d.a(this.f13486e, cVarC, byteBuffer, e(cVarC, i10, i11));
                aVarA.e(config);
                aVarA.b();
                Bitmap bitmapA = aVarA.a();
                if (bitmapA == null) {
                    return null;
                }
                return new e(new c(this.f13482a, aVarA, c3.j.c(), i10, i11, bitmapA));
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
        t2.d dVarA = this.f13484c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, dVarA, dVar);
        } finally {
            this.f13484c.b(dVarA);
        }
    }

    @Override // u2.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, u2.d dVar) {
        return !((Boolean) dVar.c(i.f13528b)).booleanValue() && com.bumptech.glide.load.a.g(this.f13483b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List list, x2.d dVar, x2.b bVar, b bVar2, C0170a c0170a) {
        this.f13482a = context.getApplicationContext();
        this.f13483b = list;
        this.f13485d = c0170a;
        this.f13486e = new g3.b(dVar, bVar);
        this.f13484c = bVar2;
    }
}
