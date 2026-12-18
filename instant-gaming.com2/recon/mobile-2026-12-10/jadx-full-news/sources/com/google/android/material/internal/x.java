package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class x extends androidx.transition.k {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f10007a;

        a(TextView textView) {
            this.f10007a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f10007a.setScaleX(fFloatValue);
            this.f10007a.setScaleY(fFloatValue);
        }
    }

    private void l0(androidx.transition.v vVar) {
        View view = vVar.f5083b;
        if (view instanceof TextView) {
            vVar.f5082a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.k
    public void i(androidx.transition.v vVar) {
        l0(vVar);
    }

    @Override // androidx.transition.k
    public void l(androidx.transition.v vVar) {
        l0(vVar);
    }

    @Override // androidx.transition.k
    public Animator p(ViewGroup viewGroup, androidx.transition.v vVar, androidx.transition.v vVar2) {
        if (vVar == null || vVar2 == null || !(vVar.f5083b instanceof TextView)) {
            return null;
        }
        View view = vVar2.f5083b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map map = vVar.f5082a;
        Map map2 = vVar2.f5082a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(textView));
        return valueAnimatorOfFloat;
    }
}
