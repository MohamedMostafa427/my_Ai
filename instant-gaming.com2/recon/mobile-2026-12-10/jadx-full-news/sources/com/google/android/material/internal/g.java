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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f9943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f9944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9945c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f9946d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f9947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f9948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9950h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.f9944b.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            g.this.f9944b.setVisibility(8);
        }
    }

    public g(View view, View view2) {
        this.f9943a = view;
        this.f9944b = view2;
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
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.f9944b.getLeft() - this.f9943a.getLeft()) + (this.f9943a.getRight() - this.f9944b.getRight()), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(p.l(this.f9946d));
        valueAnimatorOfFloat.setDuration(this.f9948f);
        valueAnimatorOfFloat.setInterpolator(u.a(z10, l5.a.f15475b));
        return valueAnimatorOfFloat;
    }

    private Animator j(boolean z10) {
        Rect rectD = c0.d(this.f9943a, this.f9949g);
        Rect rectD2 = c0.d(this.f9944b, this.f9950h);
        final Rect rect = new Rect(rectD);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new t(rect), rectD, rectD2);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c0.r(this.f9941a.f9944b, rect);
            }
        });
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f9947e;
        if (animatorUpdateListener != null) {
            valueAnimatorOfObject.addUpdateListener(animatorUpdateListener);
        }
        valueAnimatorOfObject.setDuration(this.f9948f);
        valueAnimatorOfObject.setInterpolator(u.a(z10, l5.a.f15475b));
        return valueAnimatorOfObject;
    }

    private Animator k(boolean z10) {
        List listI = c0.i(this.f9944b);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(p.e(listI));
        valueAnimatorOfFloat.setDuration(this.f9948f);
        valueAnimatorOfFloat.setInterpolator(u.a(z10, l5.a.f15474a));
        return valueAnimatorOfFloat;
    }

    public g c(Collection collection) {
        this.f9946d.addAll(collection);
        return this;
    }

    public g d(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f9945c.add(animatorListenerAdapter);
        return this;
    }

    public Animator g() {
        AnimatorSet animatorSetF = f(false);
        animatorSetF.addListener(new b());
        e(animatorSetF, this.f9945c);
        return animatorSetF;
    }

    public Animator i() {
        AnimatorSet animatorSetF = f(true);
        animatorSetF.addListener(new a());
        e(animatorSetF, this.f9945c);
        return animatorSetF;
    }

    public g l(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f9947e = animatorUpdateListener;
        return this;
    }

    public g m(int i10) {
        this.f9949g = i10;
        return this;
    }

    public g n(long j10) {
        this.f9948f = j10;
        return this;
    }
}
