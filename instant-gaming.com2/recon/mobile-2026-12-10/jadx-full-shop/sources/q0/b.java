package q0;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f16688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0226b f16689c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: renamed from: q0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface InterfaceC0226b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(Context context) {
        this.f16687a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f16689c = null;
        this.f16688b = null;
    }

    public void h(a aVar) {
        this.f16688b = aVar;
    }

    public abstract void i(InterfaceC0226b interfaceC0226b);

    public void j(boolean z10) {
        a aVar = this.f16688b;
        if (aVar != null) {
            aVar.a(z10);
        }
    }
}
