package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class p extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f10515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCompleteTextView f10516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f10517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f10518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AccessibilityManager.TouchExplorationStateChangeListener f10519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f10523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f10524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f10525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f10526r;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f10526r.start();
        }
    }

    p(r rVar) {
        super(rVar);
        this.f10517i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10509a.J();
            }
        };
        this.f10518j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                p.y(this.f10510a, view, z10);
            }
        };
        this.f10519k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.google.android.material.textfield.n
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                p.w(this.f10511a, z10);
            }
        };
        this.f10523o = Long.MAX_VALUE;
        Context context = rVar.getContext();
        int i10 = k5.c.Z;
        this.f10514f = t5.k.f(context, i10, 67);
        this.f10513e = t5.k.f(rVar.getContext(), i10, 50);
        this.f10515g = t5.k.g(rVar.getContext(), k5.c.f14372e0, l5.a.f15490a);
    }

    public static /* synthetic */ void A(p pVar) {
        pVar.K();
        pVar.H(false);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f10515g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p.x(this.f10506a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void F() {
        this.f10526r = E(this.f10514f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f10513e, 1.0f, 0.0f);
        this.f10525q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    private boolean G() {
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f10523o;
        return jUptimeMillis < 0 || jUptimeMillis > 300;
    }

    private void H(boolean z10) {
        if (this.f10522n != z10) {
            this.f10522n = z10;
            this.f10526r.cancel();
            this.f10525q.start();
        }
    }

    private void I() {
        this.f10516h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return p.z(this.f10507a, view, motionEvent);
            }
        });
        this.f10516h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                p.A(this.f10508a);
            }
        });
        this.f10516h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f10516h == null) {
            return;
        }
        if (G()) {
            this.f10521m = false;
        }
        if (this.f10521m) {
            this.f10521m = false;
            return;
        }
        H(!this.f10522n);
        if (!this.f10522n) {
            this.f10516h.dismissDropDown();
        } else {
            this.f10516h.requestFocus();
            this.f10516h.showDropDown();
        }
    }

    private void K() {
        this.f10521m = true;
        this.f10523o = SystemClock.uptimeMillis();
    }

    public static /* synthetic */ void v(p pVar) {
        boolean zIsPopupShowing = pVar.f10516h.isPopupShowing();
        pVar.H(zIsPopupShowing);
        pVar.f10521m = zIsPopupShowing;
    }

    public static /* synthetic */ void w(p pVar, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = pVar.f10516h;
        if (autoCompleteTextView == null || q.a(autoCompleteTextView)) {
            return;
        }
        pVar.f10560d.setImportantForAccessibility(z10 ? 2 : 1);
    }

    public static /* synthetic */ void x(p pVar, ValueAnimator valueAnimator) {
        pVar.getClass();
        pVar.f10560d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(p pVar, View view, boolean z10) {
        pVar.f10520l = z10;
        pVar.r();
        if (z10) {
            return;
        }
        pVar.H(false);
        pVar.f10521m = false;
    }

    public static /* synthetic */ boolean z(p pVar, View view, MotionEvent motionEvent) {
        pVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (pVar.G()) {
                pVar.f10521m = false;
            }
            pVar.J();
            pVar.K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.s
    public void a(Editable editable) {
        if (this.f10524p.isTouchExplorationEnabled() && q.a(this.f10516h) && !this.f10560d.hasFocus()) {
            this.f10516h.dismissDropDown();
        }
        this.f10516h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                p.v(this.f10512a);
            }
        });
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return k5.k.f14596i;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return k5.f.f14500j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnFocusChangeListener e() {
        return this.f10518j;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f10517i;
    }

    @Override // com.google.android.material.textfield.s
    public AccessibilityManager.TouchExplorationStateChangeListener h() {
        return this.f10519k;
    }

    @Override // com.google.android.material.textfield.s
    boolean i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.s
    boolean j() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean k() {
        return this.f10520l;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return this.f10522n;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f10516h = D(editText);
        I();
        this.f10557a.setErrorIconDrawable((Drawable) null);
        if (!q.a(editText) && this.f10524p.isTouchExplorationEnabled()) {
            this.f10560d.setImportantForAccessibility(2);
        }
        this.f10557a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.s
    public void o(View view, r0.s sVar) {
        if (!q.a(this.f10516h)) {
            sVar.i0(Spinner.class.getName());
        }
        if (sVar.S()) {
            sVar.t0(null);
        }
    }

    @Override // com.google.android.material.textfield.s
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f10524p.isEnabled() || q.a(this.f10516h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f10522n && !this.f10516h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            J();
            K();
        }
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        F();
        this.f10524p = (AccessibilityManager) this.f10559c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.s
    boolean t() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        AutoCompleteTextView autoCompleteTextView = this.f10516h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f10516h.setOnDismissListener(null);
        }
    }
}
