package q0;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f16701a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewTreeObserver f16702c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f16703e;

    private k0(View view, Runnable runnable) {
        this.f16701a = view;
        this.f16702c = view.getViewTreeObserver();
        this.f16703e = runnable;
    }

    public static k0 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        k0 k0Var = new k0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(k0Var);
        view.addOnAttachStateChangeListener(k0Var);
        return k0Var;
    }

    public void b() {
        if (this.f16702c.isAlive()) {
            this.f16702c.removeOnPreDrawListener(this);
        } else {
            this.f16701a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f16701a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f16703e.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f16702c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
