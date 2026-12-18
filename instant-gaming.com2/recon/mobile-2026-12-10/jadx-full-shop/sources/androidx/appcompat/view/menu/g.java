package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.gms.auth.blockstore.BlockstoreClient;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i0.b {
    private View A;
    private q0.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f931h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f933j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f935l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e f937n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p f938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f942s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f949z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f932i = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f934k = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f936m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f943t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f944u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f945v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f946w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f947x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f948y = 16;
    private boolean D = false;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements q0.b.InterfaceC0226b {
        a() {
        }

        @Override // q0.b.InterfaceC0226b
        public void onActionProviderVisibilityChanged(boolean z10) {
            g gVar = g.this;
            gVar.f937n.M(gVar);
        }
    }

    g(e eVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f937n = eVar;
        this.f924a = i11;
        this.f925b = i10;
        this.f926c = i12;
        this.f927d = i13;
        this.f928e = charSequence;
        this.f949z = i14;
    }

    private static void d(StringBuilder sb, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f947x && (this.f945v || this.f946w)) {
            drawable = h0.a.r(drawable).mutate();
            if (this.f945v) {
                h0.a.o(drawable, this.f943t);
            }
            if (this.f946w) {
                h0.a.p(drawable, this.f944u);
            }
            this.f947x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f937n.K() && g() != 0;
    }

    public boolean B() {
        return (this.f949z & 4) == 4;
    }

    @Override // i0.b
    public q0.b a() {
        return this.B;
    }

    @Override // i0.b
    public i0.b b(q0.b bVar) {
        q0.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.g();
        }
        this.A = null;
        this.B = bVar;
        this.f937n.N(true);
        q0.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.i(new a());
        }
        return this;
    }

    public void c() {
        this.f937n.L(this);
    }

    @Override // i0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f949z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f937n.f(this);
        }
        return false;
    }

    @Override // i0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f937n.m(this);
        }
        return false;
    }

    public int f() {
        return this.f927d;
    }

    char g() {
        return this.f937n.J() ? this.f933j : this.f931h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // i0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        q0.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View viewC = bVar.c(this);
        this.A = viewC;
        return viewC;
    }

    @Override // i0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f934k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f933j;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f941r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f925b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f935l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f936m == 0) {
            return null;
        }
        Drawable drawableB = k.a.b(this.f937n.w(), this.f936m);
        this.f936m = 0;
        this.f935l = drawableB;
        return e(drawableB);
    }

    @Override // i0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f943t;
    }

    @Override // i0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f944u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f930g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f924a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // i0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f932i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f931h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f926c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f938o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f928e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f929f;
        return charSequence != null ? charSequence : this.f928e;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f942s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f937n.w().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f937n.w()).hasPermanentMenuKey()) {
            sb.append(resources.getString(j.h.f13964n));
        }
        int i10 = this.f937n.J() ? this.f934k : this.f932i;
        d(sb, i10, 65536, resources.getString(j.h.f13960j));
        d(sb, i10, BlockstoreClient.MAX_SIZE, resources.getString(j.h.f13956f));
        d(sb, i10, 2, resources.getString(j.h.f13955e));
        d(sb, i10, 1, resources.getString(j.h.f13961k));
        d(sb, i10, 4, resources.getString(j.h.f13963m));
        d(sb, i10, 8, resources.getString(j.h.f13959i));
        if (cG == '\b') {
            sb.append(resources.getString(j.h.f13957g));
        } else if (cG == '\n') {
            sb.append(resources.getString(j.h.f13958h));
        } else if (cG != ' ') {
            sb.append(cG);
        } else {
            sb.append(resources.getString(j.h.f13962l));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f938o != null;
    }

    CharSequence i(l.a aVar) {
        return (aVar == null || !aVar.prefersCondensedTitle()) ? getTitle() : getTitleCondensed();
    }

    @Override // i0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f948y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f948y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f948y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        q0.b bVar = this.B;
        if (bVar == null || !bVar.f()) {
            return (this.f948y & 8) == 0;
        }
        return (this.f948y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        q0.b bVar;
        if ((this.f949z & 8) != 0) {
            if (this.A == null && (bVar = this.B) != null) {
                this.A = bVar.c(this);
            }
            if (this.A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f940q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f937n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f939p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f930g != null) {
            try {
                this.f937n.w().startActivity(this.f930g);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        q0.b bVar = this.B;
        return bVar != null && bVar.d();
    }

    public boolean l() {
        return (this.f948y & 32) == 32;
    }

    public boolean m() {
        return (this.f948y & 4) != 0;
    }

    public boolean n() {
        return (this.f949z & 1) == 1;
    }

    public boolean o() {
        return (this.f949z & 2) == 2;
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public i0.b setActionView(int i10) {
        Context contextW = this.f937n.w();
        setActionView(LayoutInflater.from(contextW).inflate(i10, (ViewGroup) new LinearLayout(contextW), false));
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public i0.b setActionView(View view) {
        int i10;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f924a) > 0) {
            view.setId(i10);
        }
        this.f937n.L(this);
        return this;
    }

    public void r(boolean z10) {
        this.D = z10;
        this.f937n.N(false);
    }

    void s(boolean z10) {
        int i10 = this.f948y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f948y = i11;
        if (i10 != i11) {
            this.f937n.N(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f933j == c10) {
            return this;
        }
        this.f933j = Character.toLowerCase(c10);
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f948y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f948y = i11;
        if (i10 != i11) {
            this.f937n.N(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f948y & 4) != 0) {
            this.f937n.Y(this);
            return this;
        }
        s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f948y |= 16;
        } else {
            this.f948y &= -17;
        }
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f936m = 0;
        this.f935l = drawable;
        this.f947x = true;
        this.f937n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f943t = colorStateList;
        this.f945v = true;
        this.f947x = true;
        this.f937n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f944u = mode;
        this.f946w = true;
        this.f947x = true;
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f930g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f931h == c10) {
            return this;
        }
        this.f931h = c10;
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f940q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f931h = c10;
        this.f933j = Character.toLowerCase(c11);
        this.f937n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f949z = i10;
        this.f937n.L(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f928e = charSequence;
        this.f937n.N(false);
        p pVar = this.f938o;
        if (pVar != null) {
            pVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f929f = charSequence;
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f937n.M(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f948y = (z10 ? 4 : 0) | (this.f948y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f928e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f948y |= 32;
        } else {
            this.f948y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public i0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(p pVar) {
        this.f938o = pVar;
        pVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f948y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f948y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f937n.C();
    }

    @Override // android.view.MenuItem
    public i0.b setContentDescription(CharSequence charSequence) {
        this.f941r = charSequence;
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public i0.b setTooltipText(CharSequence charSequence) {
        this.f942s = charSequence;
        this.f937n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f933j == c10 && this.f934k == i10) {
            return this;
        }
        this.f933j = Character.toLowerCase(c10);
        this.f934k = KeyEvent.normalizeMetaState(i10);
        this.f937n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f931h == c10 && this.f932i == i10) {
            return this;
        }
        this.f931h = c10;
        this.f932i = KeyEvent.normalizeMetaState(i10);
        this.f937n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f931h = c10;
        this.f932i = KeyEvent.normalizeMetaState(i10);
        this.f933j = Character.toLowerCase(c11);
        this.f934k = KeyEvent.normalizeMetaState(i11);
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f935l = null;
        this.f936m = i10;
        this.f947x = true;
        this.f937n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f937n.w().getString(i10));
    }
}
