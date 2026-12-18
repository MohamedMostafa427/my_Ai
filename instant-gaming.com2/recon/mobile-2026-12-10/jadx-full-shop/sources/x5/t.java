package x5;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class t extends s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18446f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f18447g = 0.0f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            t tVar = t.this;
            if (tVar.f18443c == null || tVar.f18444d.isEmpty()) {
                return;
            }
            t tVar2 = t.this;
            RectF rectF = tVar2.f18444d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, tVar2.f18447g);
        }
    }

    t(View view) {
        n(view);
    }

    private float m() {
        RectF rectF;
        o oVar = this.f18443c;
        if (oVar == null || (rectF = this.f18444d) == null) {
            return 0.0f;
        }
        return oVar.f18376f.a(rectF);
    }

    private void n(View view) {
        view.setOutlineProvider(new a());
    }

    private boolean o() {
        o oVar;
        if (this.f18444d.isEmpty() || (oVar = this.f18443c) == null) {
            return false;
        }
        return oVar.v(this.f18444d);
    }

    private boolean p() {
        o oVar;
        if (!this.f18444d.isEmpty() && (oVar = this.f18443c) != null && this.f18442b && !oVar.v(this.f18444d) && q(this.f18443c)) {
            float fA = this.f18443c.r().a(this.f18444d);
            float fA2 = this.f18443c.t().a(this.f18444d);
            float fA3 = this.f18443c.j().a(this.f18444d);
            float fA4 = this.f18443c.l().a(this.f18444d);
            if (fA == 0.0f && fA3 == 0.0f && fA2 == fA4) {
                RectF rectF = this.f18444d;
                rectF.set(rectF.left - fA2, rectF.top, rectF.right, rectF.bottom);
                this.f18447g = fA2;
                return true;
            }
            if (fA == 0.0f && fA2 == 0.0f && fA3 == fA4) {
                RectF rectF2 = this.f18444d;
                rectF2.set(rectF2.left, rectF2.top - fA3, rectF2.right, rectF2.bottom);
                this.f18447g = fA3;
                return true;
            }
            if (fA2 == 0.0f && fA4 == 0.0f && fA == fA3) {
                RectF rectF3 = this.f18444d;
                rectF3.set(rectF3.left, rectF3.top, rectF3.right + fA, rectF3.bottom);
                this.f18447g = fA;
                return true;
            }
            if (fA3 == 0.0f && fA4 == 0.0f && fA == fA2) {
                RectF rectF4 = this.f18444d;
                rectF4.set(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom + fA);
                this.f18447g = fA;
                return true;
            }
        }
        return false;
    }

    private static boolean q(o oVar) {
        return (oVar.q() instanceof n) && (oVar.s() instanceof n) && (oVar.i() instanceof n) && (oVar.k() instanceof n);
    }

    @Override // x5.s
    void b(View view) {
        this.f18447g = m();
        this.f18446f = o() || p();
        view.setClipToOutline(!j());
        if (j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // x5.s
    boolean j() {
        return !this.f18446f || this.f18441a;
    }
}
