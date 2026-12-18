package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.o0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class r extends LinearLayout {
    private final TextInputLayout.g A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f10528a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FrameLayout f10529c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CheckableImageButton f10530e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f10531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f10532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View.OnLongClickListener f10533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CheckableImageButton f10534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f10535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f10536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final LinkedHashSet f10537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f10538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PorterDuff.Mode f10539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView.ScaleType f10541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnLongClickListener f10542s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f10543t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TextView f10544u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f10545v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private EditText f10546w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AccessibilityManager f10547x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f10548y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final TextWatcher f10549z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends com.google.android.material.internal.y {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            r.this.o().a(editable);
        }

        @Override // com.google.android.material.internal.y, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            r.this.o().b(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements TextInputLayout.g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout) {
            if (r.this.f10546w == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.f10546w != null) {
                r.this.f10546w.removeTextChangedListener(r.this.f10549z);
                if (r.this.f10546w.getOnFocusChangeListener() == r.this.o().e()) {
                    r.this.f10546w.setOnFocusChangeListener(null);
                }
            }
            r.this.f10546w = textInputLayout.getEditText();
            if (r.this.f10546w != null) {
                r.this.f10546w.addTextChangedListener(r.this.f10549z);
            }
            r.this.o().n(r.this.f10546w);
            r rVar = r.this;
            rVar.m0(rVar.o());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.h();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.R();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f10553a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f10554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10556d;

        d(r rVar, o0 o0Var) {
            this.f10554b = rVar;
            this.f10555c = o0Var.n(k5.m.ec, 0);
            this.f10556d = o0Var.n(k5.m.Dc, 0);
        }

        private s b(int i10) {
            if (i10 == -1) {
                return new g(this.f10554b);
            }
            if (i10 == 0) {
                return new v(this.f10554b);
            }
            if (i10 == 1) {
                return new x(this.f10554b, this.f10556d);
            }
            if (i10 == 2) {
                return new f(this.f10554b);
            }
            if (i10 == 3) {
                return new p(this.f10554b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        s c(int i10) {
            s sVar = (s) this.f10553a.get(i10);
            if (sVar != null) {
                return sVar;
            }
            s sVarB = b(i10);
            this.f10553a.append(i10, sVarB);
            return sVarB;
        }
    }

    r(TextInputLayout textInputLayout, o0 o0Var) {
        super(textInputLayout.getContext());
        this.f10536m = 0;
        this.f10537n = new LinkedHashSet();
        this.f10549z = new a();
        b bVar = new b();
        this.A = bVar;
        this.f10547x = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f10528a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f10529c = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonK = k(this, layoutInflaterFrom, k5.g.f14535p0);
        this.f10530e = checkableImageButtonK;
        CheckableImageButton checkableImageButtonK2 = k(frameLayout, layoutInflaterFrom, k5.g.f14533o0);
        this.f10534k = checkableImageButtonK2;
        this.f10535l = new d(this, o0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f10544u = appCompatTextView;
        E(o0Var);
        D(o0Var);
        F(o0Var);
        frameLayout.addView(checkableImageButtonK2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonK);
        textInputLayout.addOnEditTextAttachedListener(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B0() {
        this.f10529c.setVisibility((this.f10534k.getVisibility() != 0 || J()) ? 8 : 0);
        setVisibility((I() || J() || ((this.f10543t == null || this.f10545v) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void C0() {
        this.f10530e.setVisibility(u() != null && this.f10528a.isErrorEnabled() && this.f10528a.shouldShowError() ? 0 : 8);
        B0();
        D0();
        if (C()) {
            return;
        }
        this.f10528a.updateDummyDrawables();
    }

    private void D(o0 o0Var) {
        int i10 = k5.m.Ec;
        if (!o0Var.s(i10)) {
            int i11 = k5.m.ic;
            if (o0Var.s(i11)) {
                this.f10538o = u5.c.b(getContext(), o0Var, i11);
            }
            int i12 = k5.m.jc;
            if (o0Var.s(i12)) {
                this.f10539p = com.google.android.material.internal.c0.o(o0Var.k(i12, -1), null);
            }
        }
        int i13 = k5.m.gc;
        if (o0Var.s(i13)) {
            Z(o0Var.k(i13, 0));
            int i14 = k5.m.dc;
            if (o0Var.s(i14)) {
                V(o0Var.p(i14));
            }
            T(o0Var.a(k5.m.cc, true));
        } else if (o0Var.s(i10)) {
            int i15 = k5.m.Fc;
            if (o0Var.s(i15)) {
                this.f10538o = u5.c.b(getContext(), o0Var, i15);
            }
            int i16 = k5.m.Gc;
            if (o0Var.s(i16)) {
                this.f10539p = com.google.android.material.internal.c0.o(o0Var.k(i16, -1), null);
            }
            Z(o0Var.a(i10, false) ? 1 : 0);
            V(o0Var.p(k5.m.Cc));
        }
        Y(o0Var.f(k5.m.fc, getResources().getDimensionPixelSize(k5.e.M0)));
        int i17 = k5.m.hc;
        if (o0Var.s(i17)) {
            c0(t.b(o0Var.k(i17, -1)));
        }
    }

    private void E(o0 o0Var) {
        int i10 = k5.m.oc;
        if (o0Var.s(i10)) {
            this.f10531h = u5.c.b(getContext(), o0Var, i10);
        }
        int i11 = k5.m.pc;
        if (o0Var.s(i11)) {
            this.f10532i = com.google.android.material.internal.c0.o(o0Var.k(i11, -1), null);
        }
        int i12 = k5.m.nc;
        if (o0Var.s(i12)) {
            h0(o0Var.g(i12));
        }
        this.f10530e.setContentDescription(getResources().getText(k5.k.f14595h));
        this.f10530e.setImportantForAccessibility(2);
        this.f10530e.setClickable(false);
        this.f10530e.setPressable(false);
        this.f10530e.setCheckable(false);
        this.f10530e.setFocusable(false);
    }

    private void E0() {
        int visibility = this.f10544u.getVisibility();
        int i10 = (this.f10543t == null || this.f10545v) ? 8 : 0;
        if (visibility != i10) {
            o().q(i10 == 0);
        }
        B0();
        this.f10544u.setVisibility(i10);
        this.f10528a.updateDummyDrawables();
    }

    private void F(o0 o0Var) {
        this.f10544u.setVisibility(8);
        this.f10544u.setId(k5.g.f14547v0);
        this.f10544u.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.f10544u.setAccessibilityLiveRegion(1);
        v0(o0Var.n(k5.m.Vc, 0));
        int i10 = k5.m.Wc;
        if (o0Var.s(i10)) {
            w0(o0Var.c(i10));
        }
        u0(o0Var.p(k5.m.Uc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f10548y;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f10547x) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f10548y == null || this.f10547x == null || !isAttachedToWindow()) {
            return;
        }
        this.f10547x.addTouchExplorationStateChangeListener(this.f10548y);
    }

    private CheckableImageButton k(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(k5.i.f14568l, viewGroup, false);
        checkableImageButton.setId(i10);
        t.e(checkableImageButton);
        if (u5.c.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    private void l(int i10) {
        Iterator it = this.f10537n.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(s sVar) {
        if (this.f10546w == null) {
            return;
        }
        if (sVar.e() != null) {
            this.f10546w.setOnFocusChangeListener(sVar.e());
        }
        if (sVar.g() != null) {
            this.f10534k.setOnFocusChangeListener(sVar.g());
        }
    }

    private int v(s sVar) {
        int i10 = this.f10535l.f10555c;
        return i10 == 0 ? sVar.d() : i10;
    }

    private void x0(s sVar) {
        sVar.s();
        this.f10548y = sVar.h();
        h();
    }

    private void y0(s sVar) {
        R();
        this.f10548y = null;
        sVar.u();
    }

    private void z0(boolean z10) {
        if (!z10 || p() == null) {
            t.a(this.f10528a, this.f10534k, this.f10538o, this.f10539p);
            return;
        }
        Drawable drawableMutate = h0.a.r(p()).mutate();
        drawableMutate.setTint(this.f10528a.getErrorCurrentTextColors());
        this.f10534k.setImageDrawable(drawableMutate);
    }

    int A() {
        return getPaddingEnd() + this.f10544u.getPaddingEnd() + ((I() || J()) ? this.f10534k.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f10534k.getLayoutParams()).getMarginStart() : 0);
    }

    void A0(boolean z10) {
        if (this.f10536m == 1) {
            this.f10534k.performClick();
            if (z10) {
                this.f10534k.jumpDrawablesToCurrentState();
            }
        }
    }

    TextView B() {
        return this.f10544u;
    }

    boolean C() {
        return this.f10536m != 0;
    }

    void D0() {
        if (this.f10528a.editText == null) {
            return;
        }
        this.f10544u.setPaddingRelative(getContext().getResources().getDimensionPixelSize(k5.e.f14462l0), this.f10528a.editText.getPaddingTop(), (I() || J()) ? 0 : this.f10528a.editText.getPaddingEnd(), this.f10528a.editText.getPaddingBottom());
    }

    boolean G() {
        return this.f10534k.isCheckable();
    }

    boolean H() {
        return C() && this.f10534k.isChecked();
    }

    boolean I() {
        return this.f10529c.getVisibility() == 0 && this.f10534k.getVisibility() == 0;
    }

    boolean J() {
        return this.f10530e.getVisibility() == 0;
    }

    boolean K() {
        return this.f10536m == 1;
    }

    void L(boolean z10) {
        this.f10545v = z10;
        E0();
    }

    void M() {
        C0();
        O();
        N();
        if (o().t()) {
            z0(this.f10528a.shouldShowError());
        }
    }

    void N() {
        t.d(this.f10528a, this.f10534k, this.f10538o);
    }

    void O() {
        t.d(this.f10528a, this.f10530e, this.f10531h);
    }

    void P(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        s sVarO = o();
        boolean z12 = true;
        if (!sVarO.l() || (zIsChecked = this.f10534k.isChecked()) == sVarO.m()) {
            z11 = false;
        } else {
            this.f10534k.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!sVarO.j() || (zIsActivated = this.f10534k.isActivated()) == sVarO.k()) {
            z12 = z11;
        } else {
            S(!zIsActivated);
        }
        if (z10 || z12) {
            N();
        }
    }

    void Q(TextInputLayout.h hVar) {
        this.f10537n.remove(hVar);
    }

    void S(boolean z10) {
        this.f10534k.setActivated(z10);
    }

    void T(boolean z10) {
        this.f10534k.setCheckable(z10);
    }

    void U(int i10) {
        V(i10 != 0 ? getResources().getText(i10) : null);
    }

    void V(CharSequence charSequence) {
        if (n() != charSequence) {
            this.f10534k.setContentDescription(charSequence);
        }
    }

    void W(int i10) {
        X(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    void X(Drawable drawable) {
        this.f10534k.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f10528a, this.f10534k, this.f10538o, this.f10539p);
            N();
        }
    }

    void Y(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f10540q) {
            this.f10540q = i10;
            t.g(this.f10534k, i10);
            t.g(this.f10530e, i10);
        }
    }

    void Z(int i10) {
        if (this.f10536m == i10) {
            return;
        }
        y0(o());
        int i11 = this.f10536m;
        this.f10536m = i10;
        l(i11);
        f0(i10 != 0);
        s sVarO = o();
        W(v(sVarO));
        U(sVarO.c());
        T(sVarO.l());
        if (!sVarO.i(this.f10528a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f10528a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        x0(sVarO);
        a0(sVarO.f());
        EditText editText = this.f10546w;
        if (editText != null) {
            sVarO.n(editText);
            m0(sVarO);
        }
        t.a(this.f10528a, this.f10534k, this.f10538o, this.f10539p);
        P(true);
    }

    void a0(View.OnClickListener onClickListener) {
        t.h(this.f10534k, onClickListener, this.f10542s);
    }

    void b0(View.OnLongClickListener onLongClickListener) {
        this.f10542s = onLongClickListener;
        t.i(this.f10534k, onLongClickListener);
    }

    void c0(ImageView.ScaleType scaleType) {
        this.f10541r = scaleType;
        t.j(this.f10534k, scaleType);
        t.j(this.f10530e, scaleType);
    }

    void d0(ColorStateList colorStateList) {
        if (this.f10538o != colorStateList) {
            this.f10538o = colorStateList;
            t.a(this.f10528a, this.f10534k, colorStateList, this.f10539p);
        }
    }

    void e0(PorterDuff.Mode mode) {
        if (this.f10539p != mode) {
            this.f10539p = mode;
            t.a(this.f10528a, this.f10534k, this.f10538o, mode);
        }
    }

    void f0(boolean z10) {
        if (I() != z10) {
            this.f10534k.setVisibility(z10 ? 0 : 8);
            B0();
            D0();
            this.f10528a.updateDummyDrawables();
        }
    }

    void g(TextInputLayout.h hVar) {
        this.f10537n.add(hVar);
    }

    void g0(int i10) {
        h0(i10 != 0 ? k.a.b(getContext(), i10) : null);
        O();
    }

    void h0(Drawable drawable) {
        this.f10530e.setImageDrawable(drawable);
        C0();
        t.a(this.f10528a, this.f10530e, this.f10531h, this.f10532i);
    }

    void i() {
        this.f10534k.performClick();
        this.f10534k.jumpDrawablesToCurrentState();
    }

    void i0(View.OnClickListener onClickListener) {
        t.h(this.f10530e, onClickListener, this.f10533j);
    }

    void j() {
        this.f10537n.clear();
    }

    void j0(View.OnLongClickListener onLongClickListener) {
        this.f10533j = onLongClickListener;
        t.i(this.f10530e, onLongClickListener);
    }

    void k0(ColorStateList colorStateList) {
        if (this.f10531h != colorStateList) {
            this.f10531h = colorStateList;
            t.a(this.f10528a, this.f10530e, colorStateList, this.f10532i);
        }
    }

    void l0(PorterDuff.Mode mode) {
        if (this.f10532i != mode) {
            this.f10532i = mode;
            t.a(this.f10528a, this.f10530e, this.f10531h, mode);
        }
    }

    CheckableImageButton m() {
        if (J()) {
            return this.f10530e;
        }
        if (C() && I()) {
            return this.f10534k;
        }
        return null;
    }

    CharSequence n() {
        return this.f10534k.getContentDescription();
    }

    void n0(int i10) {
        o0(i10 != 0 ? getResources().getText(i10) : null);
    }

    s o() {
        return this.f10535l.c(this.f10536m);
    }

    void o0(CharSequence charSequence) {
        this.f10534k.setContentDescription(charSequence);
    }

    Drawable p() {
        return this.f10534k.getDrawable();
    }

    void p0(int i10) {
        q0(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    int q() {
        return this.f10540q;
    }

    void q0(Drawable drawable) {
        this.f10534k.setImageDrawable(drawable);
    }

    int r() {
        return this.f10536m;
    }

    void r0(boolean z10) {
        if (z10 && this.f10536m != 1) {
            Z(1);
        } else {
            if (z10) {
                return;
            }
            Z(0);
        }
    }

    ImageView.ScaleType s() {
        return this.f10541r;
    }

    void s0(ColorStateList colorStateList) {
        this.f10538o = colorStateList;
        t.a(this.f10528a, this.f10534k, colorStateList, this.f10539p);
    }

    CheckableImageButton t() {
        return this.f10534k;
    }

    void t0(PorterDuff.Mode mode) {
        this.f10539p = mode;
        t.a(this.f10528a, this.f10534k, this.f10538o, mode);
    }

    Drawable u() {
        return this.f10530e.getDrawable();
    }

    void u0(CharSequence charSequence) {
        this.f10543t = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f10544u.setText(charSequence);
        E0();
    }

    void v0(int i10) {
        androidx.core.widget.m.m(this.f10544u, i10);
    }

    CharSequence w() {
        return this.f10534k.getContentDescription();
    }

    void w0(ColorStateList colorStateList) {
        this.f10544u.setTextColor(colorStateList);
    }

    Drawable x() {
        return this.f10534k.getDrawable();
    }

    CharSequence y() {
        return this.f10543t;
    }

    ColorStateList z() {
        return this.f10544u.getTextColors();
    }
}
