package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.appcompat.widget.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q0.s;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d extends i implements k, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int F = j.g.f13919g;
    private boolean A;
    private k.a B;
    ViewTreeObserver C;
    private PopupWindow.OnDismissListener D;
    boolean E;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f868c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f869e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Handler f873k;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    View f882t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f884v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f885w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f886x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f887y;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f874l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final List f875m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f876n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f877o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f0 f878p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f879q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f880r = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f888z = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f883u = v();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.a() || d.this.f875m.size() <= 0 || ((C0023d) d.this.f875m.get(0)).f896a.B()) {
                return;
            }
            View view = d.this.f882t;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator it = d.this.f875m.iterator();
            while (it.hasNext()) {
                ((C0023d) it.next()).f896a.b();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements f0 {

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C0023d f892a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ MenuItem f893c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f894e;

            a(C0023d c0023d, MenuItem menuItem, e eVar) {
                this.f892a = c0023d;
                this.f893c = menuItem;
                this.f894e = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0023d c0023d = this.f892a;
                if (c0023d != null) {
                    d.this.E = true;
                    c0023d.f897b.e(false);
                    d.this.E = false;
                }
                if (this.f893c.isEnabled() && this.f893c.hasSubMenu()) {
                    this.f894e.O(this.f893c, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.f0
        public void e(e eVar, MenuItem menuItem) {
            d.this.f873k.removeCallbacksAndMessages(null);
            int size = d.this.f875m.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (eVar == ((C0023d) d.this.f875m.get(i10)).f897b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            d.this.f873k.postAtTime(new a(i11 < d.this.f875m.size() ? (C0023d) d.this.f875m.get(i11) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.f0
        public void h(e eVar, MenuItem menuItem) {
            d.this.f873k.removeCallbacksAndMessages(eVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0023d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MenuPopupWindow f896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f898c;

        public C0023d(MenuPopupWindow menuPopupWindow, e eVar, int i10) {
            this.f896a = menuPopupWindow;
            this.f897b = eVar;
            this.f898c = i10;
        }

        public ListView a() {
            return this.f896a.j();
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z10) {
        this.f868c = context;
        this.f881s = view;
        this.f870h = i10;
        this.f871i = i11;
        this.f872j = z10;
        Resources resources = context.getResources();
        this.f869e = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(j.d.f13853d));
        this.f873k = new Handler();
    }

    private MenuPopupWindow r() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f868c, null, this.f870h, this.f871i);
        menuPopupWindow.U(this.f878p);
        menuPopupWindow.L(this);
        menuPopupWindow.K(this);
        menuPopupWindow.D(this.f881s);
        menuPopupWindow.G(this.f880r);
        menuPopupWindow.J(true);
        menuPopupWindow.I(2);
        return menuPopupWindow;
    }

    private int s(e eVar) {
        int size = this.f875m.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (eVar == ((C0023d) this.f875m.get(i10)).f897b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem t(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = eVar.getItem(i10);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View u(C0023d c0023d, e eVar) {
        MenuAdapter menuAdapter;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemT = t(c0023d.f897b, eVar);
        if (menuItemT == null) {
            return null;
        }
        ListView listViewA = c0023d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
        } else {
            menuAdapter = (MenuAdapter) adapter;
            headersCount = 0;
        }
        int count = menuAdapter.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemT == menuAdapter.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int v() {
        return this.f881s.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int w(int i10) {
        List list = this.f875m;
        ListView listViewA = ((C0023d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f882t.getWindowVisibleDisplayFrame(rect);
        if (this.f883u == 1) {
            return (iArr[0] + listViewA.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void x(e eVar) {
        C0023d c0023d;
        View viewU;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f868c);
        MenuAdapter menuAdapter = new MenuAdapter(eVar, layoutInflaterFrom, this.f872j, F);
        if (!a() && this.f888z) {
            menuAdapter.setForceShowIcon(true);
        } else if (a()) {
            menuAdapter.setForceShowIcon(i.p(eVar));
        }
        int iF = i.f(menuAdapter, null, this.f868c, this.f869e);
        MenuPopupWindow menuPopupWindowR = r();
        menuPopupWindowR.p(menuAdapter);
        menuPopupWindowR.F(iF);
        menuPopupWindowR.G(this.f880r);
        if (this.f875m.size() > 0) {
            List list = this.f875m;
            c0023d = (C0023d) list.get(list.size() - 1);
            viewU = u(c0023d, eVar);
        } else {
            c0023d = null;
            viewU = null;
        }
        if (viewU != null) {
            menuPopupWindowR.V(false);
            menuPopupWindowR.S(null);
            int iW = w(iF);
            boolean z10 = iW == 1;
            this.f883u = iW;
            menuPopupWindowR.D(viewU);
            if ((this.f880r & 5) != 5) {
                iF = z10 ? viewU.getWidth() : 0 - iF;
            } else if (!z10) {
                iF = 0 - viewU.getWidth();
            }
            menuPopupWindowR.f(iF);
            menuPopupWindowR.N(true);
            menuPopupWindowR.l(0);
        } else {
            if (this.f884v) {
                menuPopupWindowR.f(this.f886x);
            }
            if (this.f885w) {
                menuPopupWindowR.l(this.f887y);
            }
            menuPopupWindowR.H(e());
        }
        this.f875m.add(new C0023d(menuPopupWindowR, eVar, this.f883u));
        menuPopupWindowR.b();
        ListView listViewJ = menuPopupWindowR.j();
        listViewJ.setOnKeyListener(this);
        if (c0023d == null && this.A && eVar.z() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(j.g.f13926n, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.z());
            listViewJ.addHeaderView(frameLayout, null, false);
            menuPopupWindowR.b();
        }
    }

    @Override // androidx.appcompat.view.menu.n
    public boolean a() {
        return this.f875m.size() > 0 && ((C0023d) this.f875m.get(0)).f896a.a();
    }

    @Override // androidx.appcompat.view.menu.n
    public void b() {
        if (a()) {
            return;
        }
        Iterator it = this.f874l.iterator();
        while (it.hasNext()) {
            x((e) it.next());
        }
        this.f874l.clear();
        View view = this.f881s;
        this.f882t = view;
        if (view != null) {
            boolean z10 = this.C == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.C = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f876n);
            }
            this.f882t.addOnAttachStateChangeListener(this.f877o);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void c(e eVar) {
        eVar.c(this, this.f868c);
        if (a()) {
            x(eVar);
        } else {
            this.f874l.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    protected boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n
    public void dismiss() {
        int size = this.f875m.size();
        if (size > 0) {
            C0023d[] c0023dArr = (C0023d[]) this.f875m.toArray(new C0023d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0023d c0023d = c0023dArr[i10];
                if (c0023d.f896a.a()) {
                    c0023d.f896a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void g(View view) {
        if (this.f881s != view) {
            this.f881s = view;
            this.f880r = s.b(this.f879q, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void i(boolean z10) {
        this.f888z = z10;
    }

    @Override // androidx.appcompat.view.menu.n
    public ListView j() {
        if (this.f875m.isEmpty()) {
            return null;
        }
        List list = this.f875m;
        return ((C0023d) list.get(list.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(int i10) {
        if (this.f879q != i10) {
            this.f879q = i10;
            this.f880r = s.b(i10, this.f881s.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void l(int i10) {
        this.f884v = true;
        this.f886x = i10;
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(PopupWindow.OnDismissListener onDismissListener) {
        this.D = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void n(boolean z10) {
        this.A = z10;
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(int i10) {
        this.f885w = true;
        this.f887y = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void onCloseMenu(e eVar, boolean z10) {
        int iS = s(eVar);
        if (iS < 0) {
            return;
        }
        int i10 = iS + 1;
        if (i10 < this.f875m.size()) {
            ((C0023d) this.f875m.get(i10)).f897b.e(false);
        }
        C0023d c0023d = (C0023d) this.f875m.remove(iS);
        c0023d.f897b.R(this);
        if (this.E) {
            c0023d.f896a.T(null);
            c0023d.f896a.E(0);
        }
        c0023d.f896a.dismiss();
        int size = this.f875m.size();
        if (size > 0) {
            this.f883u = ((C0023d) this.f875m.get(size - 1)).f898c;
        } else {
            this.f883u = v();
        }
        if (size != 0) {
            if (z10) {
                ((C0023d) this.f875m.get(0)).f897b.e(false);
                return;
            }
            return;
        }
        dismiss();
        k.a aVar = this.B;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.C;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.C.removeGlobalOnLayoutListener(this.f876n);
            }
            this.C = null;
        }
        this.f882t.removeOnAttachStateChangeListener(this.f877o);
        this.D.onDismiss();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0023d c0023d;
        int size = this.f875m.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0023d = null;
                break;
            }
            c0023d = (C0023d) this.f875m.get(i10);
            if (!c0023d.f896a.a()) {
                break;
            } else {
                i10++;
            }
        }
        if (c0023d != null) {
            c0023d.f897b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean onSubMenuSelected(p pVar) {
        for (C0023d c0023d : this.f875m) {
            if (pVar == c0023d.f897b) {
                c0023d.a().requestFocus();
                return true;
            }
        }
        if (!pVar.hasVisibleItems()) {
            return false;
        }
        c(pVar);
        k.a aVar = this.B;
        if (aVar != null) {
            aVar.a(pVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void setCallback(k.a aVar) {
        this.B = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        Iterator it = this.f875m.iterator();
        while (it.hasNext()) {
            i.q(((C0023d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.C;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.C = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.C.removeGlobalOnLayoutListener(dVar.f876n);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void onRestoreInstanceState(Parcelable parcelable) {
    }
}
