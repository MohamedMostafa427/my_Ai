package r5;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f17113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17114b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17115c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f17113a = (View) aVar;
    }

    private void a() {
        ViewParent parent = this.f17113a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).dispatchDependentViewsChanged(this.f17113a);
        }
    }

    public int b() {
        return this.f17115c;
    }

    public boolean c() {
        return this.f17114b;
    }

    public void d(Bundle bundle) {
        this.f17114b = bundle.getBoolean("expanded", false);
        this.f17115c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f17114b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f17114b);
        bundle.putInt("expandedComponentIdHint", this.f17115c);
        return bundle;
    }

    public boolean f(boolean z10) {
        if (this.f17114b == z10) {
            return false;
        }
        this.f17114b = z10;
        a();
        return true;
    }

    public void g(int i10) {
        this.f17115c = i10;
    }
}
