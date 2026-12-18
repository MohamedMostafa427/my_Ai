package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f1136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1137b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1138c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1139d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1140e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1141f;

    e(CheckedTextView checkedTextView) {
        this.f1136a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f1136a);
        if (drawableA != null) {
            if (this.f1139d || this.f1140e) {
                Drawable drawableMutate = h0.a.r(drawableA).mutate();
                if (this.f1139d) {
                    h0.a.o(drawableMutate, this.f1137b);
                }
                if (this.f1140e) {
                    h0.a.p(drawableMutate, this.f1138c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1136a.getDrawableState());
                }
                this.f1136a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1137b;
    }

    PorterDuff.Mode c() {
        return this.f1138c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int i11;
        int iN;
        int iN2;
        Context context = this.f1136a.getContext();
        int[] iArr = j.j.R0;
        o0 o0VarV = o0.v(context, attributeSet, iArr, i10, 0);
        CheckedTextView checkedTextView = this.f1136a;
        y0.h0(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, o0VarV.r(), i10, 0);
        try {
            int i12 = j.j.T0;
            if (!o0VarV.s(i12) || (iN2 = o0VarV.n(i12, 0)) == 0) {
                i11 = j.j.S0;
                if (o0VarV.s(i11) && (iN = o0VarV.n(i11, 0)) != 0) {
                    CheckedTextView checkedTextView2 = this.f1136a;
                    checkedTextView2.setCheckMarkDrawable(k.a.b(checkedTextView2.getContext(), iN));
                }
            } else {
                try {
                    CheckedTextView checkedTextView3 = this.f1136a;
                    checkedTextView3.setCheckMarkDrawable(k.a.b(checkedTextView3.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    i11 = j.j.S0;
                    if (o0VarV.s(i11)) {
                        CheckedTextView checkedTextView4 = this.f1136a;
                        checkedTextView4.setCheckMarkDrawable(k.a.b(checkedTextView4.getContext(), iN));
                    }
                }
            }
            int i13 = j.j.U0;
            if (o0VarV.s(i13)) {
                androidx.core.widget.b.b(this.f1136a, o0VarV.c(i13));
            }
            int i14 = j.j.V0;
            if (o0VarV.s(i14)) {
                androidx.core.widget.b.c(this.f1136a, a0.e(o0VarV.k(i14, -1), null));
            }
        } finally {
            o0VarV.x();
        }
    }

    void e() {
        if (this.f1141f) {
            this.f1141f = false;
        } else {
            this.f1141f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1137b = colorStateList;
        this.f1139d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1138c = mode;
        this.f1140e = true;
        a();
    }
}
