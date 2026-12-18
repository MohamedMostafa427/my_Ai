package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class c extends l0 {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f4988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4989b = false;

        a(View view) {
            this.f4988a = view;
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
            this.f4988a.setTag(h.f5014d, Float.valueOf(this.f4988a.getVisibility() == 0 ? y.b(this.f4988a) : 0.0f));
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
            this.f4988a.setTag(h.f5014d, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            y.e(this.f4988a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f4988a.hasOverlappingRendering() && this.f4988a.getLayerType() == 0) {
                this.f4989b = true;
                this.f4988a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f4989b) {
                this.f4988a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            y.e(this.f4988a, 1.0f);
            y.a(this.f4988a);
        }

        @Override // androidx.transition.k.g
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void d(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.g
        public void f(k kVar, boolean z10) {
        }
    }

    public c(int i10) {
        r0(i10);
    }

    private Animator s0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        y.e(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) y.f5091b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        D().d(aVar);
        return objectAnimatorOfFloat;
    }

    private static float t0(v vVar, float f10) {
        Float f11;
        return (vVar == null || (f11 = (Float) vVar.f5082a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.l0, androidx.transition.k
    public void l(v vVar) {
        super.l(vVar);
        Float fValueOf = (Float) vVar.f5083b.getTag(h.f5014d);
        if (fValueOf == null) {
            fValueOf = vVar.f5083b.getVisibility() == 0 ? Float.valueOf(y.b(vVar.f5083b)) : Float.valueOf(0.0f);
        }
        vVar.f5082a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.l0
    public Animator n0(ViewGroup viewGroup, View view, v vVar, v vVar2) {
        y.c(view);
        return s0(view, t0(vVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.l0
    public Animator p0(ViewGroup viewGroup, View view, v vVar, v vVar2) {
        y.c(view);
        Animator animatorS0 = s0(view, t0(vVar, 1.0f), 0.0f);
        if (animatorS0 == null) {
            y.e(view, t0(vVar2, 1.0f));
        }
        return animatorS0;
    }

    public c() {
    }
}
