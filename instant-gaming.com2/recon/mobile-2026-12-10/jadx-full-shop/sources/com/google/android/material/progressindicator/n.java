package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class n extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f10203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f10207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10209m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f10210n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Pair f10211o;

    n(q qVar) {
        super(qVar);
        this.f10202f = 300.0f;
        this.f10211o = new Pair(new k.b(), new k.b());
    }

    private void j(PathMeasure pathMeasure, Path path, Pair pair, float f10, float f11, float f12, float f13) {
        int i10 = this.f10209m ? ((q) this.f10180a).f10101j : ((q) this.f10180a).f10102k;
        if (pathMeasure == this.f10183d && i10 != this.f10208l) {
            this.f10208l = i10;
            g();
        }
        path.rewind();
        float f14 = (-this.f10202f) / 2.0f;
        boolean zB = ((q) this.f10180a).b(this.f10209m);
        if (zB) {
            float f15 = this.f10202f;
            float f16 = this.f10207k;
            float f17 = f15 / f16;
            float f18 = f13 / f17;
            float f19 = f17 / (f17 + 1.0f);
            f10 = (f10 + f18) * f19;
            f11 = (f11 + f18) * f19;
            f14 -= f13 * f16;
        }
        float length = f10 * pathMeasure.getLength();
        float length2 = f11 * pathMeasure.getLength();
        pathMeasure.getSegment(length, length2, path, true);
        k.b bVar = (k.b) pair.first;
        bVar.c();
        pathMeasure.getPosTan(length, bVar.f10193a, bVar.f10194b);
        k.b bVar2 = (k.b) pair.second;
        bVar2.c();
        pathMeasure.getPosTan(length2, bVar2.f10193a, bVar2.f10194b);
        this.f10184e.reset();
        this.f10184e.setTranslate(f14, 0.0f);
        bVar.f(f14, 0.0f);
        bVar2.f(f14, 0.0f);
        if (zB) {
            float f20 = this.f10206j * f12;
            this.f10184e.postScale(1.0f, f20);
            bVar.e(1.0f, f20);
            bVar2.e(1.0f, f20);
        }
        path.transform(this.f10184e);
    }

    private void k(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12, float f12, float f13, boolean z10) {
        float f14;
        float f15;
        Paint paint2;
        Canvas canvas2;
        float fA = j0.a.a(f10, 0.0f, 1.0f);
        float fA2 = j0.a.a(f11, 0.0f, 1.0f);
        float f16 = s5.a.f(1.0f - this.f10210n, 1.0f, fA);
        float f17 = s5.a.f(1.0f - this.f10210n, 1.0f, fA2);
        int iA = (int) ((i11 * j0.a.a(f16, 0.0f, 0.01f)) / 0.01f);
        int iA2 = (int) ((i12 * (1.0f - j0.a.a(f17, 0.99f, 1.0f))) / 0.01f);
        float f18 = this.f10202f;
        int i13 = (int) ((f16 * f18) + iA);
        int i14 = (int) ((f17 * f18) - iA2);
        float f19 = this.f10204h;
        float f20 = this.f10205i;
        if (f19 != f20) {
            float fMax = Math.max(f19, f20);
            float f21 = this.f10202f;
            float f22 = fMax / f21;
            float f23 = s5.a.f(this.f10204h, this.f10205i, j0.a.a(i13 / f21, 0.0f, f22) / f22);
            float f24 = this.f10204h;
            float f25 = this.f10205i;
            float f26 = this.f10202f;
            f15 = s5.a.f(f24, f25, j0.a.a((f26 - i14) / f26, 0.0f, f22) / f22);
            f14 = f23;
        } else {
            f14 = f19;
            f15 = f14;
        }
        float f27 = (-this.f10202f) / 2.0f;
        boolean z11 = ((q) this.f10180a).b(this.f10209m) && z10 && f12 > 0.0f;
        if (i13 <= i14) {
            float f28 = i13 + f14;
            float f29 = i14 - f15;
            float f30 = f14 * 2.0f;
            float f31 = 2.0f * f15;
            paint.setColor(i10);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f10203g);
            ((k.b) this.f10211o.first).c();
            ((k.b) this.f10211o.second).c();
            ((k.b) this.f10211o.first).f(f28 + f27, 0.0f);
            ((k.b) this.f10211o.second).f(f27 + f29, 0.0f);
            if (i13 == 0 && f29 + f15 < f28 + f14) {
                Pair pair = this.f10211o;
                k.b bVar = (k.b) pair.first;
                float f32 = this.f10203g;
                m(canvas, paint, bVar, f30, f32, f14, (k.b) pair.second, f31, f32, f15, true);
                return;
            }
            if (f28 - f14 > f29 - f15) {
                Pair pair2 = this.f10211o;
                k.b bVar2 = (k.b) pair2.second;
                float f33 = this.f10203g;
                m(canvas, paint, bVar2, f31, f33, f15, (k.b) pair2.first, f30, f33, f14, false);
                return;
            }
            float f34 = f15;
            float f35 = f14;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(((q) this.f10180a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            if (z11) {
                paint2 = paint;
                PathMeasure pathMeasure = this.f10183d;
                Path path = this.f10182c;
                Pair pair3 = this.f10211o;
                float f36 = this.f10202f;
                j(pathMeasure, path, pair3, f28 / f36, f29 / f36, f12, f13);
                canvas2 = canvas;
                canvas2.drawPath(this.f10182c, paint2);
            } else {
                Pair pair4 = this.f10211o;
                Object obj = pair4.first;
                float f37 = ((k.b) obj).f10193a[0];
                float f38 = ((k.b) obj).f10193a[1];
                Object obj2 = pair4.second;
                canvas.drawLine(f37, f38, ((k.b) obj2).f10193a[0], ((k.b) obj2).f10193a[1], paint);
                paint2 = paint;
                canvas2 = canvas;
            }
            if (((q) this.f10180a).g()) {
                return;
            }
            if (f28 > 0.0f && f35 > 0.0f) {
                l(canvas2, paint2, (k.b) this.f10211o.first, f30, this.f10203g, f35);
            }
            if (f29 >= this.f10202f || f34 <= 0.0f) {
                return;
            }
            l(canvas, paint, (k.b) this.f10211o.second, f31, this.f10203g, f34);
        }
    }

    private void l(Canvas canvas, Paint paint, k.b bVar, float f10, float f11, float f12) {
        m(canvas, paint, bVar, f10, f11, f12, null, 0.0f, 0.0f, 0.0f, false);
    }

    private void m(Canvas canvas, Paint paint, k.b bVar, float f10, float f11, float f12, k.b bVar2, float f13, float f14, float f15, boolean z10) {
        char c10;
        float f16;
        float f17;
        float fMin = Math.min(f11, this.f10203g);
        float f18 = (-f10) / 2.0f;
        float f19 = (-fMin) / 2.0f;
        float f20 = f10 / 2.0f;
        float f21 = fMin / 2.0f;
        RectF rectF = new RectF(f18, f19, f20, f21);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (bVar2 != null) {
            float fMin2 = Math.min(f14, this.f10203g);
            float fMin3 = Math.min(f13 / 2.0f, (f15 * fMin2) / this.f10203g);
            RectF rectF2 = new RectF();
            if (z10) {
                c10 = 0;
                float f22 = (bVar2.f10193a[0] - fMin3) - (bVar.f10193a[0] - f12);
                if (f22 > 0.0f) {
                    bVar2.f((-f22) / 2.0f, 0.0f);
                    f17 = f13 + f22;
                } else {
                    f17 = f13;
                }
                rectF2.set(0.0f, f19, f20, f21);
            } else {
                c10 = 0;
                float f23 = (bVar2.f10193a[0] + fMin3) - (bVar.f10193a[0] + f12);
                if (f23 < 0.0f) {
                    bVar2.f((-f23) / 2.0f, 0.0f);
                    f16 = f13 - f23;
                } else {
                    f16 = f13;
                }
                rectF2.set(f18, f19, 0.0f, f21);
                f17 = f16;
            }
            RectF rectF3 = new RectF((-f17) / 2.0f, (-fMin2) / 2.0f, f17 / 2.0f, fMin2 / 2.0f);
            float[] fArr = bVar2.f10193a;
            canvas.translate(fArr[c10], fArr[1]);
            canvas.rotate(i(bVar2.f10194b));
            Path path = new Path();
            path.addRoundRect(rectF3, fMin3, fMin3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-i(bVar2.f10194b));
            float[] fArr2 = bVar2.f10193a;
            canvas.translate(-fArr2[c10], -fArr2[1]);
            float[] fArr3 = bVar.f10193a;
            canvas.translate(fArr3[c10], fArr3[1]);
            canvas.rotate(i(bVar.f10194b));
            canvas.drawRect(rectF2, paint);
            canvas.drawRoundRect(rectF, f12, f12, paint);
        } else {
            float[] fArr4 = bVar.f10193a;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(i(bVar.f10194b));
            canvas.drawRoundRect(rectF, f12, f12, paint);
        }
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.k
    void a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        if (this.f10202f != rect.width()) {
            this.f10202f = rect.width();
            g();
        }
        float fE = e();
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - fE) / 2.0f));
        if (((q) this.f10180a).f10235q) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f11 = this.f10202f / 2.0f;
        float f12 = fE / 2.0f;
        canvas.clipRect(-f11, -f12, f11, f12);
        b bVar = this.f10180a;
        this.f10203g = ((q) bVar).f10092a * f10;
        this.f10204h = Math.min(((q) bVar).f10092a / 2, ((q) bVar).a()) * f10;
        b bVar2 = this.f10180a;
        this.f10206j = ((q) bVar2).f10103l * f10;
        this.f10205i = Math.min(((q) bVar2).f10092a / 2.0f, ((q) bVar2).i()) * f10;
        if (z10 || z11) {
            if ((z10 && ((q) this.f10180a).f10098g == 2) || (z11 && ((q) this.f10180a).f10099h == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z10 || (z11 && ((q) this.f10180a).f10099h != 3)) {
                canvas.translate(0.0f, (((q) this.f10180a).f10092a * (1.0f - f10)) / 2.0f);
            }
        }
        if (z11 && ((q) this.f10180a).f10099h == 3) {
            this.f10210n = f10;
        } else {
            this.f10210n = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void b(Canvas canvas, Paint paint, int i10, int i11) {
        int iA = o5.a.a(i10, i11);
        this.f10209m = false;
        if (((q) this.f10180a).f10236r <= 0 || iA == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iA);
        b bVar = this.f10180a;
        k.b bVar2 = new k.b(new float[]{(this.f10202f / 2.0f) - (((q) bVar).f10237s != null ? ((q) bVar).f10237s.floatValue() + (((q) this.f10180a).f10236r / 2.0f) : this.f10203g / 2.0f), 0.0f}, new float[]{1.0f, 0.0f});
        b bVar3 = this.f10180a;
        l(canvas, paint, bVar2, ((q) bVar3).f10236r, ((q) bVar3).f10236r, (this.f10204h * ((q) bVar3).f10236r) / this.f10203g);
    }

    @Override // com.google.android.material.progressindicator.k
    void c(Canvas canvas, Paint paint, k.a aVar, int i10) {
        int iA = o5.a.a(aVar.f10187c, i10);
        this.f10209m = aVar.f10192h;
        float f10 = aVar.f10185a;
        float f11 = aVar.f10186b;
        int i11 = aVar.f10188d;
        k(canvas, paint, f10, f11, iA, i11, i11, aVar.f10189e, aVar.f10190f, true);
    }

    @Override // com.google.android.material.progressindicator.k
    void d(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12) {
        int iA = o5.a.a(i10, i11);
        this.f10209m = false;
        k(canvas, paint, f10, f11, iA, i12, i12, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.k
    int e() {
        b bVar = this.f10180a;
        return ((q) bVar).f10092a + (((q) bVar).f10103l * 2);
    }

    @Override // com.google.android.material.progressindicator.k
    int f() {
        return -1;
    }

    @Override // com.google.android.material.progressindicator.k
    void g() {
        this.f10181b.rewind();
        if (((q) this.f10180a).b(this.f10209m)) {
            int i10 = this.f10209m ? ((q) this.f10180a).f10101j : ((q) this.f10180a).f10102k;
            float f10 = this.f10202f;
            int i11 = (int) (f10 / i10);
            this.f10207k = f10 / i11;
            for (int i12 = 0; i12 <= i11; i12++) {
                int i13 = i12 * 2;
                float f11 = i13 + 1;
                this.f10181b.cubicTo(i13 + 0.48f, 0.0f, f11 - 0.48f, 1.0f, f11, 1.0f);
                float f12 = i13 + 2;
                this.f10181b.cubicTo(f11 + 0.48f, 1.0f, f12 - 0.48f, 0.0f, f12, 0.0f);
            }
            this.f10184e.reset();
            this.f10184e.setScale(this.f10207k / 2.0f, -2.0f);
            this.f10184e.postTranslate(0.0f, 1.0f);
            this.f10181b.transform(this.f10184e);
        } else {
            this.f10181b.lineTo(this.f10202f, 0.0f);
        }
        this.f10183d.setPath(this.f10181b, false);
    }
}
