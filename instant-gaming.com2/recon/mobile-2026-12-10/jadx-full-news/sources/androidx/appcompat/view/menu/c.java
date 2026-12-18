package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f867c;

    c(Context context) {
        this.f865a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof i0.b)) {
            return menuItem;
        }
        i0.b bVar = (i0.b) menuItem;
        if (this.f866b == null) {
            this.f866b = new t();
        }
        MenuItem menuItem2 = (MenuItem) this.f866b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        h hVar = new h(this.f865a, bVar);
        this.f866b.put(bVar, hVar);
        return hVar;
    }

    final void e() {
        t tVar = this.f866b;
        if (tVar != null) {
            tVar.clear();
        }
        t tVar2 = this.f867c;
        if (tVar2 != null) {
            tVar2.clear();
        }
    }

    final void f(int i10) {
        if (this.f866b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f866b.size()) {
            if (((i0.b) this.f866b.g(i11)).getGroupId() == i10) {
                this.f866b.i(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f866b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f866b.size(); i11++) {
            if (((i0.b) this.f866b.g(i11)).getItemId() == i10) {
                this.f866b.i(i11);
                return;
            }
        }
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}
