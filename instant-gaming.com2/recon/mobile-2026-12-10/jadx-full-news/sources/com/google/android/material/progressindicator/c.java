package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f10093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f10097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f10099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10100n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f10101o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f10102p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Pair f10103q;

    c(f fVar) {
        super(fVar);
        this.f10102p = new RectF();
        this.f10103q = new Pair(new k.b(), new k.b());
    }

    private void j(Path path, k.b bVar, k.b bVar2) {
        float f10 = (this.f10096j / 2.0f) * 0.48f;
        k.b bVar3 = new k.b(this, bVar);
        k.b bVar4 = new k.b(this, bVar2);
        bVar3.b(f10);
        bVar4.b(-f10);
        float[] fArr = bVar3.f10179a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float[] fArr2 = bVar4.f10179a;
        float f13 = fArr2[0];
        float f14 = fArr2[1];
        float[] fArr3 = bVar2.f10179a;
        path.cubicTo(f11, f12, f13, f14, fArr3[0], fArr3[1]);
    }

    private void k(PathMeasure pathMeasure, Path path, Pair pair, float f10, float f11, float f12, float f13) {
        float f14 = this.f10094h * f12;
        int i10 = this.f10100n ? ((f) this.f10166a).f10087j : ((f) this.f10166a).f10088k;
        float f15 = this.f10095i;
        if (f15 != this.f10099m || (pathMeasure == this.f10169d && (f14 != this.f10097k || i10 != this.f10098l))) {
            this.f10097k = f14;
            this.f10098l = i10;
            this.f10099m = f15;
            g();
        }
        path.rewind();
        float f16 = 0.0f;
        float fA = j0.a.a(f11, 0.0f, 1.0f);
        if (((f) this.f10166a).b(this.f10100n)) {
            float f17 = f13 / ((float) ((((double) this.f10095i) * 6.283185307179586d) / ((double) this.f10096j)));
            f10 += f17;
            f16 = 0.0f - (f17 * 360.0f);
        }
        float f18 = f10 % 1.0f;
        float length = (pathMeasure.getLength() * f18) / 2.0f;
        float length2 = ((f18 + fA) * pathMeasure.getLength()) / 2.0f;
        pathMeasure.getSegment(length, length2, path, true);
        k.b bVar = (k.b) pair.first;
        bVar.c();
        pathMeasure.getPosTan(length, bVar.f10179a, bVar.f10180b);
        k.b bVar2 = (k.b) pair.second;
        bVar2.c();
        pathMeasure.getPosTan(length2, bVar2.f10179a, bVar2.f10180b);
        this.f10170e.reset();
        this.f10170e.setRotate(f16);
        bVar.d(f16);
        bVar2.d(f16);
        path.transform(this.f10170e);
    }

    private void l(PathMeasure pathMeasure, Path path, float f10) {
        path.rewind();
        float length = pathMeasure.getLength();
        int iMax = Math.max(3, (int) ((length / (this.f10100n ? ((f) this.f10166a).f10087j : ((f) this.f10166a).f10088k)) / 2.0f)) * 2;
        this.f10096j = length / iMax;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < iMax; i10++) {
            k.b bVar = new k.b();
            float f11 = i10;
            pathMeasure.getPosTan(this.f10096j * f11, bVar.f10179a, bVar.f10180b);
            k.b bVar2 = new k.b();
            float f12 = this.f10096j;
            pathMeasure.getPosTan((f11 * f12) + (f12 / 2.0f), bVar2.f10179a, bVar2.f10180b);
            arrayList.add(bVar);
            bVar2.a(f10 * 2.0f);
            arrayList.add(bVar2);
        }
        arrayList.add((k.b) arrayList.get(0));
        k.b bVar3 = (k.b) arrayList.get(0);
        float[] fArr = bVar3.f10179a;
        int i11 = 1;
        path.moveTo(fArr[0], fArr[1]);
        while (i11 < arrayList.size()) {
            k.b bVar4 = (k.b) arrayList.get(i11);
            j(path, bVar3, bVar4);
            i11++;
            bVar3 = bVar4;
        }
    }

    private void m(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12, float f12, float f13, boolean z10) {
        float f14 = f11 >= f10 ? f11 - f10 : (f11 + 1.0f) - f10;
        float f15 = f10 % 1.0f;
        if (f15 < 0.0f) {
            f15 += 1.0f;
        }
        if (this.f10101o < 1.0f) {
            float f16 = f15 + f14;
            if (f16 > 1.0f) {
                m(canvas, paint, f15, 1.0f, i10, i11, 0, f12, f13, z10);
                m(canvas, paint, 1.0f, f16, i10, 0, i12, f12, f13, z10);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f10093g / this.f10095i);
        float f17 = f14 - 0.99f;
        if (f17 >= 0.0f) {
            float f18 = ((f17 * degrees) / 180.0f) / 0.01f;
            f14 += f18;
            if (!z10) {
                f15 -= f18 / 2.0f;
            }
        }
        float f19 = s5.a.f(1.0f - this.f10101o, 1.0f, f15);
        float f20 = s5.a.f(0.0f, this.f10101o, f14);
        float degrees2 = (float) Math.toDegrees(i11 / this.f10095i);
        float degrees3 = ((f20 * 360.0f) - degrees2) - ((float) Math.toDegrees(i12 / this.f10095i));
        float f21 = (f19 * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        boolean z11 = ((f) this.f10166a).b(this.f10100n) && z10 && f12 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i10);
        paint.setStrokeWidth(this.f10092f);
        float f22 = this.f10093g * 2.0f;
        float f23 = degrees * 2.0f;
        if (degrees3 < f23) {
            float f24 = degrees3 / f23;
            float f25 = f21 + (degrees * f24);
            k.b bVar = new k.b();
            if (z11) {
                float length = ((f25 / 360.0f) * this.f10169d.getLength()) / 2.0f;
                float f26 = this.f10094h * f12;
                float f27 = this.f10095i;
                if (f27 != this.f10099m || f26 != this.f10097k) {
                    this.f10097k = f26;
                    this.f10099m = f27;
                    g();
                }
                this.f10169d.getPosTan(length, bVar.f10179a, bVar.f10180b);
            } else {
                bVar.d(f25 + 90.0f);
                bVar.a(-this.f10095i);
            }
            paint.setStyle(Paint.Style.FILL);
            o(canvas, paint, bVar, f22, this.f10092f, f24);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(((f) this.f10166a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f28 = f21 + degrees;
        float f29 = degrees3 - f23;
        ((k.b) this.f10103q.first).c();
        ((k.b) this.f10103q.second).c();
        if (z11) {
            k(this.f10169d, this.f10168c, this.f10103q, f28 / 360.0f, f29 / 360.0f, f12, f13);
            canvas.drawPath(this.f10168c, paint);
        } else {
            ((k.b) this.f10103q.first).d(f28 + 90.0f);
            ((k.b) this.f10103q.first).a(-this.f10095i);
            ((k.b) this.f10103q.second).d(f28 + f29 + 90.0f);
            ((k.b) this.f10103q.second).a(-this.f10095i);
            RectF rectF = this.f10102p;
            float f30 = this.f10095i;
            rectF.set(-f30, -f30, f30, f30);
            canvas.drawArc(this.f10102p, f28, f29, false, paint);
        }
        if (((f) this.f10166a).g() || this.f10093g <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        n(canvas, paint, (k.b) this.f10103q.first, f22, this.f10092f);
        n(canvas, paint, (k.b) this.f10103q.second, f22, this.f10092f);
    }

    private void n(Canvas canvas, Paint paint, k.b bVar, float f10, float f11) {
        o(canvas, paint, bVar, f10, f11, 1.0f);
    }

    private void o(Canvas canvas, Paint paint, k.b bVar, float f10, float f11, float f12) {
        float fMin = Math.min(f11, this.f10092f);
        float f13 = f10 / 2.0f;
        float fMin2 = Math.min(f13, (this.f10093g * fMin) / this.f10092f);
        RectF rectF = new RectF((-f10) / 2.0f, (-fMin) / 2.0f, f13, fMin / 2.0f);
        canvas.save();
        float[] fArr = bVar.f10179a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(i(bVar.f10180b));
        canvas.scale(f12, f12);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    private int p() {
        b bVar = this.f10166a;
        return ((f) bVar).f10135p + (((f) bVar).f10136q * 2);
    }

    @Override // com.google.android.material.progressindicator.k
    void a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        float fWidth = rect.width() / f();
        float fHeight = rect.height() / e();
        b bVar = this.f10166a;
        float f11 = (((f) bVar).f10135p / 2.0f) + ((f) bVar).f10136q;
        canvas.translate((f11 * fWidth) + rect.left, (f11 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((f) this.f10166a).f10137r != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f12 = -f11;
        canvas.clipRect(f12, f12, f11, f11);
        b bVar2 = this.f10166a;
        this.f10092f = ((f) bVar2).f10078a * f10;
        this.f10093g = Math.min(((f) bVar2).f10078a / 2, ((f) bVar2).a()) * f10;
        b bVar3 = this.f10166a;
        this.f10094h = ((f) bVar3).f10089l * f10;
        float f13 = (((f) bVar3).f10135p - ((f) bVar3).f10078a) / 2.0f;
        this.f10095i = f13;
        if (z10 || z11) {
            float f14 = ((1.0f - f10) * ((f) bVar3).f10078a) / 2.0f;
            if ((z10 && ((f) bVar3).f10084g == 2) || (z11 && ((f) bVar3).f10085h == 1)) {
                this.f10095i = f13 + f14;
            } else if ((z10 && ((f) bVar3).f10084g == 1) || (z11 && ((f) bVar3).f10085h == 2)) {
                this.f10095i = f13 - f14;
            }
        }
        if (z11 && ((f) bVar3).f10085h == 3) {
            this.f10101o = f10;
        } else {
            this.f10101o = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void c(Canvas canvas, Paint paint, k.a aVar, int i10) {
        int iA = o5.a.a(aVar.f10173c, i10);
        canvas.save();
        canvas.rotate(aVar.f10177g);
        this.f10100n = aVar.f10178h;
        float f10 = aVar.f10171a;
        float f11 = aVar.f10172b;
        int i11 = aVar.f10174d;
        m(canvas, paint, f10, f11, iA, i11, i11, aVar.f10175e, aVar.f10176f, true);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.k
    void d(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12) {
        int iA = o5.a.a(i10, i11);
        this.f10100n = false;
        m(canvas, paint, f10, f11, iA, i12, i12, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.k
    int e() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.k
    int f() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.k
    void g() {
        this.f10167b.rewind();
        this.f10167b.moveTo(1.0f, 0.0f);
        for (int i10 = 0; i10 < 2; i10++) {
            this.f10167b.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            this.f10167b.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            this.f10167b.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.f10167b.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
        }
        this.f10170e.reset();
        Matrix matrix = this.f10170e;
        float f10 = this.f10095i;
        matrix.setScale(f10, f10);
        this.f10167b.transform(this.f10170e);
        if (((f) this.f10166a).b(this.f10100n)) {
            this.f10169d.setPath(this.f10167b, false);
            l(this.f10169d, this.f10167b, this.f10097k);
        }
        this.f10169d.setPath(this.f10167b, false);
    }

    @Override // com.google.android.material.progressindicator.k
    void b(Canvas canvas, Paint paint, int i10, int i11) {
    }
}
