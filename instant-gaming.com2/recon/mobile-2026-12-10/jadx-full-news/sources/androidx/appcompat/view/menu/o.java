package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class o extends i implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, k, View.OnKeyListener {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f981z = j.g.f13927o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f982c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f983e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MenuAdapter f984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final MenuPopupWindow f989m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PopupWindow.OnDismissListener f992p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f993q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    View f994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private k.a f995s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ViewTreeObserver f996t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f997u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f998v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f999w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1001y;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f990n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f991o = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f1000x = 0;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!o.this.a() || o.this.f989m.B()) {
                return;
            }
            View view = o.this.f994r;
            if (view == null || !view.isShown()) {
                o.this.dismiss();
            } else {
                o.this.f989m.b();
            }
        }
    }

    public o(Context context, e eVar, View view, int i10, int i11, boolean z10) {
        this.f982c = context;
        this.f983e = eVar;
        this.f985i = z10;
        this.f984h = new MenuAdapter(eVar, LayoutInflater.from(context), z10, f981z);
        this.f987k = i10;
        this.f988l = i11;
        Resources resources = context.getResources();
        this.f986j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(j.d.f13853d));
        this.f993q = view;
        this.f989m = new MenuPopupWindow(context, null, i10, i11);
        eVar.c(this, context);
    }

    private boolean r() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f997u || (view = this.f993q) == null) {
            return false;
        }
        this.f994r = view;
        this.f989m.K(this);
        this.f989m.L(this);
        this.f989m.J(true);
        View view2 = this.f994r;
        boolean z10 = this.f996t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f996t = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f990n);
        }
        view2.addOnAttachStateChangeListener(this.f991o);
        this.f989m.D(view2);
        this.f989m.G(this.f1000x);
        if (!this.f998v) {
            this.f999w = i.f(this.f984h, null, this.f982c, this.f986j);
            this.f998v = true;
        }
        this.f989m.F(this.f999w);
        this.f989m.I(2);
        this.f989m.H(e());
        this.f989m.b();
        ListView listViewJ = this.f989m.j();
        listViewJ.setOnKeyListener(this);
        if (this.f1001y && this.f983e.z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f982c).inflate(j.g.f13926n, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f983e.z());
            }
            frameLayout.setEnabled(false);
            listViewJ.addHeaderView(frameLayout, null, false);
        }
        this.f989m.p(this.f984h);
        this.f989m.b();
        return true;
    }

    @Override // androidx.appcompat.view.menu.n
    public boolean a() {
        return !this.f997u && this.f989m.a();
    }

    @Override // androidx.appcompat.view.menu.n
    public void b() {
        if (!r()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.n
    public void dismiss() {
        if (a()) {
            this.f989m.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void g(View view) {
        this.f993q = view;
    }

    @Override // androidx.appcompat.view.menu.i
    public void i(boolean z10) {
        this.f984h.setForceShowIcon(z10);
    }

    @Override // androidx.appcompat.view.menu.n
    public ListView j() {
        return this.f989m.j();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(int i10) {
        this.f1000x = i10;
    }

    @Override // androidx.appcompat.view.menu.i
    public void l(int i10) {
        this.f989m.f(i10);
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(PopupWindow.OnDismissListener onDismissListener) {
        this.f992p = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void n(boolean z10) {
        this.f1001y = z10;
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(int i10) {
        this.f989m.l(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void onCloseMenu(e eVar, boolean z10) {
        if (eVar != this.f983e) {
            return;
        }
        dismiss();
        k.a aVar = this.f995s;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z10);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f997u = true;
        this.f983e.close();
        ViewTreeObserver viewTreeObserver = this.f996t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f996t = this.f994r.getViewTreeObserver();
            }
            this.f996t.removeGlobalOnLayoutListener(this.f990n);
            this.f996t = null;
        }
        this.f994r.removeOnAttachStateChangeListener(this.f991o);
        PopupWindow.OnDismissListener onDismissListener = this.f992p;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        if (pVar.hasVisibleItems()) {
            j jVar = new j(this.f982c, pVar, this.f994r, this.f985i, this.f987k, this.f988l);
            jVar.j(this.f995s);
            jVar.g(i.p(pVar));
            jVar.i(this.f992p);
            this.f992p = null;
            this.f983e.e(false);
            int iD = this.f989m.d();
            int iO = this.f989m.o();
            if ((Gravity.getAbsoluteGravity(this.f1000x, this.f993q.getLayoutDirection()) & 7) == 5) {
                iD += this.f993q.getWidth();
            }
            if (jVar.n(iD, iO)) {
                k.a aVar = this.f995s;
                if (aVar == null) {
                    return true;
                }
                aVar.a(pVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void setCallback(k.a aVar) {
        this.f995s = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        this.f998v = false;
        MenuAdapter menuAdapter = this.f984h;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = o.this.f996t;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    o.this.f996t = view.getViewTreeObserver();
                }
                o oVar = o.this;
                oVar.f996t.removeGlobalOnLayoutListener(oVar.f990n);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void c(e eVar) {
    }

    @Override // androidx.appcompat.view.menu.k
    public void onRestoreInstanceState(Parcelable parcelable) {
    }
}
