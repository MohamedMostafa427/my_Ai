package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.material.progressindicator.b f10166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Path f10167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Path f10168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final PathMeasure f10169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Matrix f10170e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f10171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10174d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f10175e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f10176f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f10177g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f10178h;

        protected a() {
        }
    }

    public k(com.google.android.material.progressindicator.b bVar) {
        Path path = new Path();
        this.f10167b = path;
        this.f10168c = new Path();
        this.f10169d = new PathMeasure(path, false);
        this.f10166a = bVar;
        this.f10170e = new Matrix();
    }

    abstract void a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11);

    abstract void b(Canvas canvas, Paint paint, int i10, int i11);

    abstract void c(Canvas canvas, Paint paint, a aVar, int i10);

    abstract void d(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12);

    abstract int e();

    abstract int f();

    abstract void g();

    void h(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        this.f10166a.h();
        a(canvas, rect, f10, z10, z11);
    }

    float i(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    protected class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f10179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float[] f10180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Matrix f10181c;

        public b() {
            this.f10179a = new float[2];
            this.f10180b = new float[]{1.0f, 0.0f};
            this.f10181c = new Matrix();
        }

        void a(float f10) {
            float[] fArr = this.f10180b;
            float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
            float[] fArr2 = this.f10179a;
            double d10 = f10;
            double d11 = fAtan2;
            fArr2[0] = (float) (((double) fArr2[0]) + (Math.cos(d11) * d10));
            float[] fArr3 = this.f10179a;
            fArr3[1] = (float) (((double) fArr3[1]) + (d10 * Math.sin(d11)));
        }

        void b(float f10) {
            float[] fArr = this.f10180b;
            float fAtan2 = (float) Math.atan2(fArr[1], fArr[0]);
            float[] fArr2 = this.f10179a;
            double d10 = f10;
            double d11 = fAtan2;
            fArr2[0] = (float) (((double) fArr2[0]) + (Math.cos(d11) * d10));
            float[] fArr3 = this.f10179a;
            fArr3[1] = (float) (((double) fArr3[1]) + (d10 * Math.sin(d11)));
        }

        public void c() {
            Arrays.fill(this.f10179a, 0.0f);
            Arrays.fill(this.f10180b, 0.0f);
            this.f10180b[0] = 1.0f;
            this.f10181c.reset();
        }

        public void d(float f10) {
            this.f10181c.reset();
            this.f10181c.setRotate(f10);
            this.f10181c.mapPoints(this.f10179a);
            this.f10181c.mapPoints(this.f10180b);
        }

        void e(float f10, float f11) {
            float[] fArr = this.f10179a;
            fArr[0] = fArr[0] * f10;
            fArr[1] = fArr[1] * f11;
            float[] fArr2 = this.f10180b;
            fArr2[0] = fArr2[0] * f10;
            fArr2[1] = fArr2[1] * f11;
        }

        void f(float f10, float f11) {
            float[] fArr = this.f10179a;
            fArr[0] = fArr[0] + f10;
            fArr[1] = fArr[1] + f11;
        }

        public b(k kVar, b bVar) {
            this(bVar.f10179a, bVar.f10180b);
        }

        public b(float[] fArr, float[] fArr2) {
            float[] fArr3 = new float[2];
            this.f10179a = fArr3;
            this.f10180b = new float[2];
            System.arraycopy(fArr, 0, fArr3, 0, 2);
            System.arraycopy(fArr2, 0, this.f10180b, 0, 2);
            this.f10181c = new Matrix();
        }
    }
}
