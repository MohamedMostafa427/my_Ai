package x5;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    o f18443c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f18441a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f18442b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    RectF f18444d = new RectF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Path f18445e = new Path();

    public static s a(View view) {
        return Build.VERSION.SDK_INT >= 33 ? new u(view) : new t(view);
    }

    private boolean d() {
        RectF rectF = this.f18444d;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    private void k() {
        if (!d() || this.f18443c == null) {
            return;
        }
        p.l().d(this.f18443c, 1.0f, this.f18444d, this.f18445e);
    }

    abstract void b(View view);

    public boolean c() {
        return this.f18441a;
    }

    public void e(Canvas canvas, n5.a.InterfaceC0204a interfaceC0204a) {
        if (!j() || this.f18445e.isEmpty()) {
            interfaceC0204a.a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f18445e);
        interfaceC0204a.a(canvas);
        canvas.restore();
    }

    public void f(View view, RectF rectF) {
        this.f18444d = rectF;
        k();
        b(view);
    }

    public void g(View view, o oVar) {
        this.f18443c = oVar;
        k();
        b(view);
    }

    public void h(View view, boolean z10) {
        if (z10 != this.f18441a) {
            this.f18441a = z10;
            b(view);
        }
    }

    public void i(View view, boolean z10) {
        this.f18442b = z10;
        b(view);
    }

    abstract boolean j();
}
