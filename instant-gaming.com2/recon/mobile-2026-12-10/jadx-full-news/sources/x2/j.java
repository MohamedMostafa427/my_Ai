package x2;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f18141k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f18143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f18145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f18146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f18147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f18150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f18151j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    j(long j10, k kVar, Set set) {
        this.f18144c = j10;
        this.f18146e = j10;
        this.f18142a = kVar;
        this.f18143b = set;
        this.f18145d = new b();
    }

    private static void f(Bitmap.Config config) {
        if (config != Bitmap.Config.HARDWARE) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    private static Bitmap g(int i10, int i11, Bitmap.Config config) {
        if (config == null) {
            config = f18141k;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Objects.toString(this.f18142a);
    }

    private void j() {
        q(this.f18146e);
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
            bitmapD = this.f18142a.d(i10, i11, config != null ? config : f18141k);
            if (bitmapD == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f18142a.a(i10, i11, config);
                }
                this.f18149h++;
            } else {
                this.f18148g++;
                this.f18147f -= (long) this.f18142a.b(bitmapD);
                this.f18145d.a(bitmapD);
                p(bitmapD);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f18142a.a(i10, i11, config);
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
        while (this.f18147f > j10) {
            try {
                Bitmap bitmapRemoveLast = this.f18142a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        i();
                    }
                    this.f18147f = 0L;
                    return;
                } else {
                    this.f18145d.a(bitmapRemoveLast);
                    this.f18147f -= (long) this.f18142a.b(bitmapRemoveLast);
                    this.f18151j++;
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        this.f18142a.e(bitmapRemoveLast);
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
            if (bitmap.isMutable() && this.f18142a.b(bitmap) <= this.f18146e && this.f18143b.contains(bitmap.getConfig())) {
                int iB = this.f18142a.b(bitmap);
                this.f18142a.c(bitmap);
                this.f18145d.b(bitmap);
                this.f18150i++;
                this.f18147f += (long) iB;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.f18142a.e(bitmap);
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f18142a.e(bitmap);
                bitmap.isMutable();
                this.f18143b.contains(bitmap.getConfig());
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
        return this.f18146e;
    }

    public j(long j10) {
        this(j10, l(), k());
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
