package q0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f16711a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1 f16712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f16713b;

        a(g1 g1Var, View view) {
            this.f16712a = g1Var;
            this.f16713b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f16712a.a(this.f16713b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f16712a.b(this.f16713b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f16712a.c(this.f16713b);
        }
    }

    f1(View view) {
        this.f16711a = new WeakReference(view);
    }

    private void h(View view, g1 g1Var) {
        if (g1Var != null) {
            view.animate().setListener(new a(g1Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public f1 b(float f10) {
        View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f16711a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public f1 e(long j10) {
        View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public f1 f(Interpolator interpolator) {
        View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public f1 g(g1 g1Var) {
        View view = (View) this.f16711a.get();
        if (view != null) {
            h(view, g1Var);
        }
        return this;
    }

    public f1 i(long j10) {
        View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public f1 j(final i1 i1Var) {
        final View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().setUpdateListener(i1Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: q0.e1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    i1Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public f1 l(float f10) {
        View view = (View) this.f16711a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
