package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e extends b implements androidx.appcompat.view.menu.e.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f774e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ActionBarContextView f775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b.a f776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private WeakReference f777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f780m;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f774e = context;
        this.f775h = actionBarContextView;
        this.f776i = aVar;
        androidx.appcompat.view.menu.e eVarX = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).X(1);
        this.f780m = eVarX;
        eVarX.W(this);
        this.f779l = z10;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f776i.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f775h.showOverflowMenu();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f778k) {
            return;
        }
        this.f778k = true;
        this.f776i.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f777j;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f780m;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f775h.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f775h.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f775h.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f776i.c(this, this.f780m);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f775h.isTitleOptional();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f775h.setCustomView(view);
        this.f777j = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f774e.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f775h.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f774e.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f775h.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f775h.setTitleOptional(z10);
    }
}
