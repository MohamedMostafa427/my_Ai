package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.o0;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class y extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f10583a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f10584c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f10585e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CheckableImageButton f10586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ColorStateList f10587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PorterDuff.Mode f10588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ImageView.ScaleType f10590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View.OnLongClickListener f10591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10592n;

    y(TextInputLayout textInputLayout, o0 o0Var) {
        super(textInputLayout.getContext());
        this.f10583a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(k5.i.f14552m, (ViewGroup) this, false);
        this.f10586h = checkableImageButton;
        t.e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f10584c = appCompatTextView;
        j(o0Var);
        i(o0Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void D() {
        int i10 = (this.f10585e == null || this.f10592n) ? 8 : 0;
        setVisibility((this.f10586h.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f10584c.setVisibility(i10);
        this.f10583a.updateDummyDrawables();
    }

    private void i(o0 o0Var) {
        this.f10584c.setVisibility(8);
        this.f10584c.setId(k5.g.f14528u0);
        this.f10584c.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f10584c.setAccessibilityLiveRegion(1);
        p(o0Var.n(k5.m.Lc, 0));
        int i10 = k5.m.Mc;
        if (o0Var.s(i10)) {
            q(o0Var.c(i10));
        }
        o(o0Var.p(k5.m.Kc));
    }

    private void j(o0 o0Var) {
        if (u5.c.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.f10586h.getLayoutParams()).setMarginEnd(0);
        }
        v(null);
        w(null);
        int i10 = k5.m.Sc;
        if (o0Var.s(i10)) {
            this.f10587i = u5.c.b(getContext(), o0Var, i10);
        }
        int i11 = k5.m.Tc;
        if (o0Var.s(i11)) {
            this.f10588j = com.google.android.material.internal.c0.o(o0Var.k(i11, -1), null);
        }
        int i12 = k5.m.Pc;
        if (o0Var.s(i12)) {
            t(o0Var.g(i12));
            int i13 = k5.m.Oc;
            if (o0Var.s(i13)) {
                s(o0Var.p(i13));
            }
            r(o0Var.a(k5.m.Nc, true));
        }
        u(o0Var.f(k5.m.Qc, getResources().getDimensionPixelSize(k5.e.M0)));
        int i14 = k5.m.Rc;
        if (o0Var.s(i14)) {
            x(t.b(o0Var.k(i14, -1)));
        }
    }

    void A(boolean z10) {
        if (l() != z10) {
            this.f10586h.setVisibility(z10 ? 0 : 8);
            C();
            D();
        }
    }

    void B(r0.s sVar) {
        if (this.f10584c.getVisibility() != 0) {
            sVar.M0(this.f10586h);
        } else {
            sVar.u0(this.f10584c);
            sVar.M0(this.f10584c);
        }
    }

    void C() {
        EditText editText = this.f10583a.editText;
        if (editText == null) {
            return;
        }
        this.f10584c.setPaddingRelative(l() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(k5.e.f14445l0), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.f10585e;
    }

    ColorStateList b() {
        return this.f10584c.getTextColors();
    }

    int c() {
        return getPaddingStart() + this.f10584c.getPaddingStart() + (l() ? this.f10586h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f10586h.getLayoutParams()).getMarginEnd() : 0);
    }

    TextView d() {
        return this.f10584c;
    }

    CharSequence e() {
        return this.f10586h.getContentDescription();
    }

    Drawable f() {
        return this.f10586h.getDrawable();
    }

    int g() {
        return this.f10589k;
    }

    ImageView.ScaleType h() {
        return this.f10590l;
    }

    boolean k() {
        return this.f10586h.isCheckable();
    }

    boolean l() {
        return this.f10586h.getVisibility() == 0;
    }

    void m(boolean z10) {
        this.f10592n = z10;
        D();
    }

    void n() {
        t.d(this.f10583a, this.f10586h, this.f10587i);
    }

    void o(CharSequence charSequence) {
        this.f10585e = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f10584c.setText(charSequence);
        D();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        C();
    }

    void p(int i10) {
        androidx.core.widget.m.m(this.f10584c, i10);
    }

    void q(ColorStateList colorStateList) {
        this.f10584c.setTextColor(colorStateList);
    }

    void r(boolean z10) {
        this.f10586h.setCheckable(z10);
    }

    void s(CharSequence charSequence) {
        if (e() != charSequence) {
            this.f10586h.setContentDescription(charSequence);
        }
    }

    void t(Drawable drawable) {
        this.f10586h.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f10583a, this.f10586h, this.f10587i, this.f10588j);
            A(true);
            n();
        } else {
            A(false);
            v(null);
            w(null);
            s(null);
        }
    }

    void u(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f10589k) {
            this.f10589k = i10;
            t.g(this.f10586h, i10);
        }
    }

    void v(View.OnClickListener onClickListener) {
        t.h(this.f10586h, onClickListener, this.f10591m);
    }

    void w(View.OnLongClickListener onLongClickListener) {
        this.f10591m = onLongClickListener;
        t.i(this.f10586h, onLongClickListener);
    }

    void x(ImageView.ScaleType scaleType) {
        this.f10590l = scaleType;
        t.j(this.f10586h, scaleType);
    }

    void y(ColorStateList colorStateList) {
        if (this.f10587i != colorStateList) {
            this.f10587i = colorStateList;
            t.a(this.f10583a, this.f10586h, colorStateList, this.f10588j);
        }
    }

    void z(PorterDuff.Mode mode) {
        if (this.f10588j != mode) {
            this.f10588j = mode;
            t.a(this.f10583a, this.f10586h, this.f10587i, mode);
        }
    }
}
