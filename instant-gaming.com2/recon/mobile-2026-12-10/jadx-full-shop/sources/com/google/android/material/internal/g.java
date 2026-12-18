package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f9957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f9958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9959c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f9960d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f9961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f9962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9964h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.f9958b.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.f9958b.setVisibility(8);
        }
    }

    public g(View view, View view2) {
        this.f9957a = view;
        this.f9958b = view2;
    }

    private void e(Animator animator, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            animator.addListener((AnimatorListenerAdapter) it.next());
        }
    }

    private AnimatorSet f(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(j(z10), k(z10), h(z10));
        return animatorSet;
    }

    private Animator h(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.f9958b.getLeft() - this.f9957a.getLeft()) + (this.f9957a.getRight() - this.f9958b.getRight()), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(p.l(this.f9960d));
        valueAnimatorOfFloat.setDuration(this.f9962f);
        valueAnimatorOfFloat.setInterpolator(u.a(z10, l5.a.f15491b));
        return valueAnimatorOfFloat;
    }

    private Animator j(boolean z10) {
        Rect rectD = c0.d(this.f9957a, this.f9963g);
        Rect rectD2 = c0.d(this.f9958b, this.f9964h);
        final Rect rect = new Rect(rectD);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new t(rect), rectD, rectD2);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c0.r(this.f9955a.f9958b, rect);
            }
        });
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f9961e;
        if (animatorUpdateListener != null) {
            valueAnimatorOfObject.addUpdateListener(animatorUpdateListener);
        }
        valueAnimatorOfObject.setDuration(this.f9962f);
        valueAnimatorOfObject.setInterpolator(u.a(z10, l5.a.f15491b));
        return valueAnimatorOfObject;
    }

    private Animator k(boolean z10) {
        List listI = c0.i(this.f9958b);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(p.e(listI));
        valueAnimatorOfFloat.setDuration(this.f9962f);
        valueAnimatorOfFloat.setInterpolator(u.a(z10, l5.a.f15490a));
        return valueAnimatorOfFloat;
    }

    public g c(Collection collection) {
        this.f9960d.addAll(collection);
        return this;
    }

    public g d(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f9959c.add(animatorListenerAdapter);
        return this;
    }

    public Animator g() {
        AnimatorSet animatorSetF = f(false);
        animatorSetF.addListener(new b());
        e(animatorSetF, this.f9959c);
        return animatorSetF;
    }

    public Animator i() {
        AnimatorSet animatorSetF = f(true);
        animatorSetF.addListener(new a());
        e(animatorSetF, this.f9959c);
        return animatorSetF;
    }

    public g l(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f9961e = animatorUpdateListener;
        return this;
    }

    public g m(int i10) {
        this.f9963g = i10;
        return this;
    }

    public g n(long j10) {
        this.f9962f = j10;
        return this;
    }
}
