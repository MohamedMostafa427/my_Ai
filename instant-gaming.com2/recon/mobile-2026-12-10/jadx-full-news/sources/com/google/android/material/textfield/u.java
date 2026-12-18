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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class u {
    private ColorStateList A;
    private Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f10550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f10551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f10552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f10553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout f10554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f10555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f10557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f10558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f10559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f10562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f10564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f10565s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f10567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f10568v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f10569w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f10570x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f10571y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f10572z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f10574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f10576d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f10573a = i10;
            this.f10574b = textView;
            this.f10575c = i11;
            this.f10576d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.this.f10560n = this.f10573a;
            u.this.f10558l = null;
            TextView textView = this.f10574b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f10575c == 1 && u.this.f10564r != null) {
                    u.this.f10564r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f10576d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f10576d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f10576d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f10576d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = u.this.f10554h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f10553g = context;
        this.f10554h = textInputLayout;
        this.f10559m = context.getResources().getDimensionPixelSize(k5.e.f14456r);
        int i10 = k5.c.f14347a0;
        this.f10547a = t5.k.f(context, i10, 217);
        this.f10548b = t5.k.f(context, k5.c.W, 167);
        this.f10549c = t5.k.f(context, i10, 167);
        int i11 = k5.c.f14351c0;
        this.f10550d = t5.k.g(context, i11, l5.a.f15477d);
        TimeInterpolator timeInterpolator = l5.a.f15474a;
        this.f10551e = t5.k.g(context, i11, timeInterpolator);
        this.f10552f = t5.k.g(context, k5.c.f14355e0, timeInterpolator);
    }

    private boolean A(int i10) {
        return (i10 != 2 || this.f10571y == null || TextUtils.isEmpty(this.f10569w)) ? false : true;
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
        this.f10560n = i11;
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
        if (this.f10554h.isLaidOut() && this.f10554h.isEnabled()) {
            return (this.f10561o == this.f10560n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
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
            this.f10558l = animatorSet;
            ArrayList arrayList = new ArrayList();
            uVar = this;
            uVar.i(arrayList, this.f10570x, this.f10571y, 2, i10, i11);
            uVar.i(arrayList, uVar.f10563q, uVar.f10564r, 1, i10, i11);
            l5.b.a(animatorSet, arrayList);
            animatorSet.addListener(uVar.new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            uVar = this;
            F(i10, i11);
        }
        uVar.f10554h.updateEditTextBackground();
        uVar.f10554h.updateLabelState(z10);
        uVar.f10554h.updateTextInputBoxState();
    }

    private boolean g() {
        return (this.f10555i == null || this.f10554h.getEditText() == null) ? false : true;
    }

    private void i(List list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorJ = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorJ.setStartDelay(this.f10549c);
            }
            list.add(objectAnimatorJ);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f10549c);
            list.add(objectAnimatorK);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f10548b : this.f10549c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f10551e : this.f10552f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f10559m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f10547a);
        objectAnimatorOfFloat.setInterpolator(this.f10550d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f10564r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f10571y;
    }

    private int v(boolean z10, int i10, int i11) {
        return z10 ? this.f10553g.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean z(int i10) {
        return (i10 != 1 || this.f10564r == null || TextUtils.isEmpty(this.f10562p)) ? false : true;
    }

    boolean B(int i10) {
        return i10 == 0 || i10 == 1;
    }

    boolean C() {
        return this.f10563q;
    }

    boolean D() {
        return this.f10570x;
    }

    void E(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f10555i == null) {
            return;
        }
        if (!B(i10) || (frameLayout = this.f10557k) == null) {
            this.f10555i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f10556j - 1;
        this.f10556j = i11;
        Q(this.f10555i, i11);
    }

    void G(int i10) {
        this.f10566t = i10;
        TextView textView = this.f10564r;
        if (textView != null) {
            textView.setAccessibilityLiveRegion(i10);
        }
    }

    void H(CharSequence charSequence) {
        this.f10565s = charSequence;
        TextView textView = this.f10564r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void I(boolean z10) {
        if (this.f10563q == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f10553g);
            this.f10564r = appCompatTextView;
            appCompatTextView.setId(k5.g.f14522r0);
            this.f10564r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f10564r.setTypeface(typeface);
            }
            J(this.f10567u);
            K(this.f10568v);
            H(this.f10565s);
            G(this.f10566t);
            this.f10564r.setVisibility(4);
            e(this.f10564r, 0);
        } else {
            x();
            E(this.f10564r, 0);
            this.f10564r = null;
            this.f10554h.updateEditTextBackground();
            this.f10554h.updateTextInputBoxState();
        }
        this.f10563q = z10;
    }

    void J(int i10) {
        this.f10567u = i10;
        TextView textView = this.f10564r;
        if (textView != null) {
            this.f10554h.setTextAppearanceCompatWithErrorFallback(textView, i10);
        }
    }

    void K(ColorStateList colorStateList) {
        this.f10568v = colorStateList;
        TextView textView = this.f10564r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void L(int i10) {
        this.f10572z = i10;
        TextView textView = this.f10571y;
        if (textView != null) {
            androidx.core.widget.m.m(textView, i10);
        }
    }

    void M(boolean z10) {
        if (this.f10570x == z10) {
            return;
        }
        h();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f10553g);
            this.f10571y = appCompatTextView;
            appCompatTextView.setId(k5.g.f14524s0);
            this.f10571y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.f10571y.setTypeface(typeface);
            }
            this.f10571y.setVisibility(4);
            this.f10571y.setAccessibilityLiveRegion(1);
            L(this.f10572z);
            N(this.A);
            e(this.f10571y, 1);
            this.f10571y.setAccessibilityDelegate(new b());
        } else {
            y();
            E(this.f10571y, 1);
            this.f10571y = null;
            this.f10554h.updateEditTextBackground();
            this.f10554h.updateTextInputBoxState();
        }
        this.f10570x = z10;
    }

    void N(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f10571y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void P(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            O(this.f10564r, typeface);
            O(this.f10571y, typeface);
        }
    }

    void S(CharSequence charSequence) {
        h();
        this.f10562p = charSequence;
        this.f10564r.setText(charSequence);
        int i10 = this.f10560n;
        if (i10 != 1) {
            this.f10561o = 1;
        }
        U(i10, this.f10561o, R(this.f10564r, charSequence));
    }

    void T(CharSequence charSequence) {
        h();
        this.f10569w = charSequence;
        this.f10571y.setText(charSequence);
        int i10 = this.f10560n;
        if (i10 != 2) {
            this.f10561o = 2;
        }
        U(i10, this.f10561o, R(this.f10571y, charSequence));
    }

    void e(TextView textView, int i10) {
        if (this.f10555i == null && this.f10557k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f10553g);
            this.f10555i = linearLayout;
            linearLayout.setOrientation(0);
            this.f10554h.addView(this.f10555i, -1, -2);
            this.f10557k = new FrameLayout(this.f10553g);
            this.f10555i.addView(this.f10557k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f10554h.getEditText() != null) {
                f();
            }
        }
        if (B(i10)) {
            this.f10557k.setVisibility(0);
            this.f10557k.addView(textView);
        } else {
            this.f10555i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f10555i.setVisibility(0);
        this.f10556j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f10554h.getEditText();
            boolean zK = u5.c.k(this.f10553g);
            LinearLayout linearLayout = this.f10555i;
            int i10 = k5.e.f14441j0;
            linearLayout.setPaddingRelative(v(zK, i10, editText.getPaddingStart()), v(zK, k5.e.f14443k0, this.f10553g.getResources().getDimensionPixelSize(k5.e.f14438i0)), v(zK, i10, editText.getPaddingEnd()), 0);
        }
    }

    void h() {
        Animator animator = this.f10558l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return z(this.f10561o);
    }

    int n() {
        return this.f10566t;
    }

    CharSequence o() {
        return this.f10565s;
    }

    CharSequence p() {
        return this.f10562p;
    }

    int q() {
        TextView textView = this.f10564r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f10564r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f10569w;
    }

    View t() {
        return this.f10571y;
    }

    int u() {
        TextView textView = this.f10571y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    boolean w() {
        return A(this.f10560n);
    }

    void x() {
        this.f10562p = null;
        h();
        if (this.f10560n == 1) {
            if (!this.f10570x || TextUtils.isEmpty(this.f10569w)) {
                this.f10561o = 0;
            } else {
                this.f10561o = 2;
            }
        }
        U(this.f10560n, this.f10561o, R(this.f10564r, ""));
    }

    void y() {
        h();
        int i10 = this.f10560n;
        if (i10 == 2) {
            this.f10561o = 0;
        }
        U(i10, this.f10561o, R(this.f10571y, ""));
    }
}
