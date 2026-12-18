package q0;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f16672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0225b f16673c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: renamed from: q0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface InterfaceC0225b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(Context context) {
        this.f16671a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f16673c = null;
        this.f16672b = null;
    }

    public void h(a aVar) {
        this.f16672b = aVar;
    }

    public abstract void i(InterfaceC0225b interfaceC0225b);

    public void j(boolean z10) {
        a aVar = this.f16672b;
        if (aVar != null) {
            aVar.a(z10);
        }
    }
}
