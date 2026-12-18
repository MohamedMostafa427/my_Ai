package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class u {
    private ColorStateList A;
    private Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f10564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f10565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f10566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f10567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout f10568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f10569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f10571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f10572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f10573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f10576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f10578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f10579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f10581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f10582v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f10583w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f10584x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f10585y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f10586z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f10588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f10590d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f10587a = i10;
            this.f10588b = textView;
            this.f10589c = i11;
            this.f10590d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.f10574n = this.f10587a;
            u.this.f10572l = null;
            TextView textView = this.f10588b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f10589c == 1 && u.this.f10578r != null) {
                    u.this.f10578r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f10590d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f10590d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f10590d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f10590d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = u.this.f10568h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f10567g = context;
        this.f10568h = textInputLayout;
        this.f10573m = context.getResources().getDimensionPixelSize(k5.e.f14473r);
        int i10 = k5.c.f14364a0;
        this.f10561a = t5.k.f(context, i10, 217);
        this.f10562b = t5.k.f(context, k5.c.W, 167);
        this.f10563c = t5.k.f(context, i10, 167);
        int i11 = k5.c.f14368c0;
        this.f10564d = t5.k.g(context, i11, l5.a.f15493d);
        TimeInterpolator timeInterpolator = l5.a.f15490a;
        this.f10565e = t5.k.g(context, i11, timeInterpolator);
        this.f10566f = t5.k.g(context, k5.c.f14372e0, timeInterpolator);
    }

    private boolean A(int i10) {
        return (i10 != 2 || this.f10585y == null || TextUtils.isEmpty(this.f10583w)) ? false : true;
    }

    private void F(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f10574n = i11;
    }

    private void O(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void Q(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean R(TextView textView, CharSequence charSequence) {
        if (this.f10568h.isLaidOut() && this.f10568h.isEnabled()) {
            return (this.f10575o == this.f10574n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void U(int i10, int i11, boolean z10) {
        u uVar;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f10572l = animatorSet;
            ArrayList arrayList = new ArrayList();
            uVar = this;
            uVar.i(arrayList, this.f10584x, this.f10585y, 2, i10, i11);
            uVar.i(arrayList, uVar.f10577q, uVar.f10578r, 1, i10, i11);
            l5.b.a(animatorSet, arrayList);
            animatorSet.addListener(uVar.new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            uVar = this;
            F(i10, i11);
        }
        uVar.f10568h.updateEditTextBackground();
        uVar.f10568h.updateLabelState(z10);
        uVar.f10568h.updateTextInputBoxState();
    }

    private boolean g() {
        return (this.f10569i == null || this.f10568h.getEditText() == null) ? false : true;
    }

    private void i(List list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorJ = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorJ.setStartDelay(this.f10563c);
            }
            list.add(objectAnimatorJ);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f10563c);
            list.add(objectAnimatorK);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f10562b : this.f10563c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f10565e : this.f10566f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f10573m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f10561a);
        objectAnimatorOfFloat.setInterpolator(this.f10564d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f10578r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f10585y;
    }

    private int v(boolean z10, int i10, int i11) {
        return z10 ? this.f10567g.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean z(int i10) {
        return (i10 != 1 || this.f10578r == null || TextUtils.isEmpty(this.f10576p)) ? false : true;
    }

    boolean B(int i10) {
        return i10 == 0 || i10 == 1;
    }

    boolean C() {
        return this.f10577q;
    }

    boolean D() {
        return this.f10584x;
    }

    void E(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f10569i == null) {
            return;
        }
        if (!B(i10) || (frameLayout = this.f10571k) == null) {
            this.f10569i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f10570j - 1;
        this.f10570j = i11;
        Q(this.f10569i, i11);
    }

    void G(int i10) {
        this.f10580t = i10;
        TextView textView = this.f10578r;
        if (textView != null) {
            textView.setAccessibilityLiveRegion(i10);
        }
    }

    void H(CharSequence charSequence) {
        this.f10579s = charSequence;
        TextView textView = this.f10578r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void I(boolean z10) {
        if (this.f10577q == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f10567g);
            this.f10578r = appCompatTextView;
            appCompatTextView.setId(k5.g.f14539r0);
            this.f10578r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f10578r.setTypeface(typeface);
            }
            J(this.f10581u);
            K(this.f10582v);
            H(this.f10579s);
            G(this.f10580t);
            this.f10578r.setVisibility(4);
            e(this.f10578r, 0);
        } else {
            x();
            E(this.f10578r, 0);
            this.f10578r = null;
            this.f10568h.updateEditTextBackground();
            this.f10568h.updateTextInputBoxState();
        }
        this.f10577q = z10;
    }

    void J(int i10) {
        this.f10581u = i10;
        TextView textView = this.f10578r;
        if (textView != null) {
            this.f10568h.setTextAppearanceCompatWithErrorFallback(textView, i10);
        }
    }

    void K(ColorStateList colorStateList) {
        this.f10582v = colorStateList;
        TextView textView = this.f10578r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void L(int i10) {
        this.f10586z = i10;
        TextView textView = this.f10585y;
        if (textView != null) {
            androidx.core.widget.m.m(textView, i10);
        }
    }

    void M(boolean z10) {
        if (this.f10584x == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f10567g);
            this.f10585y = appCompatTextView;
            appCompatTextView.setId(k5.g.f14541s0);
            this.f10585y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f10585y.setTypeface(typeface);
            }
            this.f10585y.setVisibility(4);
            this.f10585y.setAccessibilityLiveRegion(1);
            L(this.f10586z);
            N(this.A);
            e(this.f10585y, 1);
            this.f10585y.setAccessibilityDelegate(new b());
        } else {
            y();
            E(this.f10585y, 1);
            this.f10585y = null;
            this.f10568h.updateEditTextBackground();
            this.f10568h.updateTextInputBoxState();
        }
        this.f10584x = z10;
    }

    void N(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f10585y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void P(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            O(this.f10578r, typeface);
            O(this.f10585y, typeface);
        }
    }

    void S(CharSequence charSequence) {
        h();
        this.f10576p = charSequence;
        this.f10578r.setText(charSequence);
        int i10 = this.f10574n;
        if (i10 != 1) {
            this.f10575o = 1;
        }
        U(i10, this.f10575o, R(this.f10578r, charSequence));
    }

    void T(CharSequence charSequence) {
        h();
        this.f10583w = charSequence;
        this.f10585y.setText(charSequence);
        int i10 = this.f10574n;
        if (i10 != 2) {
            this.f10575o = 2;
        }
        U(i10, this.f10575o, R(this.f10585y, charSequence));
    }

    void e(TextView textView, int i10) {
        if (this.f10569i == null && this.f10571k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f10567g);
            this.f10569i = linearLayout;
            linearLayout.setOrientation(0);
            this.f10568h.addView(this.f10569i, -1, -2);
            this.f10571k = new FrameLayout(this.f10567g);
            this.f10569i.addView(this.f10571k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f10568h.getEditText() != null) {
                f();
            }
        }
        if (B(i10)) {
            this.f10571k.setVisibility(0);
            this.f10571k.addView(textView);
        } else {
            this.f10569i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f10569i.setVisibility(0);
        this.f10570j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f10568h.getEditText();
            boolean zK = u5.c.k(this.f10567g);
            LinearLayout linearLayout = this.f10569i;
            int i10 = k5.e.f14458j0;
            linearLayout.setPaddingRelative(v(zK, i10, editText.getPaddingStart()), v(zK, k5.e.f14460k0, this.f10567g.getResources().getDimensionPixelSize(k5.e.f14455i0)), v(zK, i10, editText.getPaddingEnd()), 0);
        }
    }

    void h() {
        Animator animator = this.f10572l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return z(this.f10575o);
    }

    int n() {
        return this.f10580t;
    }

    CharSequence o() {
        return this.f10579s;
    }

    CharSequence p() {
        return this.f10576p;
    }

    int q() {
        TextView textView = this.f10578r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f10578r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f10583w;
    }

    View t() {
        return this.f10585y;
    }

    int u() {
        TextView textView = this.f10585y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    boolean w() {
        return A(this.f10574n);
    }

    void x() {
        this.f10576p = null;
        h();
        if (this.f10574n == 1) {
            if (!this.f10584x || TextUtils.isEmpty(this.f10583w)) {
                this.f10575o = 0;
            } else {
                this.f10575o = 2;
            }
        }
        U(this.f10574n, this.f10575o, R(this.f10578r, ""));
    }

    void y() {
        h();
        int i10 = this.f10574n;
        if (i10 == 2) {
            this.f10575o = 0;
        }
        U(i10, this.f10575o, R(this.f10585y, ""));
    }
}
