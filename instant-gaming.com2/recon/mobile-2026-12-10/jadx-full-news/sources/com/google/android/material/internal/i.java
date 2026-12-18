package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f9957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f9958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f9959c = new float[2];

    public i(View view, View view2) {
        this.f9957a = view;
        this.f9958b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        j.a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f9959c);
        View view = this.f9957a;
        if (view != null) {
            view.setAlpha(this.f9959c[0]);
        }
        View view2 = this.f9958b;
        if (view2 != null) {
            view2.setAlpha(this.f9959c[1]);
        }
    }
}
