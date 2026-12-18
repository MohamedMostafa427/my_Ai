package com.google.android.material.loadingindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import k1.m;
import k1.u;
import k1.x;
import x5.k;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u[] f10044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final m[] f10045e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f10046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Path f10047b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Matrix f10048c = new Matrix();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f10051c;

        protected a() {
        }
    }

    static {
        u[] uVarArr = {k.Q(k.E, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18362y, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18355r, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18351n, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18357t, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18359v, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18350m, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f))};
        f10044d = uVarArr;
        f10045e = new m[uVarArr.length];
        int i10 = 0;
        while (true) {
            u[] uVarArr2 = f10044d;
            if (i10 >= uVarArr2.length) {
                return;
            }
            int i11 = i10 + 1;
            f10045e[i10] = new m(uVarArr2[i10], uVarArr2[i11 % uVarArr2.length]);
            i10 = i11;
        }
    }

    public c(d dVar) {
        this.f10046a = dVar;
    }

    void a(Canvas canvas, Rect rect) {
        canvas.translate(rect.centerX(), rect.centerY());
        if (this.f10046a.f10052a) {
            float fMin = Math.min(rect.width() / e(), rect.height() / d());
            canvas.scale(fMin, fMin);
        }
        canvas.clipRect((-e()) / 2.0f, (-d()) / 2.0f, e() / 2.0f, d() / 2.0f);
        canvas.rotate(-90.0f);
    }

    void b(Canvas canvas, Paint paint, int i10, int i11) {
        d dVar = this.f10046a;
        float fMin = Math.min(dVar.f10054c, dVar.f10055d) / 2.0f;
        paint.setColor(o5.a.a(i10, i11));
        paint.setStyle(Paint.Style.FILL);
        d dVar2 = this.f10046a;
        int i12 = dVar2.f10054c;
        int i13 = dVar2.f10055d;
        canvas.drawRoundRect(new RectF((-i12) / 2.0f, (-i13) / 2.0f, i12 / 2.0f, i13 / 2.0f), fMin, fMin, paint);
    }

    void c(Canvas canvas, Paint paint, a aVar, int i10) {
        paint.setColor(o5.a.a(aVar.f10049a, i10));
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        canvas.rotate(aVar.f10051c);
        this.f10047b.rewind();
        int iFloor = (int) Math.floor(aVar.f10050b);
        m[] mVarArr = f10045e;
        x.b(mVarArr[s5.a.d(iFloor, mVarArr.length)], aVar.f10050b - iFloor, this.f10047b);
        Matrix matrix = this.f10048c;
        int i11 = this.f10046a.f10053b;
        matrix.setScale(i11 / 2.0f, i11 / 2.0f);
        this.f10047b.transform(this.f10048c);
        canvas.drawPath(this.f10047b, paint);
        canvas.restore();
    }

    int d() {
        d dVar = this.f10046a;
        return Math.max(dVar.f10054c, dVar.f10053b);
    }

    int e() {
        d dVar = this.f10046a;
        return Math.max(dVar.f10055d, dVar.f10053b);
    }
}
