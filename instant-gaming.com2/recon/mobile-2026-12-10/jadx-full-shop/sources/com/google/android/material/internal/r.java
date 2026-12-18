package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import q0.x1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class r implements androidx.appcompat.view.menu.k {
    int A;
    boolean B;
    private int D;
    private int E;
    int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NavigationMenuView f9976a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    LinearLayout f9977c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.appcompat.view.menu.k.a f9978e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.appcompat.view.menu.e f9979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    c f9981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    LayoutInflater f9982k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ColorStateList f9984m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ColorStateList f9987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ColorStateList f9988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Drawable f9989r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RippleDrawable f9990s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f9991t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f9992u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f9993v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f9994w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f9995x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f9996y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f9997z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f9983l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f9985n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f9986o = true;
    boolean C = true;
    private int G = -1;
    final View.OnClickListener H = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10 = true;
            r.this.Q(true);
            androidx.appcompat.view.menu.g itemData = ((NavigationMenuItemView) view).getItemData();
            r rVar = r.this;
            boolean zP = rVar.f9979h.P(itemData, rVar, 0);
            if (itemData != null && itemData.isCheckable() && zP) {
                r.this.f9981j.M(itemData);
            } else {
                z10 = false;
            }
            r.this.Q(false);
            if (z10) {
                r.this.updateMenuView(false);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class c extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ArrayList f9999d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.view.menu.g f10000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f10001f;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends q0.a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f10003d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f10004e;

            a(int i10, boolean z10) {
                this.f10003d = i10;
                this.f10004e = z10;
            }

            @Override // q0.a
            public void g(View view, r0.s sVar) {
                super.g(view, sVar);
                sVar.l0(r0.s.f.a(c.this.B(this.f10003d), 1, 1, 1, this.f10004e, view.isSelected()));
            }
        }

        c() {
            J();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int B(int i10) {
            int i11 = i10;
            for (int i12 = 0; i12 < i10; i12++) {
                if (r.this.f9981j.f(i12) == 2 || r.this.f9981j.f(i12) == 3) {
                    i11--;
                }
            }
            return i11;
        }

        private void C(int i10, int i11) {
            while (i10 < i11) {
                ((g) this.f9999d.get(i10)).f10009b = true;
                i10++;
            }
        }

        private void J() {
            if (this.f10001f) {
                return;
            }
            this.f10001f = true;
            this.f9999d.clear();
            this.f9999d.add(new d());
            int size = r.this.f9979h.G().size();
            int i10 = -1;
            boolean z10 = false;
            int size2 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) r.this.f9979h.G().get(i11);
                if (gVar.isChecked()) {
                    M(gVar);
                }
                if (gVar.isCheckable()) {
                    gVar.t(false);
                }
                if (gVar.hasSubMenu()) {
                    SubMenu subMenu = gVar.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i11 != 0) {
                            this.f9999d.add(new f(r.this.F, 0));
                        }
                        this.f9999d.add(new g(gVar));
                        int size3 = this.f9999d.size();
                        int size4 = subMenu.size();
                        boolean z11 = false;
                        for (int i12 = 0; i12 < size4; i12++) {
                            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) subMenu.getItem(i12);
                            if (gVar2.isVisible()) {
                                if (!z11 && gVar2.getIcon() != null) {
                                    z11 = true;
                                }
                                if (gVar2.isCheckable()) {
                                    gVar2.t(false);
                                }
                                if (gVar2.isChecked()) {
                                    M(gVar2);
                                }
                                this.f9999d.add(new g(gVar2));
                            }
                        }
                        if (z11) {
                            C(size3, this.f9999d.size());
                        }
                    }
                } else {
                    int groupId = gVar.getGroupId();
                    if (groupId != i10) {
                        size2 = this.f9999d.size();
                        z10 = gVar.getIcon() != null;
                        if (i11 != 0) {
                            size2++;
                            ArrayList arrayList = this.f9999d;
                            int i13 = r.this.F;
                            arrayList.add(new f(i13, i13));
                        }
                    } else if (!z10 && gVar.getIcon() != null) {
                        C(size2, this.f9999d.size());
                        z10 = true;
                    }
                    g gVar3 = new g(gVar);
                    gVar3.f10009b = z10;
                    this.f9999d.add(gVar3);
                    i10 = groupId;
                }
            }
            this.f10001f = false;
        }

        private void L(View view, int i10, boolean z10) {
            y0.j0(view, new a(i10, z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void P() {
            for (int i10 = 0; i10 < this.f9999d.size(); i10++) {
                if (this.f9999d.get(i10) instanceof f) {
                    j(i10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Q() {
            for (int i10 = 0; i10 < this.f9999d.size(); i10++) {
                if ((this.f9999d.get(i10) instanceof g) && f(i10) == 1) {
                    j(i10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void R() {
            for (int i10 = 0; i10 < this.f9999d.size(); i10++) {
                if ((this.f9999d.get(i10) instanceof g) && f(i10) == 0) {
                    j(i10);
                }
            }
        }

        public Bundle D() {
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.g gVar = this.f10000e;
            if (gVar != null) {
                bundle.putInt("android:menu:checked", gVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f9999d.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = (e) this.f9999d.get(i10);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.g gVarA = ((g) eVar).a();
                    View actionView = gVarA != null ? gVarA.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(gVarA.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        public androidx.appcompat.view.menu.g E() {
            return this.f10000e;
        }

        int F() {
            int i10 = 0;
            for (int i11 = 0; i11 < r.this.f9981j.d(); i11++) {
                int iF = r.this.f9981j.f(i11);
                if (iF == 0 || iF == 1) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void m(l lVar, int i10) {
            int iF = f(i10);
            if (iF != 0) {
                if (iF != 1) {
                    if (iF != 2) {
                        return;
                    }
                    f fVar = (f) this.f9999d.get(i10);
                    lVar.f4157a.setPaddingRelative(r.this.f9995x, fVar.b(), r.this.f9996y, fVar.a());
                    return;
                }
                TextView textView = (TextView) lVar.f4157a;
                textView.setText(((g) this.f9999d.get(i10)).a().getTitle());
                androidx.core.widget.m.m(textView, r.this.f9983l);
                textView.setPaddingRelative(r.this.f9997z, textView.getPaddingTop(), r.this.A, textView.getPaddingBottom());
                ColorStateList colorStateList = r.this.f9984m;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                L(textView, i10, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.f4157a;
            navigationMenuItemView.setIconTintList(r.this.f9988q);
            navigationMenuItemView.setTextAppearance(r.this.f9985n);
            ColorStateList colorStateList2 = r.this.f9987p;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = r.this.f9989r;
            navigationMenuItemView.setBackground(drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = r.this.f9990s;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) this.f9999d.get(i10);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f10009b);
            r rVar = r.this;
            int i11 = rVar.f9991t;
            int i12 = rVar.f9992u;
            navigationMenuItemView.setPadding(i11, i12, i11, i12);
            navigationMenuItemView.setIconPadding(r.this.f9993v);
            r rVar2 = r.this;
            if (rVar2.B) {
                navigationMenuItemView.setIconSize(rVar2.f9994w);
            }
            navigationMenuItemView.setMaxLines(r.this.D);
            navigationMenuItemView.initialize(gVar.a(), r.this.f9986o);
            L(navigationMenuItemView, i10, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public l o(ViewGroup viewGroup, int i10) {
            if (i10 == 0) {
                r rVar = r.this;
                return new i(rVar.f9982k, viewGroup, rVar.H);
            }
            if (i10 == 1) {
                return new k(r.this.f9982k, viewGroup);
            }
            if (i10 == 2) {
                return new j(r.this.f9982k, viewGroup);
            }
            if (i10 != 3) {
                return null;
            }
            return new b(r.this.f9977c);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public void t(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.f4157a).recycle();
            }
        }

        public void K(Bundle bundle) {
            androidx.appcompat.view.menu.g gVarA;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.g gVarA2;
            int i10 = bundle.getInt("android:menu:checked", 0);
            if (i10 != 0) {
                this.f10001f = true;
                int size = this.f9999d.size();
                for (int i11 = 0; i11 < size; i11++) {
                    e eVar = (e) this.f9999d.get(i11);
                    if ((eVar instanceof g) && (gVarA2 = ((g) eVar).a()) != null && gVarA2.getItemId() == i10) {
                        M(gVarA2);
                        break;
                    }
                }
                this.f10001f = false;
                J();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f9999d.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    e eVar2 = (e) this.f9999d.get(i12);
                    if ((eVar2 instanceof g) && (gVarA = ((g) eVar2).a()) != null && (actionView = gVarA.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(gVarA.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void M(androidx.appcompat.view.menu.g gVar) {
            if (this.f10000e == gVar || !gVar.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.g gVar2 = this.f10000e;
            if (gVar2 != null) {
                gVar2.setChecked(false);
            }
            this.f10000e = gVar;
            gVar.setChecked(true);
        }

        public void N(boolean z10) {
            this.f10001f = z10;
        }

        public void O() {
            int size = this.f9999d.size();
            J();
            i();
            if (size == this.f9999d.size()) {
                k(0, this.f9999d.size());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int d() {
            return this.f9999d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long e(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int f(int i10) {
            e eVar = (e) this.f9999d.get(i10);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class d implements e {
        d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private interface e {
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10007b;

        public f(int i10, int i11) {
            this.f10006a = i10;
            this.f10007b = i11;
        }

        public int a() {
            return this.f10007b;
        }

        public int b() {
            return this.f10006a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f10008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f10009b;

        g(androidx.appcompat.view.menu.g gVar) {
            this.f10008a = gVar;
        }

        public androidx.appcompat.view.menu.g a() {
            return this.f10008a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class h extends androidx.recyclerview.widget.k {
        h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.k, q0.a
        public void g(View view, r0.s sVar) {
            super.g(view, sVar);
            sVar.k0(r0.s.e.a(r.this.f9981j.F(), 1, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class i extends l {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(k5.i.f14562f, viewGroup, false));
            this.f4157a.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(k5.i.f14564h, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(k5.i.f14565i, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static abstract class l extends RecyclerView.c0 {
        public l(View view) {
            super(view);
        }
    }

    private void R() {
        c cVar = this.f9981j;
        if (cVar != null) {
            cVar.P();
        }
    }

    private void S() {
        c cVar = this.f9981j;
        if (cVar != null) {
            cVar.Q();
        }
    }

    private void T() {
        c cVar = this.f9981j;
        if (cVar != null) {
            cVar.R();
        }
    }

    private void U() {
        int i10 = (s() || !this.C) ? 0 : this.E;
        NavigationMenuView navigationMenuView = this.f9976a;
        navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
    }

    private boolean s() {
        return g() > 0;
    }

    public void A(Drawable drawable) {
        this.f9989r = drawable;
        T();
    }

    public void B(RippleDrawable rippleDrawable) {
        this.f9990s = rippleDrawable;
        T();
    }

    public void C(int i10) {
        this.f9991t = i10;
        T();
    }

    public void D(int i10) {
        this.f9993v = i10;
        T();
    }

    public void E(int i10) {
        if (this.f9994w != i10) {
            this.f9994w = i10;
            this.B = true;
            T();
        }
    }

    public void F(ColorStateList colorStateList) {
        this.f9988q = colorStateList;
        T();
    }

    public void G(int i10) {
        this.D = i10;
        T();
    }

    public void H(int i10) {
        this.f9985n = i10;
        T();
    }

    public void I(boolean z10) {
        this.f9986o = z10;
        T();
    }

    public void J(ColorStateList colorStateList) {
        this.f9987p = colorStateList;
        T();
    }

    public void K(int i10) {
        this.f9992u = i10;
        T();
    }

    public void L(int i10) {
        this.G = i10;
        NavigationMenuView navigationMenuView = this.f9976a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i10);
        }
    }

    public void M(ColorStateList colorStateList) {
        this.f9984m = colorStateList;
        S();
    }

    public void N(int i10) {
        this.A = i10;
        S();
    }

    public void O(int i10) {
        this.f9997z = i10;
        S();
    }

    public void P(int i10) {
        this.f9983l = i10;
        S();
    }

    public void Q(boolean z10) {
        c cVar = this.f9981j;
        if (cVar != null) {
            cVar.N(z10);
        }
    }

    public void b(View view) {
        this.f9977c.addView(view);
        NavigationMenuView navigationMenuView = this.f9976a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    public void c(x1 x1Var) {
        int iL = x1Var.l();
        if (this.E != iL) {
            this.E = iL;
            U();
        }
        NavigationMenuView navigationMenuView = this.f9976a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, x1Var.i());
        y0.g(this.f9977c, x1Var);
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean collapseItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    public androidx.appcompat.view.menu.g d() {
        return this.f9981j.E();
    }

    public int e() {
        return this.f9996y;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean expandItemActionView(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    public int f() {
        return this.f9995x;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean flagActionItems() {
        return false;
    }

    public int g() {
        return this.f9977c.getChildCount();
    }

    @Override // androidx.appcompat.view.menu.k
    public int getId() {
        return this.f9980i;
    }

    public View h(int i10) {
        return this.f9977c.getChildAt(i10);
    }

    public Drawable i() {
        return this.f9989r;
    }

    @Override // androidx.appcompat.view.menu.k
    public void initForMenu(Context context, androidx.appcompat.view.menu.e eVar) {
        this.f9982k = LayoutInflater.from(context);
        this.f9979h = eVar;
        this.F = context.getResources().getDimensionPixelOffset(k5.e.f14463m);
    }

    public int j() {
        return this.f9991t;
    }

    public int k() {
        return this.f9993v;
    }

    public int l() {
        return this.D;
    }

    public ColorStateList m() {
        return this.f9987p;
    }

    public ColorStateList n() {
        return this.f9988q;
    }

    public int o() {
        return this.f9992u;
    }

    @Override // androidx.appcompat.view.menu.k
    public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
        androidx.appcompat.view.menu.k.a aVar = this.f9978e;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(ListMenuPresenter.VIEWS_TAG);
            if (sparseParcelableArray != null) {
                this.f9976a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f9981j.K(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f9977c.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        if (this.f9976a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f9976a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray(ListMenuPresenter.VIEWS_TAG, sparseArray);
        }
        c cVar = this.f9981j;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.D());
        }
        if (this.f9977c != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f9977c.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean onSubMenuSelected(androidx.appcompat.view.menu.p pVar) {
        return false;
    }

    public androidx.appcompat.view.menu.l p(ViewGroup viewGroup) {
        if (this.f9976a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f9982k.inflate(k5.i.f14566j, viewGroup, false);
            this.f9976a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.f9976a));
            if (this.f9981j == null) {
                c cVar = new c();
                this.f9981j = cVar;
                cVar.v(true);
            }
            int i10 = this.G;
            if (i10 != -1) {
                this.f9976a.setOverScrollMode(i10);
            }
            LinearLayout linearLayout = (LinearLayout) this.f9982k.inflate(k5.i.f14563g, (ViewGroup) this.f9976a, false);
            this.f9977c = linearLayout;
            linearLayout.setImportantForAccessibility(2);
            this.f9976a.setAdapter(this.f9981j);
        }
        return this.f9976a;
    }

    public int q() {
        return this.A;
    }

    public int r() {
        return this.f9997z;
    }

    public View t(int i10) {
        View viewInflate = this.f9982k.inflate(i10, (ViewGroup) this.f9977c, false);
        b(viewInflate);
        return viewInflate;
    }

    public void u(View view) {
        this.f9977c.removeView(view);
        if (s()) {
            return;
        }
        NavigationMenuView navigationMenuView = this.f9976a;
        navigationMenuView.setPadding(0, this.E, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        c cVar = this.f9981j;
        if (cVar != null) {
            cVar.O();
        }
    }

    public void v(boolean z10) {
        if (this.C != z10) {
            this.C = z10;
            U();
        }
    }

    public void w(androidx.appcompat.view.menu.g gVar) {
        this.f9981j.M(gVar);
    }

    public void x(int i10) {
        this.f9996y = i10;
        R();
    }

    public void y(int i10) {
        this.f9995x = i10;
        R();
    }

    public void z(int i10) {
        this.f9980i = i10;
    }
}
