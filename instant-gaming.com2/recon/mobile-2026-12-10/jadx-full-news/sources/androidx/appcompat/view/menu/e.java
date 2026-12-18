package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import q0.b1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class e implements i0.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f903e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Drawable f913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f914p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private g f922x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f924z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f910l = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f915q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f916r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f917s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f918t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f919u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList f920v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList f921w = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f923y = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f904f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f905g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f906h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f907i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f908j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f909k = true;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        boolean invokeItem(g gVar);
    }

    public e(Context context) {
        this.f899a = context;
        this.f900b = context.getResources();
        g0(true);
    }

    private static int D(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = A;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void Q(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f904f.size()) {
            return;
        }
        this.f904f.remove(i10);
        if (z10) {
            N(true);
        }
    }

    private void b0(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesE = E();
        if (view != null) {
            this.f914p = view;
            this.f912n = null;
            this.f913o = null;
        } else {
            if (i10 > 0) {
                this.f912n = resourcesE.getText(i10);
            } else if (charSequence != null) {
                this.f912n = charSequence;
            }
            if (i11 > 0) {
                this.f913o = d0.a.f(w(), i11);
            } else if (drawable != null) {
                this.f913o = drawable;
            }
            this.f914p = null;
        }
        N(false);
    }

    private g g(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new g(this, i10, i11, i12, i13, charSequence, i14);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    private void g0(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.f900b.getConfiguration().keyboard != 1 && b1.j(ViewConfiguration.get(this.f899a), this.f899a);
        }
        this.f902d = z11;
    }

    private void i(boolean z10) {
        if (this.f921w.isEmpty()) {
            return;
        }
        i0();
        for (WeakReference weakReference : this.f921w) {
            k kVar = (k) weakReference.get();
            if (kVar == null) {
                this.f921w.remove(weakReference);
            } else {
                kVar.updateMenuView(z10);
            }
        }
        h0();
    }

    private void j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.f921w.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : this.f921w) {
            k kVar = (k) weakReference.get();
            if (kVar == null) {
                this.f921w.remove(weakReference);
            } else {
                int id = kVar.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    kVar.onRestoreInstanceState(parcelable);
                }
            }
        }
    }

    private void k(Bundle bundle) {
        Parcelable parcelableOnSaveInstanceState;
        if (this.f921w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : this.f921w) {
            k kVar = (k) weakReference.get();
            if (kVar == null) {
                this.f921w.remove(weakReference);
            } else {
                int id = kVar.getId();
                if (id > 0 && (parcelableOnSaveInstanceState = kVar.onSaveInstanceState()) != null) {
                    sparseArray.put(id, parcelableOnSaveInstanceState);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    private boolean l(p pVar, k kVar) {
        if (this.f921w.isEmpty()) {
            return false;
        }
        boolean zOnSubMenuSelected = kVar != null ? kVar.onSubMenuSelected(pVar) : false;
        for (WeakReference weakReference : this.f921w) {
            k kVar2 = (k) weakReference.get();
            if (kVar2 == null) {
                this.f921w.remove(weakReference);
            } else if (!zOnSubMenuSelected) {
                zOnSubMenuSelected = kVar2.onSubMenuSelected(pVar);
            }
        }
        return zOnSubMenuSelected;
    }

    private static int p(ArrayList arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((g) arrayList.get(size)).f() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    public View A() {
        return this.f914p;
    }

    public ArrayList B() {
        t();
        return this.f908j;
    }

    boolean C() {
        return this.f918t;
    }

    Resources E() {
        return this.f900b;
    }

    public ArrayList G() {
        if (!this.f906h) {
            return this.f905g;
        }
        this.f905g.clear();
        int size = this.f904f.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = (g) this.f904f.get(i10);
            if (gVar.isVisible()) {
                this.f905g.add(gVar);
            }
        }
        this.f906h = false;
        this.f909k = true;
        return this.f905g;
    }

    public boolean H() {
        return !this.f915q;
    }

    public boolean I() {
        return this.f923y;
    }

    boolean J() {
        return this.f901c;
    }

    public boolean K() {
        return this.f902d;
    }

    void L(g gVar) {
        this.f909k = true;
        N(true);
    }

    void M(g gVar) {
        this.f906h = true;
        N(true);
    }

    public void N(boolean z10) {
        if (this.f915q) {
            this.f916r = true;
            if (z10) {
                this.f917s = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f906h = true;
            this.f909k = true;
        }
        i(z10);
    }

    public boolean O(MenuItem menuItem, int i10) {
        return P(menuItem, null, i10);
    }

    public boolean P(MenuItem menuItem, k kVar, int i10) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean zK = gVar.k();
        q0.b bVarA = gVar.a();
        boolean z10 = bVarA != null && bVarA.a();
        if (gVar.j()) {
            boolean zExpandActionView = gVar.expandActionView() | zK;
            if (zExpandActionView) {
                e(true);
            }
            return zExpandActionView;
        }
        if (!gVar.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                e(true);
            }
            return zK;
        }
        if ((i10 & 4) == 0) {
            e(false);
        }
        if (!gVar.hasSubMenu()) {
            gVar.x(new p(w(), this, gVar));
        }
        p pVar = (p) gVar.getSubMenu();
        if (z10) {
            bVarA.e(pVar);
        }
        boolean zL = l(pVar, kVar) | zK;
        if (!zL) {
            e(true);
        }
        return zL;
    }

    public void R(k kVar) {
        for (WeakReference weakReference : this.f921w) {
            k kVar2 = (k) weakReference.get();
            if (kVar2 == null || kVar2 == kVar) {
                this.f921w.remove(weakReference);
            }
        }
    }

    public void S(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(v());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((p) item.getSubMenu()).S(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void T(Bundle bundle) {
        j(bundle);
    }

    public void U(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((p) item.getSubMenu()).U(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(v(), sparseArray);
        }
    }

    public void V(Bundle bundle) {
        k(bundle);
    }

    public void W(a aVar) {
        this.f903e = aVar;
    }

    public e X(int i10) {
        this.f910l = i10;
        return this;
    }

    void Y(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f904f.size();
        i0();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = (g) this.f904f.get(i10);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        h0();
    }

    protected e Z(int i10) {
        b0(0, null, i10, null, null);
        return this;
    }

    protected MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int iD = D(i12);
        g gVarG = g(i10, i11, i12, iD, charSequence, this.f910l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f911m;
        if (contextMenuInfo != null) {
            gVarG.v(contextMenuInfo);
        }
        ArrayList arrayList = this.f904f;
        arrayList.add(p(arrayList, iD), gVarG);
        N(true);
        return gVarG;
    }

    protected e a0(Drawable drawable) {
        b0(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f899a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(k kVar) {
        c(kVar, this.f899a);
    }

    public void c(k kVar, Context context) {
        this.f921w.add(new WeakReference(kVar));
        kVar.initForMenu(context, this);
        this.f909k = true;
    }

    protected e c0(int i10) {
        b0(i10, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f922x;
        if (gVar != null) {
            f(gVar);
        }
        this.f904f.clear();
        N(true);
    }

    public void clearHeader() {
        this.f913o = null;
        this.f912n = null;
        this.f914p = null;
        N(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f903e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    protected e d0(CharSequence charSequence) {
        b0(0, charSequence, 0, null, null);
        return this;
    }

    public final void e(boolean z10) {
        if (this.f919u) {
            return;
        }
        this.f919u = true;
        for (WeakReference weakReference : this.f921w) {
            k kVar = (k) weakReference.get();
            if (kVar == null) {
                this.f921w.remove(weakReference);
            } else {
                kVar.onCloseMenu(this, z10);
            }
        }
        this.f919u = false;
    }

    protected e e0(View view) {
        b0(0, null, 0, null, view);
        return this;
    }

    public boolean f(g gVar) {
        boolean zCollapseItemActionView = false;
        if (!this.f921w.isEmpty() && this.f922x == gVar) {
            i0();
            for (WeakReference weakReference : this.f921w) {
                k kVar = (k) weakReference.get();
                if (kVar != null) {
                    zCollapseItemActionView = kVar.collapseItemActionView(this, gVar);
                    if (zCollapseItemActionView) {
                        break;
                    }
                } else {
                    this.f921w.remove(weakReference);
                }
            }
            h0();
            if (zCollapseItemActionView) {
                this.f922x = null;
            }
        }
        return zCollapseItemActionView;
    }

    public void f0(boolean z10) {
        this.f924z = z10;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = (g) this.f904f.get(i11);
            if (gVar.getItemId() == i10) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (menuItemFindItem = gVar.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return (MenuItem) this.f904f.get(i10);
    }

    boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.f903e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    public void h0() {
        this.f915q = false;
        if (this.f916r) {
            this.f916r = false;
            N(this.f917s);
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f924z) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((g) this.f904f.get(i10)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i0() {
        if (this.f915q) {
            return;
        }
        this.f915q = true;
        this.f916r = false;
        this.f917s = false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return r(i10, keyEvent) != null;
    }

    public boolean m(g gVar) {
        boolean zExpandItemActionView = false;
        if (this.f921w.isEmpty()) {
            return false;
        }
        i0();
        for (WeakReference weakReference : this.f921w) {
            k kVar = (k) weakReference.get();
            if (kVar != null) {
                zExpandItemActionView = kVar.expandItemActionView(this, gVar);
                if (zExpandItemActionView) {
                    break;
                }
            } else {
                this.f921w.remove(weakReference);
            }
        }
        h0();
        if (zExpandItemActionView) {
            this.f922x = gVar;
        }
        return zExpandItemActionView;
    }

    public int n(int i10) {
        return o(i10, 0);
    }

    public int o(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (((g) this.f904f.get(i11)).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return O(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        g gVarR = r(i10, keyEvent);
        boolean zO = gVarR != null ? O(gVarR, i11) : false;
        if ((i11 & 2) != 0) {
            e(true);
        }
        return zO;
    }

    public int q(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((g) this.f904f.get(i11)).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    g r(int i10, KeyEvent keyEvent) {
        ArrayList arrayList = this.f920v;
        arrayList.clear();
        s(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (g) arrayList.get(0);
        }
        boolean zJ = J();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = (g) arrayList.get(i11);
            char alphabeticShortcut = zJ ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zJ && alphabeticShortcut == '\b' && i10 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iN = n(i10);
        if (iN >= 0) {
            int size = this.f904f.size() - iN;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || ((g) this.f904f.get(iN)).getGroupId() != i10) {
                    break;
                }
                Q(iN, false);
                i11 = i12;
            }
            N(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        Q(q(i10), true);
    }

    void s(List list, int i10, KeyEvent keyEvent) {
        boolean zJ = J();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f904f.size();
            for (int i11 = 0; i11 < size; i11++) {
                g gVar = (g) this.f904f.get(i11);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).s(list, i10, keyEvent);
                }
                char alphabeticShortcut = zJ ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((zJ ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zJ && alphabeticShortcut == '\b' && i10 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f904f.size();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = (g) this.f904f.get(i11);
            if (gVar.getGroupId() == i10) {
                gVar.t(z11);
                gVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f923y = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f904f.size();
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = (g) this.f904f.get(i11);
            if (gVar.getGroupId() == i10) {
                gVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f904f.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            g gVar = (g) this.f904f.get(i11);
            if (gVar.getGroupId() == i10 && gVar.y(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            N(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f901c = z10;
        N(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f904f.size();
    }

    public void t() {
        ArrayList arrayListG = G();
        if (this.f909k) {
            boolean zFlagActionItems = false;
            for (WeakReference weakReference : this.f921w) {
                k kVar = (k) weakReference.get();
                if (kVar == null) {
                    this.f921w.remove(weakReference);
                } else {
                    zFlagActionItems |= kVar.flagActionItems();
                }
            }
            if (zFlagActionItems) {
                this.f907i.clear();
                this.f908j.clear();
                int size = arrayListG.size();
                for (int i10 = 0; i10 < size; i10++) {
                    g gVar = (g) arrayListG.get(i10);
                    if (gVar.l()) {
                        this.f907i.add(gVar);
                    } else {
                        this.f908j.add(gVar);
                    }
                }
            } else {
                this.f907i.clear();
                this.f908j.clear();
                this.f908j.addAll(G());
            }
            this.f909k = false;
        }
    }

    public ArrayList u() {
        t();
        return this.f907i;
    }

    protected String v() {
        return "android:menu:actionviewstates";
    }

    public Context w() {
        return this.f899a;
    }

    public g x() {
        return this.f922x;
    }

    public Drawable y() {
        return this.f913o;
    }

    public CharSequence z() {
        return this.f912n;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return a(0, 0, 0, this.f900b.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f900b.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        g gVar = (g) a(i10, i11, i12, charSequence);
        p pVar = new p(this.f899a, this, gVar);
        gVar.x(pVar);
        return pVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f900b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f900b.getString(i13));
    }

    public e F() {
        return this;
    }
}
