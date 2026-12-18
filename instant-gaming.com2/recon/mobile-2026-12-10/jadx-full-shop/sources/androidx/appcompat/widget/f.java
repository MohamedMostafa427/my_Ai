package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1172b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1173c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1174d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1175e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1176f;

    f(CompoundButton compoundButton) {
        this.f1171a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1171a);
        if (drawableA != null) {
            if (this.f1174d || this.f1175e) {
                Drawable drawableMutate = h0.a.r(drawableA).mutate();
                if (this.f1174d) {
                    h0.a.o(drawableMutate, this.f1172b);
                }
                if (this.f1175e) {
                    h0.a.p(drawableMutate, this.f1173c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1171a.getDrawableState());
                }
                this.f1171a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1172b;
    }

    PorterDuff.Mode c() {
        return this.f1173c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int i11;
        int iN;
        int iN2;
        Context context = this.f1171a.getContext();
        int[] iArr = j.j.W0;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        CompoundButton compoundButton = this.f1171a;
        y0.h0(compoundButton, compoundButton.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        try {
            int i12 = j.j.Y0;
            if (!o0VarV.s(i12) || (iN2 = o0VarV.n(i12, 0)) == 0) {
                i11 = j.j.X0;
                if (o0VarV.s(i11) && (iN = o0VarV.n(i11, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f1171a;
                    compoundButton2.setButtonDrawable(k.a.b(compoundButton2.getContext(), iN));
                }
            } else {
                try {
                    CompoundButton compoundButton3 = this.f1171a;
                    compoundButton3.setButtonDrawable(k.a.b(compoundButton3.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    i11 = j.j.X0;
                    if (o0VarV.s(i11)) {
                        CompoundButton compoundButton4 = this.f1171a;
                        compoundButton4.setButtonDrawable(k.a.b(compoundButton4.getContext(), iN));
                    }
                }
            }
            int i13 = j.j.Z0;
            if (o0VarV.s(i13)) {
                androidx.core.widget.c.d(this.f1171a, o0VarV.c(i13));
            }
            int i14 = j.j.f13977a1;
            if (o0VarV.s(i14)) {
                androidx.core.widget.c.e(this.f1171a, a0.e(o0VarV.k(i14, -1), null));
            }
        } finally {
            o0VarV.x();
        }
    }

    void e() {
        if (this.f1176f) {
            this.f1176f = false;
        } else {
            this.f1176f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1172b = colorStateList;
        this.f1174d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1173c = mode;
        this.f1175e = true;
        a();
    }
}
