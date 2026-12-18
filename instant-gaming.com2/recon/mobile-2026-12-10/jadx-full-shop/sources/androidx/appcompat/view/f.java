package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.m;
import androidx.collection.t;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f777b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f780c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final t f781d = new t();

        public a(Context context, ActionMode.Callback callback) {
            this.f779b = context;
            this.f778a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f781d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            m mVar = new m(this.f779b, (i0.a) menu);
            this.f781d.put(menu, mVar);
            return mVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f778a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f778a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f778a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, MenuItem menuItem) {
            return this.f778a.onActionItemClicked(e(bVar), new androidx.appcompat.view.menu.h(this.f779b, (i0.b) menuItem));
        }

        public ActionMode e(b bVar) {
            int size = this.f780c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = (f) this.f780c.get(i10);
                if (fVar != null && fVar.f777b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f779b, bVar);
            this.f780c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f776a = context;
        this.f777b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f777b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f777b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new m(this.f776a, (i0.a) this.f777b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f777b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f777b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f777b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f777b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f777b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f777b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f777b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f777b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f777b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f777b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f777b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f777b.s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f777b.n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f777b.q(i10);
    }
}
