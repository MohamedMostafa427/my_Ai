package r5;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f17129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17130b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17131c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f17129a = (View) aVar;
    }

    private void a() {
        ViewParent parent = this.f17129a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).dispatchDependentViewsChanged(this.f17129a);
        }
    }

    public int b() {
        return this.f17131c;
    }

    public boolean c() {
        return this.f17130b;
    }

    public void d(Bundle bundle) {
        this.f17130b = bundle.getBoolean("expanded", false);
        this.f17131c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f17130b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f17130b);
        bundle.putInt("expandedComponentIdHint", this.f17131c);
        return bundle;
    }

    public boolean f(boolean z10) {
        if (this.f17130b == z10) {
            return false;
        }
        this.f17130b = z10;
        a();
        return true;
    }

    public void g(int i10) {
        this.f17131c = i10;
    }
}
