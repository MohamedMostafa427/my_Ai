package com.google.android.material.navigation;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.view.menu.e f10065a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10067c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10068d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10069e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f10066b = new ArrayList();

    f(androidx.appcompat.view.menu.e eVar) {
        this.f10065a = eVar;
        f();
    }

    public int a() {
        return this.f10067c;
    }

    public MenuItem b(int i10) {
        return (MenuItem) this.f10066b.get(i10);
    }

    public int c() {
        return this.f10068d;
    }

    public int d() {
        return this.f10069e;
    }

    public boolean e(MenuItem menuItem, k kVar, int i10) {
        return this.f10065a.P(menuItem, kVar, i10);
    }

    public void f() {
        this.f10066b.clear();
        this.f10067c = 0;
        this.f10068d = 0;
        this.f10069e = 0;
        for (int i10 = 0; i10 < this.f10065a.size(); i10++) {
            MenuItem item = this.f10065a.getItem(i10);
            if (item.hasSubMenu()) {
                if (!this.f10066b.isEmpty()) {
                    List list = this.f10066b;
                    if (!(list.get(list.size() - 1) instanceof a) && item.isVisible()) {
                        this.f10066b.add(new a());
                    }
                }
                this.f10066b.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i11 = 0; i11 < subMenu.size(); i11++) {
                    MenuItem item2 = subMenu.getItem(i11);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    this.f10066b.add(item2);
                    this.f10067c++;
                    if (item2.isVisible()) {
                        this.f10068d++;
                    }
                }
                this.f10066b.add(new a());
            } else {
                this.f10066b.add(item);
                this.f10067c++;
                if (item.isVisible()) {
                    this.f10068d++;
                    this.f10069e++;
                }
            }
        }
        if (this.f10066b.isEmpty()) {
            return;
        }
        List list2 = this.f10066b;
        if (list2.get(list2.size() - 1) instanceof a) {
            List list3 = this.f10066b;
            list3.remove(list3.size() - 1);
        }
    }

    public int g() {
        return this.f10066b.size();
    }
}
