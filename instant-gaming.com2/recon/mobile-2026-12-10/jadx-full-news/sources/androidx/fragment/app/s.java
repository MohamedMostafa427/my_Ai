package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f3835a;

    private s(u uVar) {
        this.f3835a = uVar;
    }

    public static s b(u uVar) {
        return new s((u) p0.g.h(uVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        u uVar = this.f3835a;
        uVar.f3857i.l(uVar, uVar, fragment);
    }

    public void c() {
        this.f3835a.f3857i.w();
    }

    public boolean d(MenuItem menuItem) {
        return this.f3835a.f3857i.z(menuItem);
    }

    public void e() {
        this.f3835a.f3857i.A();
    }

    public void f() {
        this.f3835a.f3857i.C();
    }

    public void g() {
        this.f3835a.f3857i.L();
    }

    public void h() {
        this.f3835a.f3857i.P();
    }

    public void i() {
        this.f3835a.f3857i.Q();
    }

    public void j() {
        this.f3835a.f3857i.S();
    }

    public boolean k() {
        return this.f3835a.f3857i.Z(true);
    }

    public FragmentManager l() {
        return this.f3835a.f3857i;
    }

    public void m() {
        this.f3835a.f3857i.T0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3835a.f3857i.v0().onCreateView(view, str, context, attributeSet);
    }
}
