package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f9566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f9567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f9568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f9569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.e f9570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f9571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9572h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void actualDraw(Canvas canvas);

        boolean actualIsOpaque();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f9565a = aVar;
        View view = (View) aVar;
        this.f9566b = view;
        view.setWillNotDraw(false);
        this.f9567c = new Path();
        this.f9568d = new Paint(7);
        Paint paint = new Paint(1);
        this.f9569e = paint;
        paint.setColor(0);
    }

    private void d(Canvas canvas) {
        if (o()) {
            Rect bounds = this.f9571g.getBounds();
            float fWidth = this.f9570f.f9577a - (bounds.width() / 2.0f);
            float fHeight = this.f9570f.f9578b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.f9571g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    private float g(c.e eVar) {
        return s5.a.c(eVar.f9577a, eVar.f9578b, 0.0f, 0.0f, this.f9566b.getWidth(), this.f9566b.getHeight());
    }

    private void i() {
        this.f9566b.invalidate();
    }

    private boolean n() {
        c.e eVar = this.f9570f;
        return !(eVar == null || eVar.a());
    }

    private boolean o() {
        return (this.f9572h || this.f9571g == null || this.f9570f == null) ? false : true;
    }

    private boolean p() {
        return (this.f9572h || Color.alpha(this.f9569e.getColor()) == 0) ? false : true;
    }

    public void c(Canvas canvas) {
        Canvas canvas2;
        if (n()) {
            this.f9565a.actualDraw(canvas);
            if (p()) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, this.f9566b.getWidth(), this.f9566b.getHeight(), this.f9569e);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            this.f9565a.actualDraw(canvas2);
            if (p()) {
                canvas2.drawRect(0.0f, 0.0f, this.f9566b.getWidth(), this.f9566b.getHeight(), this.f9569e);
            }
        }
        d(canvas2);
    }

    public Drawable e() {
        return this.f9571g;
    }

    public int f() {
        return this.f9569e.getColor();
    }

    public c.e h() {
        c.e eVar = this.f9570f;
        if (eVar == null) {
            return null;
        }
        c.e eVar2 = new c.e(eVar);
        if (eVar2.a()) {
            eVar2.f9579c = g(eVar2);
        }
        return eVar2;
    }

    public boolean j() {
        return this.f9565a.actualIsOpaque() && !n();
    }

    public void k(Drawable drawable) {
        this.f9571g = drawable;
        this.f9566b.invalidate();
    }

    public void l(int i10) {
        this.f9569e.setColor(i10);
        this.f9566b.invalidate();
    }

    public void m(c.e eVar) {
        if (eVar == null) {
            this.f9570f = null;
        } else {
            c.e eVar2 = this.f9570f;
            if (eVar2 == null) {
                this.f9570f = new c.e(eVar);
            } else {
                eVar2.c(eVar);
            }
            if (s5.a.e(eVar.f9579c, g(eVar), 1.0E-4f)) {
                this.f9570f.f9579c = Float.MAX_VALUE;
            }
        }
        i();
    }

    public void a() {
    }

    public void b() {
    }
}
