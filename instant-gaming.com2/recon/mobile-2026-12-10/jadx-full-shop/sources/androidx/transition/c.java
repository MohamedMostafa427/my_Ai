package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class c extends l0 {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a extends AnimatorListenerAdapter implements k.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f4983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4984b = false;

        a(View view) {
            this.f4983a = view;
        }

        @Override // androidx.transition.k.g
        public void b(k kVar) {
            this.f4983a.setTag(h.f5009d, Float.valueOf(this.f4983a.getVisibility() == 0 ? y.b(this.f4983a) : 0.0f));
        }

        @Override // androidx.transition.k.g
        public void g(k kVar) {
            this.f4983a.setTag(h.f5009d, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            y.e(this.f4983a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f4983a.hasOverlappingRendering() && this.f4983a.getLayerType() == 0) {
                this.f4984b = true;
                this.f4983a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f4984b) {
                this.f4983a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            y.e(this.f4983a, 1.0f);
            y.a(this.f4983a);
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
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) y.f5086b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        D().d(aVar);
        return objectAnimatorOfFloat;
    }

    private static float t0(v vVar, float f10) {
        Float f11;
        return (vVar == null || (f11 = (Float) vVar.f5077a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.l0, androidx.transition.k
    public void l(v vVar) {
        super.l(vVar);
        Float fValueOf = (Float) vVar.f5078b.getTag(h.f5009d);
        if (fValueOf == null) {
            fValueOf = vVar.f5078b.getVisibility() == 0 ? Float.valueOf(y.b(vVar.f5078b)) : Float.valueOf(0.0f);
        }
        vVar.f5077a.put("android:fade:transitionAlpha", fValueOf);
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
