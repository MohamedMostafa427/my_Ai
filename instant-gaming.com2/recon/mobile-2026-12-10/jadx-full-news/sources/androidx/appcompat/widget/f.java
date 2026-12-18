package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1177b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1178c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1179d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1180e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1181f;

    f(CompoundButton compoundButton) {
        this.f1176a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1176a);
        if (drawableA != null) {
            if (this.f1179d || this.f1180e) {
                Drawable drawableMutate = h0.a.r(drawableA).mutate();
                if (this.f1179d) {
                    h0.a.o(drawableMutate, this.f1177b);
                }
                if (this.f1180e) {
                    h0.a.p(drawableMutate, this.f1178c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1176a.getDrawableState());
                }
                this.f1176a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1177b;
    }

    PorterDuff.Mode c() {
        return this.f1178c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int i11;
        int iN;
        int iN2;
        Context context = this.f1176a.getContext();
        int[] iArr = j.j.W0;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        CompoundButton compoundButton = this.f1176a;
        y0.h0(compoundButton, compoundButton.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        try {
            int i12 = j.j.Y0;
            if (!o0VarV.s(i12) || (iN2 = o0VarV.n(i12, 0)) == 0) {
                i11 = j.j.X0;
                if (o0VarV.s(i11) && (iN = o0VarV.n(i11, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f1176a;
                    compoundButton2.setButtonDrawable(k.a.b(compoundButton2.getContext(), iN));
                }
            } else {
                try {
                    CompoundButton compoundButton3 = this.f1176a;
                    compoundButton3.setButtonDrawable(k.a.b(compoundButton3.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    i11 = j.j.X0;
                    if (o0VarV.s(i11)) {
                        CompoundButton compoundButton4 = this.f1176a;
                        compoundButton4.setButtonDrawable(k.a.b(compoundButton4.getContext(), iN));
                    }
                }
            }
            int i13 = j.j.Z0;
            if (o0VarV.s(i13)) {
                androidx.core.widget.c.d(this.f1176a, o0VarV.c(i13));
            }
            int i14 = j.j.f13960a1;
            if (o0VarV.s(i14)) {
                androidx.core.widget.c.e(this.f1176a, a0.e(o0VarV.k(i14, -1), null));
            }
        } finally {
            o0VarV.x();
        }
    }

    void e() {
        if (this.f1181f) {
            this.f1181f = false;
        } else {
            this.f1181f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1177b = colorStateList;
        this.f1179d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1178c = mode;
        this.f1180e = true;
        a();
    }
}
