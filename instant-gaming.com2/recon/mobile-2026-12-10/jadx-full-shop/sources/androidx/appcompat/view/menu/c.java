package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f862c;

    c(Context context) {
        this.f860a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof i0.b)) {
            return menuItem;
        }
        i0.b bVar = (i0.b) menuItem;
        if (this.f861b == null) {
            this.f861b = new t();
        }
        MenuItem menuItem2 = (MenuItem) this.f861b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        h hVar = new h(this.f860a, bVar);
        this.f861b.put(bVar, hVar);
        return hVar;
    }

    final void e() {
        t tVar = this.f861b;
        if (tVar != null) {
            tVar.clear();
        }
        t tVar2 = this.f862c;
        if (tVar2 != null) {
            tVar2.clear();
        }
    }

    final void f(int i10) {
        if (this.f861b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f861b.size()) {
            if (((i0.b) this.f861b.g(i11)).getGroupId() == i10) {
                this.f861b.i(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f861b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f861b.size(); i11++) {
            if (((i0.b) this.f861b.g(i11)).getItemId() == i10) {
                this.f861b.i(i11);
                return;
            }
        }
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
