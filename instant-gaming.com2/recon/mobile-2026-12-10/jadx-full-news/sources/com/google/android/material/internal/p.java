package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class p implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View[] f9961b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface a {
        void a(ValueAnimator valueAnimator, View view);
    }

    public p(a aVar, View... viewArr) {
        this.f9960a = aVar;
        this.f9961b = viewArr;
    }

    public static p e(Collection collection) {
        return new p(new o(), collection);
    }

    public static p f(View... viewArr) {
        return new p(new o(), viewArr);
    }

    public static p g(View... viewArr) {
        return new p(new a() { // from class: com.google.android.material.internal.n
            @Override // com.google.android.material.internal.p.a
            public final void a(ValueAnimator valueAnimator, View view) {
                p.i(valueAnimator, view);
            }
        }, viewArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(ValueAnimator valueAnimator, View view) {
        Float f10 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f10.floatValue());
        view.setScaleY(f10.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static p l(Collection collection) {
        return new p(new l(), collection);
    }

    public static p m(View... viewArr) {
        return new p(new l(), viewArr);
    }

    public static p n(View... viewArr) {
        return new p(new a() { // from class: com.google.android.material.internal.m
            @Override // com.google.android.material.internal.p.a
            public final void a(ValueAnimator valueAnimator, View view) {
                p.k(valueAnimator, view);
            }
        }, viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f9961b) {
            this.f9960a.a(valueAnimator, view);
        }
    }

    public p(a aVar, Collection collection) {
        this.f9960a = aVar;
        this.f9961b = (View[]) collection.toArray(new View[0]);
    }
}
