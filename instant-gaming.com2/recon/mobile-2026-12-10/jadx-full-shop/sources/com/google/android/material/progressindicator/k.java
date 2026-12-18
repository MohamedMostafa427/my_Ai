package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.material.progressindicator.b f10180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Path f10181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Path f10182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final PathMeasure f10183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Matrix f10184e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f10185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f10189e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f10190f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f10191g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f10192h;

        protected a() {
        }
    }

    public k(com.google.android.material.progressindicator.b bVar) {
        Path path = new Path();
        this.f10181b = path;
        this.f10182c = new Path();
        this.f10183d = new PathMeasure(path, false);
        this.f10180a = bVar;
        this.f10184e = new Matrix();
    }

    abstract void a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11);

    abstract void b(Canvas canvas, Paint paint, int i10, int i11);

    abstract void c(Canvas canvas, Paint paint, a aVar, int i10);

    abstract void d(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12);

    abstract int e();

    abstract int f();

    abstract void g();

    void h(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        this.f10180a.h();
        a(canvas, rect, f10, z10, z11);
    }

    float i(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f10193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float[] f10194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Matrix f10195c;

        public b() {
            this.f10193a = new float[2];
            this.f10194b = new float[]{1.0f, 0.0f};
            this.f10195c = new Matrix();
        }

        void a(float f10) {
            float[] fArr = this.f10194b;
            float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
            float[] fArr2 = this.f10193a;
            double d10 = f10;
            double d11 = fAtan2;
            fArr2[0] = (float) (((double) fArr2[0]) + (Math.cos(d11) * d10));
            float[] fArr3 = this.f10193a;
            fArr3[1] = (float) (((double) fArr3[1]) + (d10 * Math.sin(d11)));
        }

        void b(float f10) {
            float[] fArr = this.f10194b;
            float fAtan2 = (float) Math.atan2(fArr[1], fArr[0]);
            float[] fArr2 = this.f10193a;
            double d10 = f10;
            double d11 = fAtan2;
            fArr2[0] = (float) (((double) fArr2[0]) + (Math.cos(d11) * d10));
            float[] fArr3 = this.f10193a;
            fArr3[1] = (float) (((double) fArr3[1]) + (d10 * Math.sin(d11)));
        }

        public void c() {
            Arrays.fill(this.f10193a, 0.0f);
            Arrays.fill(this.f10194b, 0.0f);
            this.f10194b[0] = 1.0f;
            this.f10195c.reset();
        }

        public void d(float f10) {
            this.f10195c.reset();
            this.f10195c.setRotate(f10);
            this.f10195c.mapPoints(this.f10193a);
            this.f10195c.mapPoints(this.f10194b);
        }

        void e(float f10, float f11) {
            float[] fArr = this.f10193a;
            fArr[0] = fArr[0] * f10;
            fArr[1] = fArr[1] * f11;
            float[] fArr2 = this.f10194b;
            fArr2[0] = fArr2[0] * f10;
            fArr2[1] = fArr2[1] * f11;
        }

        void f(float f10, float f11) {
            float[] fArr = this.f10193a;
            fArr[0] = fArr[0] + f10;
            fArr[1] = fArr[1] + f11;
        }

        public b(k kVar, b bVar) {
            this(bVar.f10193a, bVar.f10194b);
        }

        public b(float[] fArr, float[] fArr2) {
            float[] fArr3 = new float[2];
            this.f10193a = fArr3;
            this.f10194b = new float[2];
            System.arraycopy(fArr, 0, fArr3, 0, 2);
            System.arraycopy(fArr2, 0, this.f10194b, 0, 2);
            this.f10195c = new Matrix();
        }
    }
}
