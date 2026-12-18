package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.s0;
import com.karumi.dexter.R;
import java.util.ArrayList;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class t extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.appcompat.widget.v f701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AppCompatDelegateImpl.f f703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f707g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f708h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f709i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t.this.z();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return t.this.f702b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class c implements androidx.appcompat.view.menu.k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f712a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean a(androidx.appcompat.view.menu.e eVar) {
            t.this.f702b.onMenuOpened(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
            if (this.f712a) {
                return;
            }
            this.f712a = true;
            t.this.f701a.a();
            t.this.f702b.onPanelClosed(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
            this.f712a = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class d implements androidx.appcompat.view.menu.e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (t.this.f701a.isOverflowMenuShowing()) {
                t.this.f702b.onPanelClosed(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
            } else if (t.this.f702b.onPreparePanel(0, null, eVar)) {
                t.this.f702b.onMenuOpened(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class e implements AppCompatDelegateImpl.f {
        e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.f
        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            t tVar = t.this;
            if (tVar.f704d) {
                return false;
            }
            tVar.f701a.setMenuPrepared();
            t.this.f704d = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.f
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(t.this.f701a.getContext());
            }
            return null;
        }
    }

    t(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f709i = bVar;
        p0.g.g(toolbar);
        s0 s0Var = new s0(toolbar, false);
        this.f701a = s0Var;
        this.f702b = (Window.Callback) p0.g.g(callback);
        s0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        s0Var.setWindowTitle(charSequence);
        this.f703c = new e();
    }

    private Menu y() {
        if (!this.f705e) {
            this.f701a.k(new c(), new d());
            this.f705e = true;
        }
        return this.f701a.f();
    }

    public void A(int i10, int i11) {
        this.f701a.d((i10 & i11) | ((~i11) & this.f701a.q()));
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        return this.f701a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        if (!this.f701a.c()) {
            return false;
        }
        this.f701a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z10) {
        if (z10 == this.f706f) {
            return;
        }
        this.f706f = z10;
        if (this.f707g.size() <= 0) {
            return;
        }
        android.support.v4.media.a.a(this.f707g.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f701a.q();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        return this.f701a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public boolean k() {
        this.f701a.m().removeCallbacks(this.f708h);
        y0.b0(this.f701a.m(), this.f708h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void l(Configuration configuration) {
        super.l(configuration);
    }

    @Override // androidx.appcompat.app.a
    void m() {
        this.f701a.m().removeCallbacks(this.f708h);
    }

    @Override // androidx.appcompat.app.a
    public boolean n(int i10, KeyEvent keyEvent) {
        Menu menuY = y();
        if (menuY == null) {
            return false;
        }
        menuY.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuY.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            p();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean p() {
        return this.f701a.showOverflowMenu();
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
        A(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        A(z10 ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z10) {
        A(z10 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z10) {
        A(z10 ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f701a.setWindowTitle(charSequence);
    }

    void z() {
        Menu menuY = y();
        androidx.appcompat.view.menu.e eVar = menuY instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menuY : null;
        if (eVar != null) {
            eVar.i0();
        }
        try {
            menuY.clear();
            if (!this.f702b.onCreatePanelMenu(0, menuY) || !this.f702b.onPreparePanel(0, null, menuY)) {
                menuY.clear();
            }
        } finally {
            if (eVar != null) {
                eVar.h0();
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public void q(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z10) {
    }
}
