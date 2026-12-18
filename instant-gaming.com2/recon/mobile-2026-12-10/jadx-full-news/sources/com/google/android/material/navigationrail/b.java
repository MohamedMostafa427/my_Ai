package com.google.android.material.navigationrail;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.k;
import androidx.transition.v;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class b extends k {
    b() {
    }

    @Override // androidx.transition.k
    public void i(v vVar) {
        vVar.f5082a.put("NavigationRailLabelVisibility", Integer.valueOf(vVar.f5083b.getVisibility()));
    }

    @Override // androidx.transition.k
    public void l(v vVar) {
        vVar.f5082a.put("NavigationRailLabelVisibility", Integer.valueOf(vVar.f5083b.getVisibility()));
    }

    @Override // androidx.transition.k
    public Animator p(ViewGroup viewGroup, v vVar, v vVar2) {
        if (vVar == null || vVar2 == null || vVar.f5082a.get("NavigationRailLabelVisibility") == null || vVar2.f5082a.get("NavigationRailLabelVisibility") == null) {
            return super.p(viewGroup, vVar, vVar2);
        }
        if (((Integer) vVar.f5082a.get("NavigationRailLabelVisibility")).intValue() != 8 || ((Integer) vVar2.f5082a.get("NavigationRailLabelVisibility")).intValue() != 0) {
            return super.p(viewGroup, vVar, vVar2);
        }
        final View view = vVar2.f5083b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigationrail.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setTranslationX((1.0f - valueAnimator.getAnimatedFraction()) * (-30.0f));
            }
        });
        return valueAnimatorOfFloat;
    }
}
