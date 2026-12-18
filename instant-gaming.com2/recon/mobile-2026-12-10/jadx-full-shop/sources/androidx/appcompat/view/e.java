package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class e extends b implements androidx.appcompat.view.menu.e.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f769e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ActionBarContextView f770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b.a f771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private WeakReference f772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f774l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f775m;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f769e = context;
        this.f770h = actionBarContextView;
        this.f771i = aVar;
        androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).X(1);
        this.f775m = eVarX;
        eVarX.W(this);
        this.f774l = z10;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f771i.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f770h.showOverflowMenu();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f773k) {
            return;
        }
        this.f773k = true;
        this.f771i.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f772j;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f775m;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f770h.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f770h.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f770h.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f771i.c(this, this.f775m);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f770h.isTitleOptional();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f770h.setCustomView(view);
        this.f772j = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f769e.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f770h.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f769e.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f770h.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f770h.setTitleOptional(z10);
    }
}
