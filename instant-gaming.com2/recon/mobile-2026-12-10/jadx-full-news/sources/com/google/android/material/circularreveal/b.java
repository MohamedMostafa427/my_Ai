package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f9552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f9553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f9554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f9555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.e f9556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f9557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9558h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void actualDraw(Canvas canvas);

        boolean actualIsOpaque();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f9551a = aVar;
        View view = (View) aVar;
        this.f9552b = view;
        view.setWillNotDraw(false);
        this.f9553c = new Path();
        this.f9554d = new Paint(7);
        Paint paint = new Paint(1);
        this.f9555e = paint;
        paint.setColor(0);
    }

    private void d(Canvas canvas) {
        if (o()) {
            Rect bounds = this.f9557g.getBounds();
            float fWidth = this.f9556f.f9563a - (bounds.width() / 2.0f);
            float fHeight = this.f9556f.f9564b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.f9557g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    private float g(c.e eVar) {
        return s5.a.c(eVar.f9563a, eVar.f9564b, 0.0f, 0.0f, this.f9552b.getWidth(), this.f9552b.getHeight());
    }

    private void i() {
        this.f9552b.invalidate();
    }

    private boolean n() {
        c.e eVar = this.f9556f;
        return !(eVar == null || eVar.a());
    }

    private boolean o() {
        return (this.f9558h || this.f9557g == null || this.f9556f == null) ? false : true;
    }

    private boolean p() {
        return (this.f9558h || Color.alpha(this.f9555e.getColor()) == 0) ? false : true;
    }

    public void c(Canvas canvas) {
        Canvas canvas2;
        if (n()) {
            this.f9551a.actualDraw(canvas);
            if (p()) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, this.f9552b.getWidth(), this.f9552b.getHeight(), this.f9555e);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            this.f9551a.actualDraw(canvas2);
            if (p()) {
                canvas2.drawRect(0.0f, 0.0f, this.f9552b.getWidth(), this.f9552b.getHeight(), this.f9555e);
            }
        }
        d(canvas2);
    }

    public Drawable e() {
        return this.f9557g;
    }

    public int f() {
        return this.f9555e.getColor();
    }

    public c.e h() {
        c.e eVar = this.f9556f;
        if (eVar == null) {
            return null;
        }
        c.e eVar2 = new c.e(eVar);
        if (eVar2.a()) {
            eVar2.f9565c = g(eVar2);
        }
        return eVar2;
    }

    public boolean j() {
        return this.f9551a.actualIsOpaque() && !n();
    }

    public void k(Drawable drawable) {
        this.f9557g = drawable;
        this.f9552b.invalidate();
    }

    public void l(int i10) {
        this.f9555e.setColor(i10);
        this.f9552b.invalidate();
    }

    public void m(c.e eVar) {
        if (eVar == null) {
            this.f9556f = null;
        } else {
            c.e eVar2 = this.f9556f;
            if (eVar2 == null) {
                this.f9556f = new c.e(eVar);
            } else {
                eVar2.c(eVar);
            }
            if (s5.a.e(eVar.f9565c, g(eVar), 1.0E-4f)) {
                this.f9556f.f9565c = Float.MAX_VALUE;
            }
        }
        i();
    }

    public void a() {
    }

    public void b() {
    }
}
