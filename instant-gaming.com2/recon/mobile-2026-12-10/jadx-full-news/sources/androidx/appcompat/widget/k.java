package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f1233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m0 f1234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m0 f1235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m0 f1236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1237e = 0;

    public k(ImageView imageView) {
        this.f1233a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1236d == null) {
            this.f1236d = new m0();
        }
        m0 m0Var = this.f1236d;
        m0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.i.a(this.f1233a);
        if (colorStateListA != null) {
            m0Var.f1260d = true;
            m0Var.f1257a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.i.b(this.f1233a);
        if (modeB != null) {
            m0Var.f1259c = true;
            m0Var.f1258b = modeB;
        }
        if (!m0Var.f1260d && !m0Var.f1259c) {
            return false;
        }
        g.i(drawable, m0Var, this.f1233a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f1234b != null;
    }

    void b() {
        if (this.f1233a.getDrawable() != null) {
            this.f1233a.getDrawable().setLevel(this.f1237e);
        }
    }

    void c() {
        Drawable drawable = this.f1233a.getDrawable();
        if (drawable != null) {
            a0.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            m0 m0Var = this.f1235c;
            if (m0Var != null) {
                g.i(drawable, m0Var, this.f1233a.getDrawableState());
                return;
            }
            m0 m0Var2 = this.f1234b;
            if (m0Var2 != null) {
                g.i(drawable, m0Var2, this.f1233a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        m0 m0Var = this.f1235c;
        if (m0Var != null) {
            return m0Var.f1257a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        m0 m0Var = this.f1235c;
        if (m0Var != null) {
            return m0Var.f1258b;
        }
        return null;
    }

    boolean f() {
        return !(this.f1233a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int iN;
        Context context = this.f1233a.getContext();
        int[] iArr = j.j.R;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        ImageView imageView = this.f1233a;
        y0.h0(imageView, imageView.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        try {
            Drawable drawable = this.f1233a.getDrawable();
            if (drawable == null && (iN = o0VarV.n(j.j.S, -1)) != -1 && (drawable = k.a.b(this.f1233a.getContext(), iN)) != null) {
                this.f1233a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                a0.b(drawable);
            }
            int i11 = j.j.T;
            if (o0VarV.s(i11)) {
                androidx.core.widget.i.c(this.f1233a, o0VarV.c(i11));
            }
            int i12 = j.j.U;
            if (o0VarV.s(i12)) {
                androidx.core.widget.i.d(this.f1233a, a0.e(o0VarV.k(i12, -1), null));
            }
        } finally {
            o0VarV.x();
        }
    }

    void h(Drawable drawable) {
        this.f1237e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable drawableB = k.a.b(this.f1233a.getContext(), i10);
            if (drawableB != null) {
                a0.b(drawableB);
            }
            this.f1233a.setImageDrawable(drawableB);
        } else {
            this.f1233a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f1235c == null) {
            this.f1235c = new m0();
        }
        m0 m0Var = this.f1235c;
        m0Var.f1257a = colorStateList;
        m0Var.f1260d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f1235c == null) {
            this.f1235c = new m0();
        }
        m0 m0Var = this.f1235c;
        m0Var.f1258b = mode;
        m0Var.f1259c = true;
        c();
    }
}
