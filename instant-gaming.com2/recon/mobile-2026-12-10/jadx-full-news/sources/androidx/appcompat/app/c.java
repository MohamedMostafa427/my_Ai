package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.u0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends androidx.fragment.app.p implements d, androidx.core.app.w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f669a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f670c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements w1.f.b {
        a() {
        }

        @Override // w1.f.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            c.this.F().A(bundle);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements g.b {
        b() {
        }

        @Override // g.b
        public void a(Context context) {
            f fVarF = c.this.F();
            fVarF.s();
            fVarF.w(c.this.getSavedStateRegistry().a("androidx:appcompat"));
        }
    }

    public c() {
        H();
    }

    private void H() {
        getSavedStateRegistry().c("androidx:appcompat", new a());
        addOnContextAvailableListener(new b());
    }

    private boolean O(KeyEvent keyEvent) {
        return false;
    }

    public f F() {
        if (this.f669a == null) {
            this.f669a = f.h(this, this);
        }
        return this.f669a;
    }

    public androidx.appcompat.app.a G() {
        return F().r();
    }

    public void I(androidx.core.app.w wVar) {
        wVar.e(this);
    }

    public boolean N() {
        Intent intentE = e();
        if (intentE == null) {
            return false;
        }
        if (!R(intentE)) {
            Q(intentE);
            return true;
        }
        androidx.core.app.w wVarG = androidx.core.app.w.g(this);
        I(wVarG);
        L(wVarG);
        wVarG.h();
        try {
            androidx.core.app.b.s(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public void P(Toolbar toolbar) {
        F().K(toolbar);
    }

    public void Q(Intent intent) {
        androidx.core.app.k.e(this, intent);
    }

    public boolean R(Intent intent) {
        return androidx.core.app.k.f(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        F().e(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(F().g(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        androidx.appcompat.app.a aVarG = G();
        if (getWindow().hasFeature(0)) {
            if (aVarG == null || !aVarG.f()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.h, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        androidx.appcompat.app.a aVarG = G();
        if (keyCode == 82 && aVarG != null && aVarG.o(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.core.app.w.a
    public Intent e() {
        return androidx.core.app.k.a(this);
    }

    @Override // androidx.appcompat.app.d
    public androidx.appcompat.view.b f(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    @Override // android.app.Activity
    public View findViewById(int i10) {
        return F().j(i10);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return F().p();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f670c == null && u0.c()) {
            this.f670c = new u0(this, super.getResources());
        }
        Resources resources = this.f670c;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        F().t();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        F().v(configuration);
        if (this.f670c != null) {
            this.f670c.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        M();
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        F().x();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (O(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        androidx.appcompat.app.a aVarG = G();
        if (menuItem.getItemId() != 16908332 || aVarG == null || (aVarG.i() & 4) == 0) {
            return false;
        }
        return N();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i10, Menu menu) {
        return super.onMenuOpened(i10, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        F().y(bundle);
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        F().z();
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    protected void onStart() {
        super.onStart();
        F().B();
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    protected void onStop() {
        super.onStop();
        F().C();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        F().M(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        androidx.appcompat.app.a aVarG = G();
        if (getWindow().hasFeature(0)) {
            if (aVarG == null || !aVarG.p()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i10) {
        initializeViewTreeOwners();
        F().G(i10);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        super.setTheme(i10);
        F().L(i10);
    }

    @Override // androidx.fragment.app.p
    public void supportInvalidateOptionsMenu() {
        F().t();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        F().H(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        F().I(view, layoutParams);
    }

    public void M() {
    }

    protected void J(l0.i iVar) {
    }

    protected void K(int i10) {
    }

    public void L(androidx.core.app.w wVar) {
    }

    @Override // androidx.appcompat.app.d
    public void c(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.d
    public void d(androidx.appcompat.view.b bVar) {
    }
}
