package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f3830a;

    private s(u uVar) {
        this.f3830a = uVar;
    }

    public static s b(u uVar) {
        return new s((u) p0.g.h(uVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        u uVar = this.f3830a;
        uVar.f3852i.l(uVar, uVar, fragment);
    }

    public void c() {
        this.f3830a.f3852i.w();
    }

    public boolean d(MenuItem menuItem) {
        return this.f3830a.f3852i.z(menuItem);
    }

    public void e() {
        this.f3830a.f3852i.A();
    }

    public void f() {
        this.f3830a.f3852i.C();
    }

    public void g() {
        this.f3830a.f3852i.L();
    }

    public void h() {
        this.f3830a.f3852i.P();
    }

    public void i() {
        this.f3830a.f3852i.Q();
    }

    public void j() {
        this.f3830a.f3852i.S();
    }

    public boolean k() {
        return this.f3830a.f3852i.Z(true);
    }

    public FragmentManager l() {
        return this.f3830a.f3852i;
    }

    public void m() {
        this.f3830a.f3852i.T0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3830a.f3852i.v0().onCreateView(view, str, context, attributeSet);
    }
}
