package com.google.android.material.navigation;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.view.menu.e f10079a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10081c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10082d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10083e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f10080b = new ArrayList();

    f(androidx.appcompat.view.menu.e eVar) {
        this.f10079a = eVar;
        f();
    }

    public int a() {
        return this.f10081c;
    }

    public MenuItem b(int i10) {
        return (MenuItem) this.f10080b.get(i10);
    }

    public int c() {
        return this.f10082d;
    }

    public int d() {
        return this.f10083e;
    }

    public boolean e(MenuItem menuItem, k kVar, int i10) {
        return this.f10079a.P(menuItem, kVar, i10);
    }

    public void f() {
        this.f10080b.clear();
        this.f10081c = 0;
        this.f10082d = 0;
        this.f10083e = 0;
        for (int i10 = 0; i10 < this.f10079a.size(); i10++) {
            MenuItem item = this.f10079a.getItem(i10);
            if (item.hasSubMenu()) {
                if (!this.f10080b.isEmpty()) {
                    List list = this.f10080b;
                    if (!(list.get(list.size() - 1) instanceof a) && item.isVisible()) {
                        this.f10080b.add(new a());
                    }
                }
                this.f10080b.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i11 = 0; i11 < subMenu.size(); i11++) {
                    MenuItem item2 = subMenu.getItem(i11);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    this.f10080b.add(item2);
                    this.f10081c++;
                    if (item2.isVisible()) {
                        this.f10082d++;
                    }
                }
                this.f10080b.add(new a());
            } else {
                this.f10080b.add(item);
                this.f10081c++;
                if (item.isVisible()) {
                    this.f10082d++;
                    this.f10083e++;
                }
            }
        }
        if (this.f10080b.isEmpty()) {
            return;
        }
        List list2 = this.f10080b;
        if (list2.get(list2.size() - 1) instanceof a) {
            List list3 = this.f10080b;
            list3.remove(list3.size() - 1);
        }
    }

    public int g() {
        return this.f10080b.size();
    }
}
