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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class o extends i implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, k, View.OnKeyListener {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f976z = j.g.f13944o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f977c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f978e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MenuAdapter f979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final MenuPopupWindow f984m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PopupWindow.OnDismissListener f987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f988q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    View f989r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private k.a f990s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ViewTreeObserver f991t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f992u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f993v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f994w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f996y;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f985n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f986o = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f995x = 0;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!o.this.a() || o.this.f984m.B()) {
                return;
            }
            View view = o.this.f989r;
            if (view == null || !view.isShown()) {
                o.this.dismiss();
            } else {
                o.this.f984m.b();
            }
        }
    }

    public o(Context context, e eVar, View view, int i10, int i11, boolean z10) {
        this.f977c = context;
        this.f978e = eVar;
        this.f980i = z10;
        this.f979h = new MenuAdapter(eVar, LayoutInflater.from(context), z10, f976z);
        this.f982k = i10;
        this.f983l = i11;
        Resources resources = context.getResources();
        this.f981j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(j.d.f13870d));
        this.f988q = view;
        this.f984m = new MenuPopupWindow(context, null, i10, i11);
        eVar.c(this, context);
    }

    private boolean r() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f992u || (view = this.f988q) == null) {
            return false;
        }
        this.f989r = view;
        this.f984m.K(this);
        this.f984m.L(this);
        this.f984m.J(true);
        View view2 = this.f989r;
        boolean z10 = this.f991t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f991t = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f985n);
        }
        view2.addOnAttachStateChangeListener(this.f986o);
        this.f984m.D(view2);
        this.f984m.G(this.f995x);
        if (!this.f993v) {
            this.f994w = i.f(this.f979h, null, this.f977c, this.f981j);
            this.f993v = true;
        }
        this.f984m.F(this.f994w);
        this.f984m.I(2);
        this.f984m.H(e());
        this.f984m.b();
        ListView listViewJ = this.f984m.j();
        listViewJ.setOnKeyListener(this);
        if (this.f996y && this.f978e.z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f977c).inflate(j.g.f13943n, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f978e.z());
            }
            frameLayout.setEnabled(false);
            listViewJ.addHeaderView(frameLayout, null, false);
        }
        this.f984m.p(this.f979h);
        this.f984m.b();
        return true;
    }

    @Override // androidx.appcompat.view.menu.n
    public boolean a() {
        return !this.f992u && this.f984m.a();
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
            this.f984m.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void g(View view) {
        this.f988q = view;
    }

    @Override // androidx.appcompat.view.menu.i
    public void i(boolean z10) {
        this.f979h.setForceShowIcon(z10);
    }

    @Override // androidx.appcompat.view.menu.n
    public ListView j() {
        return this.f984m.j();
    }

    @Override // androidx.appcompat.view.menu.i
    public void k(int i10) {
        this.f995x = i10;
    }

    @Override // androidx.appcompat.view.menu.i
    public void l(int i10) {
        this.f984m.f(i10);
    }

    @Override // androidx.appcompat.view.menu.i
    public void m(PopupWindow.OnDismissListener onDismissListener) {
        this.f987p = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void n(boolean z10) {
        this.f996y = z10;
    }

    @Override // androidx.appcompat.view.menu.i
    public void o(int i10) {
        this.f984m.l(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void onCloseMenu(e eVar, boolean z10) {
        if (eVar != this.f978e) {
            return;
        }
        dismiss();
        k.a aVar = this.f990s;
        if (aVar != null) {
            aVar.onCloseMenu(eVar, z10);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f992u = true;
        this.f978e.close();
        ViewTreeObserver viewTreeObserver = this.f991t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f991t = this.f989r.getViewTreeObserver();
            }
            this.f991t.removeGlobalOnLayoutListener(this.f985n);
            this.f991t = null;
        }
        this.f989r.removeOnAttachStateChangeListener(this.f986o);
        PopupWindow.OnDismissListener onDismissListener = this.f987p;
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
            j jVar = new j(this.f977c, pVar, this.f989r, this.f980i, this.f982k, this.f983l);
            jVar.j(this.f990s);
            jVar.g(i.p(pVar));
            jVar.i(this.f987p);
            this.f987p = null;
            this.f978e.e(false);
            int iD = this.f984m.d();
            int iO = this.f984m.o();
            if ((Gravity.getAbsoluteGravity(this.f995x, this.f988q.getLayoutDirection()) & 7) == 5) {
                iD += this.f988q.getWidth();
            }
            if (jVar.n(iD, iO)) {
                k.a aVar = this.f990s;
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
        this.f990s = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public void updateMenuView(boolean z10) {
        this.f993v = false;
        MenuAdapter menuAdapter = this.f979h;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = o.this.f991t;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    o.this.f991t = view.getViewTreeObserver();
                }
                o oVar = o.this;
                oVar.f991t.removeGlobalOnLayoutListener(oVar.f985n);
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
