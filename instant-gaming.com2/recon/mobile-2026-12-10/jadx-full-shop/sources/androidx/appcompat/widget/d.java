package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1119a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m0 f1122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m0 f1123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m0 f1124f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1121c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f1120b = g.b();

    d(View view) {
        this.f1119a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1124f == null) {
            this.f1124f = new m0();
        }
        m0 m0Var = this.f1124f;
        m0Var.a();
        ColorStateList colorStateListR = y0.r(this.f1119a);
        if (colorStateListR != null) {
            m0Var.f1255d = true;
            m0Var.f1252a = colorStateListR;
        }
        PorterDuff.Mode modeS = y0.s(this.f1119a);
        if (modeS != null) {
            m0Var.f1254c = true;
            m0Var.f1253b = modeS;
        }
        if (!m0Var.f1255d && !m0Var.f1254c) {
            return false;
        }
        g.i(drawable, m0Var, this.f1119a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f1122d != null;
    }

    void b() {
        Drawable background = this.f1119a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            m0 m0Var = this.f1123e;
            if (m0Var != null) {
                g.i(background, m0Var, this.f1119a.getDrawableState());
                return;
            }
            m0 m0Var2 = this.f1122d;
            if (m0Var2 != null) {
                g.i(background, m0Var2, this.f1119a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        m0 m0Var = this.f1123e;
        if (m0Var != null) {
            return m0Var.f1252a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        m0 m0Var = this.f1123e;
        if (m0Var != null) {
            return m0Var.f1253b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i10) {
        Context context = this.f1119a.getContext();
        int[] iArr = j.j.f13980a4;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        View view = this.f1119a;
        y0.h0(view, view.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        try {
            int i11 = j.j.f13986b4;
            if (o0VarV.s(i11)) {
                this.f1121c = o0VarV.n(i11, -1);
                ColorStateList colorStateListF = this.f1120b.f(this.f1119a.getContext(), this.f1121c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            int i12 = j.j.f13992c4;
            if (o0VarV.s(i12)) {
                y0.n0(this.f1119a, o0VarV.c(i12));
            }
            int i13 = j.j.f13998d4;
            if (o0VarV.s(i13)) {
                y0.o0(this.f1119a, a0.e(o0VarV.k(i13, -1), null));
            }
        } finally {
            o0VarV.x();
        }
    }

    void f(Drawable drawable) {
        this.f1121c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f1121c = i10;
        g gVar = this.f1120b;
        h(gVar != null ? gVar.f(this.f1119a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1122d == null) {
                this.f1122d = new m0();
            }
            m0 m0Var = this.f1122d;
            m0Var.f1252a = colorStateList;
            m0Var.f1255d = true;
        } else {
            this.f1122d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1123e == null) {
            this.f1123e = new m0();
        }
        m0 m0Var = this.f1123e;
        m0Var.f1252a = colorStateList;
        m0Var.f1255d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1123e == null) {
            this.f1123e = new m0();
        }
        m0 m0Var = this.f1123e;
        m0Var.f1253b = mode;
        m0Var.f1254c = true;
        b();
    }
}
