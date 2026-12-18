package x5;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    o f18427c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f18425a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f18426b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    RectF f18428d = new RectF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Path f18429e = new Path();

    public static s a(View view) {
        return Build.VERSION.SDK_INT >= 33 ? new u(view) : new t(view);
    }

    private boolean d() {
        RectF rectF = this.f18428d;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    private void k() {
        if (!d() || this.f18427c == null) {
            return;
        }
        p.l().d(this.f18427c, 1.0f, this.f18428d, this.f18429e);
    }

    abstract void b(View view);

    public boolean c() {
        return this.f18425a;
    }

    public void e(Canvas canvas, n5.a.InterfaceC0203a interfaceC0203a) {
        if (!j() || this.f18429e.isEmpty()) {
            interfaceC0203a.a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f18429e);
        interfaceC0203a.a(canvas);
        canvas.restore();
    }

    public void f(View view, RectF rectF) {
        this.f18428d = rectF;
        k();
        b(view);
    }

    public void g(View view, o oVar) {
        this.f18427c = oVar;
        k();
        b(view);
    }

    public void h(View view, boolean z10) {
        if (z10 != this.f18425a) {
            this.f18425a = z10;
            b(view);
        }
    }

    public void i(View view, boolean z10) {
        this.f18426b = z10;
        b(view);
    }

    abstract boolean j();
}
