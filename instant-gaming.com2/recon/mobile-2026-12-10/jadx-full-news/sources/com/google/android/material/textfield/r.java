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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class r extends LinearLayout {
    private final TextInputLayout.g A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f10514a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FrameLayout f10515c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CheckableImageButton f10516e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f10517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f10518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View.OnLongClickListener f10519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CheckableImageButton f10520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f10521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f10522m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final LinkedHashSet f10523n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f10524o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PorterDuff.Mode f10525p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10526q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView.ScaleType f10527r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnLongClickListener f10528s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f10529t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TextView f10530u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f10531v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private EditText f10532w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AccessibilityManager f10533x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AccessibilityManager.TouchExplorationStateChangeListener f10534y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final TextWatcher f10535z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements TextInputLayout.g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout) {
            if (r.this.f10532w == textInputLayout.getEditText()) {
                return;
            }
            if (r.this.f10532w != null) {
                r.this.f10532w.removeTextChangedListener(r.this.f10535z);
                if (r.this.f10532w.getOnFocusChangeListener() == r.this.o().e()) {
                    r.this.f10532w.setOnFocusChangeListener(null);
                }
            }
            r.this.f10532w = textInputLayout.getEditText();
            if (r.this.f10532w != null) {
                r.this.f10532w.addTextChangedListener(r.this.f10535z);
            }
            r.this.o().n(r.this.f10532w);
            r rVar = r.this;
            rVar.m0(rVar.o());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f10539a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f10540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10542d;

        d(r rVar, o0 o0Var) {
            this.f10540b = rVar;
            this.f10541c = o0Var.n(k5.m.ec, 0);
            this.f10542d = o0Var.n(k5.m.Dc, 0);
        }

        private s b(int i10) {
            if (i10 == -1) {
                return new g(this.f10540b);
            }
            if (i10 == 0) {
                return new v(this.f10540b);
            }
            if (i10 == 1) {
                return new x(this.f10540b, this.f10542d);
            }
            if (i10 == 2) {
                return new f(this.f10540b);
            }
            if (i10 == 3) {
                return new p(this.f10540b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        s c(int i10) {
            s sVar = (s) this.f10539a.get(i10);
            if (sVar != null) {
                return sVar;
            }
            s sVarB = b(i10);
            this.f10539a.append(i10, sVarB);
            return sVarB;
        }
    }

    r(TextInputLayout textInputLayout, o0 o0Var) {
        super(textInputLayout.getContext());
        this.f10522m = 0;
        this.f10523n = new LinkedHashSet();
        this.f10535z = new a();
        b bVar = new b();
        this.A = bVar;
        this.f10533x = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f10514a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f10515c = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonK = k(this, layoutInflaterFrom, k5.g.f14518p0);
        this.f10516e = checkableImageButtonK;
        CheckableImageButton checkableImageButtonK2 = k(frameLayout, layoutInflaterFrom, k5.g.f14516o0);
        this.f10520k = checkableImageButtonK2;
        this.f10521l = new d(this, o0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f10530u = appCompatTextView;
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
        this.f10515c.setVisibility((this.f10520k.getVisibility() != 0 || J()) ? 8 : 0);
        setVisibility((I() || J() || ((this.f10529t == null || this.f10531v) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void C0() {
        this.f10516e.setVisibility(u() != null && this.f10514a.isErrorEnabled() && this.f10514a.shouldShowError() ? 0 : 8);
        B0();
        D0();
        if (C()) {
            return;
        }
        this.f10514a.updateDummyDrawables();
    }

    private void D(o0 o0Var) {
        int i10 = k5.m.Ec;
        if (!o0Var.s(i10)) {
            int i11 = k5.m.ic;
            if (o0Var.s(i11)) {
                this.f10524o = u5.c.b(getContext(), o0Var, i11);
            }
            int i12 = k5.m.jc;
            if (o0Var.s(i12)) {
                this.f10525p = com.google.android.material.internal.c0.o(o0Var.k(i12, -1), null);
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
                this.f10524o = u5.c.b(getContext(), o0Var, i15);
            }
            int i16 = k5.m.Gc;
            if (o0Var.s(i16)) {
                this.f10525p = com.google.android.material.internal.c0.o(o0Var.k(i16, -1), null);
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
            this.f10517h = u5.c.b(getContext(), o0Var, i10);
        }
        int i11 = k5.m.pc;
        if (o0Var.s(i11)) {
            this.f10518i = com.google.android.material.internal.c0.o(o0Var.k(i11, -1), null);
        }
        int i12 = k5.m.nc;
        if (o0Var.s(i12)) {
            h0(o0Var.g(i12));
        }
        this.f10516e.setContentDescription(getResources().getText(k5.k.f14578h));
        this.f10516e.setImportantForAccessibility(2);
        this.f10516e.setClickable(false);
        this.f10516e.setPressable(false);
        this.f10516e.setCheckable(false);
        this.f10516e.setFocusable(false);
    }

    private void E0() {
        int visibility = this.f10530u.getVisibility();
        int i10 = (this.f10529t == null || this.f10531v) ? 8 : 0;
        if (visibility != i10) {
            o().q(i10 == 0);
        }
        B0();
        this.f10530u.setVisibility(i10);
        this.f10514a.updateDummyDrawables();
    }

    private void F(o0 o0Var) {
        this.f10530u.setVisibility(8);
        this.f10530u.setId(k5.g.f14530v0);
        this.f10530u.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.f10530u.setAccessibilityLiveRegion(1);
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
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f10534y;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f10533x) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f10534y == null || this.f10533x == null || !isAttachedToWindow()) {
            return;
        }
        this.f10533x.addTouchExplorationStateChangeListener(this.f10534y);
    }

    private CheckableImageButton k(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(k5.i.f14551l, viewGroup, false);
        checkableImageButton.setId(i10);
        t.e(checkableImageButton);
        if (u5.c.k(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    private void l(int i10) {
        Iterator it = this.f10523n.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(s sVar) {
        if (this.f10532w == null) {
            return;
        }
        if (sVar.e() != null) {
            this.f10532w.setOnFocusChangeListener(sVar.e());
        }
        if (sVar.g() != null) {
            this.f10520k.setOnFocusChangeListener(sVar.g());
        }
    }

    private int v(s sVar) {
        int i10 = this.f10521l.f10541c;
        return i10 == 0 ? sVar.d() : i10;
    }

    private void x0(s sVar) {
        sVar.s();
        this.f10534y = sVar.h();
        h();
    }

    private void y0(s sVar) {
        R();
        this.f10534y = null;
        sVar.u();
    }

    private void z0(boolean z10) {
        if (!z10 || p() == null) {
            t.a(this.f10514a, this.f10520k, this.f10524o, this.f10525p);
            return;
        }
        Drawable drawableMutate = h0.a.r(p()).mutate();
        drawableMutate.setTint(this.f10514a.getErrorCurrentTextColors());
        this.f10520k.setImageDrawable(drawableMutate);
    }

    int A() {
        return getPaddingEnd() + this.f10530u.getPaddingEnd() + ((I() || J()) ? this.f10520k.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f10520k.getLayoutParams()).getMarginStart() : 0);
    }

    void A0(boolean z10) {
        if (this.f10522m == 1) {
            this.f10520k.performClick();
            if (z10) {
                this.f10520k.jumpDrawablesToCurrentState();
            }
        }
    }

    TextView B() {
        return this.f10530u;
    }

    boolean C() {
        return this.f10522m != 0;
    }

    void D0() {
        if (this.f10514a.editText == null) {
            return;
        }
        this.f10530u.setPaddingRelative(getContext().getResources().getDimensionPixelSize(k5.e.f14445l0), this.f10514a.editText.getPaddingTop(), (I() || J()) ? 0 : this.f10514a.editText.getPaddingEnd(), this.f10514a.editText.getPaddingBottom());
    }

    boolean G() {
        return this.f10520k.isCheckable();
    }

    boolean H() {
        return C() && this.f10520k.isChecked();
    }

    boolean I() {
        return this.f10515c.getVisibility() == 0 && this.f10520k.getVisibility() == 0;
    }

    boolean J() {
        return this.f10516e.getVisibility() == 0;
    }

    boolean K() {
        return this.f10522m == 1;
    }

    void L(boolean z10) {
        this.f10531v = z10;
        E0();
    }

    void M() {
        C0();
        O();
        N();
        if (o().t()) {
            z0(this.f10514a.shouldShowError());
        }
    }

    void N() {
        t.d(this.f10514a, this.f10520k, this.f10524o);
    }

    void O() {
        t.d(this.f10514a, this.f10516e, this.f10517h);
    }

    void P(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        s sVarO = o();
        boolean z12 = true;
        if (!sVarO.l() || (zIsChecked = this.f10520k.isChecked()) == sVarO.m()) {
            z11 = false;
        } else {
            this.f10520k.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!sVarO.j() || (zIsActivated = this.f10520k.isActivated()) == sVarO.k()) {
            z12 = z11;
        } else {
            S(!zIsActivated);
        }
        if (z10 || z12) {
            N();
        }
    }

    void Q(TextInputLayout.h hVar) {
        this.f10523n.remove(hVar);
    }

    void S(boolean z10) {
        this.f10520k.setActivated(z10);
    }

    void T(boolean z10) {
        this.f10520k.setCheckable(z10);
    }

    void U(int i10) {
        V(i10 != 0 ? getResources().getText(i10) : null);
    }

    void V(CharSequence charSequence) {
        if (n() != charSequence) {
            this.f10520k.setContentDescription(charSequence);
        }
    }

    void W(int i10) {
        X(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    void X(Drawable drawable) {
        this.f10520k.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f10514a, this.f10520k, this.f10524o, this.f10525p);
            N();
        }
    }

    void Y(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f10526q) {
            this.f10526q = i10;
            t.g(this.f10520k, i10);
            t.g(this.f10516e, i10);
        }
    }

    void Z(int i10) {
        if (this.f10522m == i10) {
            return;
        }
        y0(o());
        int i11 = this.f10522m;
        this.f10522m = i10;
        l(i11);
        f0(i10 != 0);
        s sVarO = o();
        W(v(sVarO));
        U(sVarO.c());
        T(sVarO.l());
        if (!sVarO.i(this.f10514a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f10514a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        x0(sVarO);
        a0(sVarO.f());
        EditText editText = this.f10532w;
        if (editText != null) {
            sVarO.n(editText);
            m0(sVarO);
        }
        t.a(this.f10514a, this.f10520k, this.f10524o, this.f10525p);
        P(true);
    }

    void a0(View.OnClickListener onClickListener) {
        t.h(this.f10520k, onClickListener, this.f10528s);
    }

    void b0(View.OnLongClickListener onLongClickListener) {
        this.f10528s = onLongClickListener;
        t.i(this.f10520k, onLongClickListener);
    }

    void c0(ImageView.ScaleType scaleType) {
        this.f10527r = scaleType;
        t.j(this.f10520k, scaleType);
        t.j(this.f10516e, scaleType);
    }

    void d0(ColorStateList colorStateList) {
        if (this.f10524o != colorStateList) {
            this.f10524o = colorStateList;
            t.a(this.f10514a, this.f10520k, colorStateList, this.f10525p);
        }
    }

    void e0(PorterDuff.Mode mode) {
        if (this.f10525p != mode) {
            this.f10525p = mode;
            t.a(this.f10514a, this.f10520k, this.f10524o, mode);
        }
    }

    void f0(boolean z10) {
        if (I() != z10) {
            this.f10520k.setVisibility(z10 ? 0 : 8);
            B0();
            D0();
            this.f10514a.updateDummyDrawables();
        }
    }

    void g(TextInputLayout.h hVar) {
        this.f10523n.add(hVar);
    }

    void g0(int i10) {
        h0(i10 != 0 ? k.a.b(getContext(), i10) : null);
        O();
    }

    void h0(Drawable drawable) {
        this.f10516e.setImageDrawable(drawable);
        C0();
        t.a(this.f10514a, this.f10516e, this.f10517h, this.f10518i);
    }

    void i() {
        this.f10520k.performClick();
        this.f10520k.jumpDrawablesToCurrentState();
    }

    void i0(View.OnClickListener onClickListener) {
        t.h(this.f10516e, onClickListener, this.f10519j);
    }

    void j() {
        this.f10523n.clear();
    }

    void j0(View.OnLongClickListener onLongClickListener) {
        this.f10519j = onLongClickListener;
        t.i(this.f10516e, onLongClickListener);
    }

    void k0(ColorStateList colorStateList) {
        if (this.f10517h != colorStateList) {
            this.f10517h = colorStateList;
            t.a(this.f10514a, this.f10516e, colorStateList, this.f10518i);
        }
    }

    void l0(PorterDuff.Mode mode) {
        if (this.f10518i != mode) {
            this.f10518i = mode;
            t.a(this.f10514a, this.f10516e, this.f10517h, mode);
        }
    }

    CheckableImageButton m() {
        if (J()) {
            return this.f10516e;
        }
        if (C() && I()) {
            return this.f10520k;
        }
        return null;
    }

    CharSequence n() {
        return this.f10520k.getContentDescription();
    }

    void n0(int i10) {
        o0(i10 != 0 ? getResources().getText(i10) : null);
    }

    s o() {
        return this.f10521l.c(this.f10522m);
    }

    void o0(CharSequence charSequence) {
        this.f10520k.setContentDescription(charSequence);
    }

    Drawable p() {
        return this.f10520k.getDrawable();
    }

    void p0(int i10) {
        q0(i10 != 0 ? k.a.b(getContext(), i10) : null);
    }

    int q() {
        return this.f10526q;
    }

    void q0(Drawable drawable) {
        this.f10520k.setImageDrawable(drawable);
    }

    int r() {
        return this.f10522m;
    }

    void r0(boolean z10) {
        if (z10 && this.f10522m != 1) {
            Z(1);
        } else {
            if (z10) {
                return;
            }
            Z(0);
        }
    }

    ImageView.ScaleType s() {
        return this.f10527r;
    }

    void s0(ColorStateList colorStateList) {
        this.f10524o = colorStateList;
        t.a(this.f10514a, this.f10520k, colorStateList, this.f10525p);
    }

    CheckableImageButton t() {
        return this.f10520k;
    }

    void t0(PorterDuff.Mode mode) {
        this.f10525p = mode;
        t.a(this.f10514a, this.f10520k, this.f10524o, mode);
    }

    Drawable u() {
        return this.f10516e.getDrawable();
    }

    void u0(CharSequence charSequence) {
        this.f10529t = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f10530u.setText(charSequence);
        E0();
    }

    void v0(int i10) {
        androidx.core.widget.m.m(this.f10530u, i10);
    }

    CharSequence w() {
        return this.f10520k.getContentDescription();
    }

    void w0(ColorStateList colorStateList) {
        this.f10530u.setTextColor(colorStateList);
    }

    Drawable x() {
        return this.f10520k.getDrawable();
    }

    CharSequence y() {
        return this.f10529t;
    }

    ColorStateList z() {
        return this.f10530u.getTextColors();
    }
}
