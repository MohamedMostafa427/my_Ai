package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u2.c f7036f = u2.c.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.f6705e);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u2.c f7037g = u2.c.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u2.c f7038h = DownsampleStrategy.f6983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u2.c f7039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final u2.c f7040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set f7041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f7042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set f7043m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Queue f7044n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f7045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f7046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x2.b f7047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f7048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i0 f7049e = i0.b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface b {
        void a();

        void b(x2.d dVar, Bitmap bitmap);
    }

    static {
        Boolean bool = Boolean.FALSE;
        f7039i = u2.c.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f7040j = u2.c.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f7041k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f7042l = new a();
        f7043m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f7044n = p3.l.g(0);
    }

    public k(List list, DisplayMetrics displayMetrics, x2.d dVar, x2.b bVar) {
        this.f7048d = list;
        this.f7046b = (DisplayMetrics) p3.k.e(displayMetrics);
        this.f7045a = (x2.d) p3.k.e(dVar);
        this.f7047c = (x2.b) p3.k.e(bVar);
    }

    private static int a(double d10) {
        int iL = l(d10);
        int iX = x(((double) iL) * d10);
        return x((d10 / ((double) (iX / iL))) * ((double) iX));
    }

    private void b(j0 j0Var, DecodeFormat decodeFormat, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (this.f7049e.g(i10, i11, options, z10, z11)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = j0Var.e().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(decodeFormat);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, j0 j0Var, b bVar, x2.d dVar, DownsampleStrategy downsampleStrategy, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) {
        int i15;
        int i16;
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageType);
                return;
            }
            return;
        }
        if (r(i10)) {
            i16 = i11;
            i15 = i12;
        } else {
            i15 = i11;
            i16 = i12;
        }
        float fB = downsampleStrategy.b(i15, i16, i13, i14);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + downsampleStrategy + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + "]");
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRoundingA = downsampleStrategy.a(i15, i16, i13, i14);
        if (sampleSizeRoundingA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i15;
        float f11 = i16;
        int iX = i15 / x(fB * f10);
        int iX2 = i16 / x(fB * f11);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(sampleSizeRoundingA == sampleSizeRounding ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (sampleSizeRoundingA == sampleSizeRounding && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i17 = iMax / 8;
            if (i17 > 0) {
                iFloor /= i17;
                iFloor2 /= i17;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f12 = iMax;
            iFloor = (int) Math.floor(f10 / f12);
            iFloor2 = (int) Math.floor(f11 / f12);
        } else if (imageType.isWebp()) {
            float f13 = iMax;
            iFloor = Math.round(f10 / f13);
            iFloor2 = Math.round(f11 / f13);
        } else if (i15 % iMax == 0 && i16 % iMax == 0) {
            iFloor = i15 / iMax;
            iFloor2 = i16 / iMax;
        } else {
            int[] iArrM = m(j0Var, options, bVar, dVar);
            iFloor = iArrM[0];
            iFloor2 = iArrM[1];
        }
        double dB = downsampleStrategy.b(iFloor, iFloor2, i13, i14);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
    }

    private w2.c e(j0 j0Var, int i10, int i11, u2.d dVar, b bVar) {
        byte[] bArr = (byte[]) this.f7047c.d(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) dVar.c(f7036f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) dVar.c(f7037g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) dVar.c(DownsampleStrategy.f6983h);
        boolean zBooleanValue = ((Boolean) dVar.c(f7039i)).booleanValue();
        u2.c cVar = f7040j;
        try {
            return g.f(h(j0Var, optionsK, downsampleStrategy, decodeFormat, preferredColorSpace, dVar.c(cVar) != null && ((Boolean) dVar.c(cVar)).booleanValue(), i10, i11, zBooleanValue, bVar), this.f7045a);
        } finally {
            v(optionsK);
            this.f7047c.put(bArr);
        }
    }

    private Bitmap h(j0 j0Var, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z10, int i10, int i11, boolean z11, b bVar) {
        ColorSpace colorSpace;
        long jB = p3.g.b();
        int[] iArrM = m(j0Var, options, bVar, this.f7045a);
        int i12 = iArrM[0];
        int i13 = iArrM[1];
        String str = options.outMimeType;
        boolean z12 = (i12 == -1 || i13 == -1) ? false : z10;
        int iA = j0Var.a();
        int iB = p0.b(iA);
        boolean zD = p0.d(iA);
        int i14 = i10;
        if (i14 == Integer.MIN_VALUE) {
            i14 = r(iB) ? i13 : i12;
        }
        if (i11 == -2147483648) {
            i11 = r(iB) ? i12 : i13;
        }
        ImageHeaderParser.ImageType imageTypeE = j0Var.e();
        c(imageTypeE, j0Var, bVar, this.f7045a, downsampleStrategy, iB, i12, i13, i14, i11, options);
        int i15 = i14;
        int iRound = i11;
        b(j0Var, decodeFormat, z12, zD, options, i15, iRound);
        int i16 = Build.VERSION.SDK_INT;
        if (z(imageTypeE)) {
            if (i12 < 0 || i13 < 0 || !z11) {
                float f10 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                float f11 = options.inSampleSize;
                int iCeil = (int) Math.ceil(i12 / f11);
                int iCeil2 = (int) Math.ceil(i13 / f11);
                int iRound2 = Math.round(iCeil * f10);
                iRound = Math.round(iCeil2 * f10);
                i15 = iRound2;
            }
            if (i15 > 0 && iRound > 0) {
                y(options, this.f7045a, i15, iRound);
            }
        }
        if (preferredColorSpace != null) {
            if (i16 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapI = i(j0Var, options, bVar, this.f7045a);
        bVar.b(this.f7045a, bitmapI);
        if (Log.isLoggable("Downsampler", 2)) {
            t(i12, i13, str, options, bitmapI, i10, i11, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.f7046b.densityDpi);
        Bitmap bitmapE = p0.e(this.f7045a, bitmapI, iA);
        if (!bitmapI.equals(bitmapE)) {
            this.f7045a.c(bitmapI);
        }
        return bitmapE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap i(com.bumptech.glide.load.resource.bitmap.j0 r4, android.graphics.BitmapFactory.Options r5, com.bumptech.glide.load.resource.bitmap.k.b r6, x2.d r7) {
        /*
            boolean r0 = r5.inJustDecodeBounds
            if (r0 != 0) goto La
            r6.a()
            r4.d()
        La:
            int r0 = r5.outWidth
            int r1 = r5.outHeight
            java.lang.String r2 = r5.outMimeType
            java.util.concurrent.locks.Lock r3 = com.bumptech.glide.load.resource.bitmap.p0.a()
            r3.lock()
            android.graphics.Bitmap r4 = r4.b(r5)     // Catch: java.lang.IllegalArgumentException -> L23 java.lang.Throwable -> L39
        L1b:
            java.util.concurrent.locks.Lock r5 = com.bumptech.glide.load.resource.bitmap.p0.a()
            r5.unlock()
            return r4
        L23:
            r3 = move-exception
            java.io.IOException r0 = u(r3, r0, r1, r2, r5)     // Catch: java.lang.Throwable -> L39
            android.graphics.Bitmap r1 = r5.inBitmap     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L38
            r7.c(r1)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L39
            r1 = 0
            r5.inBitmap = r1     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L39
            android.graphics.Bitmap r4 = i(r4, r5, r6, r7)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L39
            goto L1b
        L37:
            throw r0     // Catch: java.lang.Throwable -> L39
        L38:
            throw r0     // Catch: java.lang.Throwable -> L39
        L39:
            r4 = move-exception
            java.util.concurrent.locks.Lock r5 = com.bumptech.glide.load.resource.bitmap.p0.a()
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.k.i(com.bumptech.glide.load.resource.bitmap.j0, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.k$b, x2.d):android.graphics.Bitmap");
    }

    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options options;
        Queue queue = f7044n;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            w(options);
        }
        return options;
    }

    private static int l(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    private static int[] m(j0 j0Var, BitmapFactory.Options options, b bVar, x2.d dVar) {
        options.inJustDecodeBounds = true;
        i(j0Var, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i10) {
        return i10 == 90 || i10 == 270;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    private static void t(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        j(bitmap);
        n(options);
        int i14 = options.inSampleSize;
        Thread.currentThread().getName();
        p3.g.a(j10);
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue queue = f7044n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d10) {
        return (int) (d10 + 0.5d);
    }

    private static void y(BitmapFactory.Options options, x2.d dVar, int i10, int i11) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = dVar.e(i10, i11, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public w2.c d(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, u2.d dVar) {
        return e(new j0.c(parcelFileDescriptor, this.f7048d, this.f7047c), i10, i11, dVar, f7042l);
    }

    public w2.c f(InputStream inputStream, int i10, int i11, u2.d dVar, b bVar) {
        return e(new j0.b(inputStream, this.f7048d, this.f7047c), i10, i11, dVar, bVar);
    }

    public w2.c g(ByteBuffer byteBuffer, int i10, int i11, u2.d dVar) {
        return e(new j0.a(byteBuffer, this.f7048d, this.f7047c), i10, i11, dVar, f7042l);
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.k.b
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.k.b
        public void b(x2.d dVar, Bitmap bitmap) {
        }
    }
}
