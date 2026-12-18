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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class y extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f10597a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f10598c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f10599e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CheckableImageButton f10600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ColorStateList f10601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private PorterDuff.Mode f10602j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ImageView.ScaleType f10604l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View.OnLongClickListener f10605m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10606n;

    y(TextInputLayout textInputLayout, o0 o0Var) {
        super(textInputLayout.getContext());
        this.f10597a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(k5.i.f14569m, (ViewGroup) this, false);
        this.f10600h = checkableImageButton;
        t.e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f10598c = appCompatTextView;
        j(o0Var);
        i(o0Var);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void D() {
        int i10 = (this.f10599e == null || this.f10606n) ? 8 : 0;
        setVisibility((this.f10600h.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f10598c.setVisibility(i10);
        this.f10597a.updateDummyDrawables();
    }

    private void i(o0 o0Var) {
        this.f10598c.setVisibility(8);
        this.f10598c.setId(k5.g.f14545u0);
        this.f10598c.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f10598c.setAccessibilityLiveRegion(1);
        p(o0Var.n(k5.m.Lc, 0));
        int i10 = k5.m.Mc;
        if (o0Var.s(i10)) {
            q(o0Var.c(i10));
        }
        o(o0Var.p(k5.m.Kc));
    }

    private void j(o0 o0Var) {
        if (u5.c.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.f10600h.getLayoutParams()).setMarginEnd(0);
        }
        v(null);
        w(null);
        int i10 = k5.m.Sc;
        if (o0Var.s(i10)) {
            this.f10601i = u5.c.b(getContext(), o0Var, i10);
        }
        int i11 = k5.m.Tc;
        if (o0Var.s(i11)) {
            this.f10602j = com.google.android.material.internal.c0.o(o0Var.k(i11, -1), null);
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
            this.f10600h.setVisibility(z10 ? 0 : 8);
            C();
            D();
        }
    }

    void B(r0.s sVar) {
        if (this.f10598c.getVisibility() != 0) {
            sVar.M0(this.f10600h);
        } else {
            sVar.u0(this.f10598c);
            sVar.M0(this.f10598c);
        }
    }

    void C() {
        EditText editText = this.f10597a.editText;
        if (editText == null) {
            return;
        }
        this.f10598c.setPaddingRelative(l() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(k5.e.f14462l0), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.f10599e;
    }

    ColorStateList b() {
        return this.f10598c.getTextColors();
    }

    int c() {
        return getPaddingStart() + this.f10598c.getPaddingStart() + (l() ? this.f10600h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f10600h.getLayoutParams()).getMarginEnd() : 0);
    }

    TextView d() {
        return this.f10598c;
    }

    CharSequence e() {
        return this.f10600h.getContentDescription();
    }

    Drawable f() {
        return this.f10600h.getDrawable();
    }

    int g() {
        return this.f10603k;
    }

    ImageView.ScaleType h() {
        return this.f10604l;
    }

    boolean k() {
        return this.f10600h.isCheckable();
    }

    boolean l() {
        return this.f10600h.getVisibility() == 0;
    }

    void m(boolean z10) {
        this.f10606n = z10;
        D();
    }

    void n() {
        t.d(this.f10597a, this.f10600h, this.f10601i);
    }

    void o(CharSequence charSequence) {
        this.f10599e = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f10598c.setText(charSequence);
        D();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        C();
    }

    void p(int i10) {
        androidx.core.widget.m.m(this.f10598c, i10);
    }

    void q(ColorStateList colorStateList) {
        this.f10598c.setTextColor(colorStateList);
    }

    void r(boolean z10) {
        this.f10600h.setCheckable(z10);
    }

    void s(CharSequence charSequence) {
        if (e() != charSequence) {
            this.f10600h.setContentDescription(charSequence);
        }
    }

    void t(Drawable drawable) {
        this.f10600h.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f10597a, this.f10600h, this.f10601i, this.f10602j);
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
        if (i10 != this.f10603k) {
            this.f10603k = i10;
            t.g(this.f10600h, i10);
        }
    }

    void v(View.OnClickListener onClickListener) {
        t.h(this.f10600h, onClickListener, this.f10605m);
    }

    void w(View.OnLongClickListener onLongClickListener) {
        this.f10605m = onLongClickListener;
        t.i(this.f10600h, onLongClickListener);
    }

    void x(ImageView.ScaleType scaleType) {
        this.f10604l = scaleType;
        t.j(this.f10600h, scaleType);
    }

    void y(ColorStateList colorStateList) {
        if (this.f10601i != colorStateList) {
            this.f10601i = colorStateList;
            t.a(this.f10597a, this.f10600h, colorStateList, this.f10602j);
        }
    }

    void z(PorterDuff.Mode mode) {
        if (this.f10602j != mode) {
            this.f10602j = mode;
            t.a(this.f10597a, this.f10600h, this.f10601i, mode);
        }
    }
}
