package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f9971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f9972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f9973c = new float[2];

    public i(View view, View view2) {
        this.f9971a = view;
        this.f9972b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        j.a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f9973c);
        View view = this.f9971a;
        if (view != null) {
            view.setAlpha(this.f9973c[0]);
        }
        View view2 = this.f9972b;
        if (view2 != null) {
            view2.setAlpha(this.f9973c[1]);
        }
    }
}
