package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class f extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f10496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TimeInterpolator f10497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f10498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f10499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f10500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AnimatorSet f10501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f10502m;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            f.this.f10558b.f0(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f10558b.f0(false);
        }
    }

    f(r rVar) {
        super(rVar);
        this.f10499j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.v(this.f10487a, view);
            }
        };
        this.f10500k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                f fVar = this.f10489a;
                fVar.A(fVar.E());
            }
        };
        Context context = rVar.getContext();
        int i10 = k5.c.Z;
        this.f10494e = t5.k.f(context, i10, 100);
        this.f10495f = t5.k.f(rVar.getContext(), i10, 150);
        this.f10496g = t5.k.g(rVar.getContext(), k5.c.f14372e0, l5.a.f15490a);
        this.f10497h = t5.k.g(rVar.getContext(), k5.c.f14370d0, l5.a.f15493d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z10) {
        boolean z11 = this.f10558b.I() == z10;
        if (z10 && !this.f10501l.isRunning()) {
            this.f10502m.cancel();
            this.f10501l.start();
            if (z11) {
                this.f10501l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f10501l.cancel();
        this.f10502m.start();
        if (z11) {
            this.f10502m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f10496g);
        valueAnimatorOfFloat.setDuration(this.f10494e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.x(this.f10490a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f10497h);
        valueAnimatorOfFloat.setDuration(this.f10495f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.y(this.f10493a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f10501l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f10501l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f10502m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    private boolean E() {
        EditText editText = this.f10498i;
        if (editText != null) {
            return (editText.hasFocus() || this.f10560d.hasFocus()) && this.f10498i.getText().length() > 0;
        }
        return false;
    }

    public static /* synthetic */ void v(f fVar, View view) {
        EditText editText = fVar.f10498i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        fVar.r();
    }

    public static /* synthetic */ void x(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        fVar.f10560d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(f fVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        fVar.f10560d.setScaleX(fFloatValue);
        fVar.f10560d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.s
    void a(Editable editable) {
        if (this.f10558b.y() != null) {
            return;
        }
        A(E());
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return k5.k.f14594g;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return k5.f.f14501k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f10500k;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f10499j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener g() {
        return this.f10500k;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f10498i = editText;
        this.f10557a.setEndIconVisible(E());
    }

    @Override // com.google.android.material.textfield.s
    void q(boolean z10) {
        if (this.f10558b.y() == null) {
            return;
        }
        A(z10);
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f10498i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10492a.A(true);
                }
            });
        }
    }
}
