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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u[] f10030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final m[] f10031e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f10032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Path f10033b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Matrix f10034c = new Matrix();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f10037c;

        protected a() {
        }
    }

    static {
        u[] uVarArr = {k.Q(k.E, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18346y, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18339r, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18335n, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18341t, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18343v, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), k.Q(k.f18334m, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f))};
        f10030d = uVarArr;
        f10031e = new m[uVarArr.length];
        int i10 = 0;
        while (true) {
            u[] uVarArr2 = f10030d;
            if (i10 >= uVarArr2.length) {
                return;
            }
            int i11 = i10 + 1;
            f10031e[i10] = new m(uVarArr2[i10], uVarArr2[i11 % uVarArr2.length]);
            i10 = i11;
        }
    }

    public c(d dVar) {
        this.f10032a = dVar;
    }

    void a(Canvas canvas, Rect rect) {
        canvas.translate(rect.centerX(), rect.centerY());
        if (this.f10032a.f10038a) {
            float fMin = Math.min(rect.width() / e(), rect.height() / d());
            canvas.scale(fMin, fMin);
        }
        canvas.clipRect((-e()) / 2.0f, (-d()) / 2.0f, e() / 2.0f, d() / 2.0f);
        canvas.rotate(-90.0f);
    }

    void b(Canvas canvas, Paint paint, int i10, int i11) {
        d dVar = this.f10032a;
        float fMin = Math.min(dVar.f10040c, dVar.f10041d) / 2.0f;
        paint.setColor(o5.a.a(i10, i11));
        paint.setStyle(Paint.Style.FILL);
        d dVar2 = this.f10032a;
        int i12 = dVar2.f10040c;
        int i13 = dVar2.f10041d;
        canvas.drawRoundRect(new RectF((-i12) / 2.0f, (-i13) / 2.0f, i12 / 2.0f, i13 / 2.0f), fMin, fMin, paint);
    }

    void c(Canvas canvas, Paint paint, a aVar, int i10) {
        paint.setColor(o5.a.a(aVar.f10035a, i10));
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        canvas.rotate(aVar.f10037c);
        this.f10033b.rewind();
        int iFloor = (int) Math.floor(aVar.f10036b);
        m[] mVarArr = f10031e;
        x.b(mVarArr[s5.a.d(iFloor, mVarArr.length)], aVar.f10036b - iFloor, this.f10033b);
        Matrix matrix = this.f10034c;
        int i11 = this.f10032a.f10039b;
        matrix.setScale(i11 / 2.0f, i11 / 2.0f);
        this.f10033b.transform(this.f10034c);
        canvas.drawPath(this.f10033b, paint);
        canvas.restore();
    }

    int d() {
        d dVar = this.f10032a;
        return Math.max(dVar.f10040c, dVar.f10039b);
    }

    int e() {
        d dVar = this.f10032a;
        return Math.max(dVar.f10041d, dVar.f10039b);
    }
}
