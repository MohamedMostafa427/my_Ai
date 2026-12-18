package x2;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f18157k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f18159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f18161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f18162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f18163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f18166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f18167j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    j(long j10, k kVar, Set set) {
        this.f18160c = j10;
        this.f18162e = j10;
        this.f18158a = kVar;
        this.f18159b = set;
        this.f18161d = new b();
    }

    private static void f(Bitmap.Config config) {
        if (config != Bitmap.Config.HARDWARE) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    private static Bitmap g(int i10, int i11, Bitmap.Config config) {
        if (config == null) {
            config = f18157k;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Objects.toString(this.f18158a);
    }

    private void j() {
        q(this.f18162e);
    }

    private static Set k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        return Collections.unmodifiableSet(hashSet);
    }

    private static k l() {
        return new m();
    }

    private synchronized Bitmap m(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapD;
        try {
            f(config);
            bitmapD = this.f18158a.d(i10, i11, config != null ? config : f18157k);
            if (bitmapD == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f18158a.a(i10, i11, config);
                }
                this.f18165h++;
            } else {
                this.f18164g++;
                this.f18163f -= (long) this.f18158a.b(bitmapD);
                this.f18161d.a(bitmapD);
                p(bitmapD);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f18158a.a(i10, i11, config);
            }
            h();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapD;
    }

    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j10) {
        while (this.f18163f > j10) {
            try {
                Bitmap bitmapRemoveLast = this.f18158a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        i();
                    }
                    this.f18163f = 0L;
                    return;
                } else {
                    this.f18161d.a(bitmapRemoveLast);
                    this.f18163f -= (long) this.f18158a.b(bitmapRemoveLast);
                    this.f18167j++;
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        this.f18158a.e(bitmapRemoveLast);
                    }
                    h();
                    bitmapRemoveLast.recycle();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x2.d
    public void a(int i10) {
        if (i10 >= 40 || i10 >= 20) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            q(n() / 2);
        }
    }

    @Override // x2.d
    public void b() {
        q(0L);
    }

    @Override // x2.d
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f18158a.b(bitmap) <= this.f18162e && this.f18159b.contains(bitmap.getConfig())) {
                int iB = this.f18158a.b(bitmap);
                this.f18158a.c(bitmap);
                this.f18161d.b(bitmap);
                this.f18166i++;
                this.f18163f += (long) iB;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.f18158a.e(bitmap);
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f18158a.e(bitmap);
                bitmap.isMutable();
                this.f18159b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // x2.d
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM = m(i10, i11, config);
        if (bitmapM == null) {
            return g(i10, i11, config);
        }
        bitmapM.eraseColor(0);
        return bitmapM;
    }

    @Override // x2.d
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM = m(i10, i11, config);
        return bitmapM == null ? g(i10, i11, config) : bitmapM;
    }

    public long n() {
        return this.f18162e;
    }

    public j(long j10) {
        this(j10, l(), k());
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements a {
        b() {
        }

        @Override // x2.j.a
        public void a(Bitmap bitmap) {
        }

        @Override // x2.j.a
        public void b(Bitmap bitmap) {
        }
    }
}
