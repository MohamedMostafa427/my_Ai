package q0;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f16717a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewTreeObserver f16718c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f16719e;

    private k0(View view, Runnable runnable) {
        this.f16717a = view;
        this.f16718c = view.getViewTreeObserver();
        this.f16719e = runnable;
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
        if (this.f16718c.isAlive()) {
            this.f16718c.removeOnPreDrawListener(this);
        } else {
            this.f16717a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f16717a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f16719e.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f16718c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
