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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f10107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f10108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f10109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f10111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f10113m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10114n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f10115o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f10116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Pair f10117q;

    c(f fVar) {
        super(fVar);
        this.f10116p = new RectF();
        this.f10117q = new Pair(new k.b(), new k.b());
    }

    private void j(Path path, k.b bVar, k.b bVar2) {
        float f10 = (this.f10110j / 2.0f) * 0.48f;
        k.b bVar3 = new k.b(this, bVar);
        k.b bVar4 = new k.b(this, bVar2);
        bVar3.b(f10);
        bVar4.b(-f10);
        float[] fArr = bVar3.f10193a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float[] fArr2 = bVar4.f10193a;
        float f13 = fArr2[0];
        float f14 = fArr2[1];
        float[] fArr3 = bVar2.f10193a;
        path.cubicTo(f11, f12, f13, f14, fArr3[0], fArr3[1]);
    }

    private void k(PathMeasure pathMeasure, Path path, Pair pair, float f10, float f11, float f12, float f13) {
        float f14 = this.f10108h * f12;
        int i10 = this.f10114n ? ((f) this.f10180a).f10101j : ((f) this.f10180a).f10102k;
        float f15 = this.f10109i;
        if (f15 != this.f10113m || (pathMeasure == this.f10183d && (f14 != this.f10111k || i10 != this.f10112l))) {
            this.f10111k = f14;
            this.f10112l = i10;
            this.f10113m = f15;
            g();
        }
        path.rewind();
        float f16 = 0.0f;
        float fA = j0.a.a(f11, 0.0f, 1.0f);
        if (((f) this.f10180a).b(this.f10114n)) {
            float f17 = f13 / ((float) ((((double) this.f10109i) * 6.283185307179586d) / ((double) this.f10110j)));
            f10 += f17;
            f16 = 0.0f - (f17 * 360.0f);
        }
        float f18 = f10 % 1.0f;
        float length = (pathMeasure.getLength() * f18) / 2.0f;
        float length2 = ((f18 + fA) * pathMeasure.getLength()) / 2.0f;
        pathMeasure.getSegment(length, length2, path, true);
        k.b bVar = (k.b) pair.first;
        bVar.c();
        pathMeasure.getPosTan(length, bVar.f10193a, bVar.f10194b);
        k.b bVar2 = (k.b) pair.second;
        bVar2.c();
        pathMeasure.getPosTan(length2, bVar2.f10193a, bVar2.f10194b);
        this.f10184e.reset();
        this.f10184e.setRotate(f16);
        bVar.d(f16);
        bVar2.d(f16);
        path.transform(this.f10184e);
    }

    private void l(PathMeasure pathMeasure, Path path, float f10) {
        path.rewind();
        float length = pathMeasure.getLength();
        int iMax = Math.max(3, (int) ((length / (this.f10114n ? ((f) this.f10180a).f10101j : ((f) this.f10180a).f10102k)) / 2.0f)) * 2;
        this.f10110j = length / iMax;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < iMax; i10++) {
            k.b bVar = new k.b();
            float f11 = i10;
            pathMeasure.getPosTan(this.f10110j * f11, bVar.f10193a, bVar.f10194b);
            k.b bVar2 = new k.b();
            float f12 = this.f10110j;
            pathMeasure.getPosTan((f11 * f12) + (f12 / 2.0f), bVar2.f10193a, bVar2.f10194b);
            arrayList.add(bVar);
            bVar2.a(f10 * 2.0f);
            arrayList.add(bVar2);
        }
        arrayList.add((k.b) arrayList.get(0));
        k.b bVar3 = (k.b) arrayList.get(0);
        float[] fArr = bVar3.f10193a;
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
        if (this.f10115o < 1.0f) {
            float f16 = f15 + f14;
            if (f16 > 1.0f) {
                m(canvas, paint, f15, 1.0f, i10, i11, 0, f12, f13, z10);
                m(canvas, paint, 1.0f, f16, i10, 0, i12, f12, f13, z10);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f10107g / this.f10109i);
        float f17 = f14 - 0.99f;
        if (f17 >= 0.0f) {
            float f18 = ((f17 * degrees) / 180.0f) / 0.01f;
            f14 += f18;
            if (!z10) {
                f15 -= f18 / 2.0f;
            }
        }
        float f19 = s5.a.f(1.0f - this.f10115o, 1.0f, f15);
        float f20 = s5.a.f(0.0f, this.f10115o, f14);
        float degrees2 = (float) Math.toDegrees(i11 / this.f10109i);
        float degrees3 = ((f20 * 360.0f) - degrees2) - ((float) Math.toDegrees(i12 / this.f10109i));
        float f21 = (f19 * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        boolean z11 = ((f) this.f10180a).b(this.f10114n) && z10 && f12 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i10);
        paint.setStrokeWidth(this.f10106f);
        float f22 = this.f10107g * 2.0f;
        float f23 = degrees * 2.0f;
        if (degrees3 < f23) {
            float f24 = degrees3 / f23;
            float f25 = f21 + (degrees * f24);
            k.b bVar = new k.b();
            if (z11) {
                float length = ((f25 / 360.0f) * this.f10183d.getLength()) / 2.0f;
                float f26 = this.f10108h * f12;
                float f27 = this.f10109i;
                if (f27 != this.f10113m || f26 != this.f10111k) {
                    this.f10111k = f26;
                    this.f10113m = f27;
                    g();
                }
                this.f10183d.getPosTan(length, bVar.f10193a, bVar.f10194b);
            } else {
                bVar.d(f25 + 90.0f);
                bVar.a(-this.f10109i);
            }
            paint.setStyle(Paint.Style.FILL);
            o(canvas, paint, bVar, f22, this.f10106f, f24);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(((f) this.f10180a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f28 = f21 + degrees;
        float f29 = degrees3 - f23;
        ((k.b) this.f10117q.first).c();
        ((k.b) this.f10117q.second).c();
        if (z11) {
            k(this.f10183d, this.f10182c, this.f10117q, f28 / 360.0f, f29 / 360.0f, f12, f13);
            canvas.drawPath(this.f10182c, paint);
        } else {
            ((k.b) this.f10117q.first).d(f28 + 90.0f);
            ((k.b) this.f10117q.first).a(-this.f10109i);
            ((k.b) this.f10117q.second).d(f28 + f29 + 90.0f);
            ((k.b) this.f10117q.second).a(-this.f10109i);
            RectF rectF = this.f10116p;
            float f30 = this.f10109i;
            rectF.set(-f30, -f30, f30, f30);
            canvas.drawArc(this.f10116p, f28, f29, false, paint);
        }
        if (((f) this.f10180a).g() || this.f10107g <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        n(canvas, paint, (k.b) this.f10117q.first, f22, this.f10106f);
        n(canvas, paint, (k.b) this.f10117q.second, f22, this.f10106f);
    }

    private void n(Canvas canvas, Paint paint, k.b bVar, float f10, float f11) {
        o(canvas, paint, bVar, f10, f11, 1.0f);
    }

    private void o(Canvas canvas, Paint paint, k.b bVar, float f10, float f11, float f12) {
        float fMin = Math.min(f11, this.f10106f);
        float f13 = f10 / 2.0f;
        float fMin2 = Math.min(f13, (this.f10107g * fMin) / this.f10106f);
        RectF rectF = new RectF((-f10) / 2.0f, (-fMin) / 2.0f, f13, fMin / 2.0f);
        canvas.save();
        float[] fArr = bVar.f10193a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(i(bVar.f10194b));
        canvas.scale(f12, f12);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    private int p() {
        b bVar = this.f10180a;
        return ((f) bVar).f10149p + (((f) bVar).f10150q * 2);
    }

    @Override // com.google.android.material.progressindicator.k
    void a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        float fWidth = rect.width() / f();
        float fHeight = rect.height() / e();
        b bVar = this.f10180a;
        float f11 = (((f) bVar).f10149p / 2.0f) + ((f) bVar).f10150q;
        canvas.translate((f11 * fWidth) + rect.left, (f11 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((f) this.f10180a).f10151r != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f12 = -f11;
        canvas.clipRect(f12, f12, f11, f11);
        b bVar2 = this.f10180a;
        this.f10106f = ((f) bVar2).f10092a * f10;
        this.f10107g = Math.min(((f) bVar2).f10092a / 2, ((f) bVar2).a()) * f10;
        b bVar3 = this.f10180a;
        this.f10108h = ((f) bVar3).f10103l * f10;
        float f13 = (((f) bVar3).f10149p - ((f) bVar3).f10092a) / 2.0f;
        this.f10109i = f13;
        if (z10 || z11) {
            float f14 = ((1.0f - f10) * ((f) bVar3).f10092a) / 2.0f;
            if ((z10 && ((f) bVar3).f10098g == 2) || (z11 && ((f) bVar3).f10099h == 1)) {
                this.f10109i = f13 + f14;
            } else if ((z10 && ((f) bVar3).f10098g == 1) || (z11 && ((f) bVar3).f10099h == 2)) {
                this.f10109i = f13 - f14;
            }
        }
        if (z11 && ((f) bVar3).f10099h == 3) {
            this.f10115o = f10;
        } else {
            this.f10115o = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void c(Canvas canvas, Paint paint, k.a aVar, int i10) {
        int iA = o5.a.a(aVar.f10187c, i10);
        canvas.save();
        canvas.rotate(aVar.f10191g);
        this.f10114n = aVar.f10192h;
        float f10 = aVar.f10185a;
        float f11 = aVar.f10186b;
        int i11 = aVar.f10188d;
        m(canvas, paint, f10, f11, iA, i11, i11, aVar.f10189e, aVar.f10190f, true);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.k
    void d(Canvas canvas, Paint paint, float f10, float f11, int i10, int i11, int i12) {
        int iA = o5.a.a(i10, i11);
        this.f10114n = false;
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
        this.f10181b.rewind();
        this.f10181b.moveTo(1.0f, 0.0f);
        for (int i10 = 0; i10 < 2; i10++) {
            this.f10181b.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            this.f10181b.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            this.f10181b.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.f10181b.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
        }
        this.f10184e.reset();
        Matrix matrix = this.f10184e;
        float f10 = this.f10109i;
        matrix.setScale(f10, f10);
        this.f10181b.transform(this.f10184e);
        if (((f) this.f10180a).b(this.f10114n)) {
            this.f10183d.setPath(this.f10181b, false);
            l(this.f10183d, this.f10181b, this.f10111k);
        }
        this.f10183d.setPath(this.f10181b, false);
    }

    @Override // com.google.android.material.progressindicator.k
    void b(Canvas canvas, Paint paint, int i10, int i11) {
    }
}
