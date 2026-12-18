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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i0.b {
    private View A;
    private q0.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f936h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f938j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f940l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    e f942n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p f943o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f945q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f946r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f947s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f954z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f937i = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f939k = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f941m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f948t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f949u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f950v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f951w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f952x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f953y = 16;
    private boolean D = false;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements q0.b.InterfaceC0225b {
        a() {
        }

        @Override // q0.b.InterfaceC0225b
        public void onActionProviderVisibilityChanged(boolean z10) {
            g gVar = g.this;
            gVar.f942n.M(gVar);
        }
    }

    g(e eVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f942n = eVar;
        this.f929a = i11;
        this.f930b = i10;
        this.f931c = i12;
        this.f932d = i13;
        this.f933e = charSequence;
        this.f954z = i14;
    }

    private static void d(StringBuilder sb, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f952x && (this.f950v || this.f951w)) {
            drawable = h0.a.r(drawable).mutate();
            if (this.f950v) {
                h0.a.o(drawable, this.f948t);
            }
            if (this.f951w) {
                h0.a.p(drawable, this.f949u);
            }
            this.f952x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f942n.K() && g() != 0;
    }

    public boolean B() {
        return (this.f954z & 4) == 4;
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
        this.f942n.N(true);
        q0.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.i(new a());
        }
        return this;
    }

    public void c() {
        this.f942n.L(this);
    }

    @Override // i0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f954z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f942n.f(this);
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
            return this.f942n.m(this);
        }
        return false;
    }

    public int f() {
        return this.f932d;
    }

    char g() {
        return this.f942n.J() ? this.f938j : this.f936h;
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
        return this.f939k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f938j;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f946r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f930b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f940l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f941m == 0) {
            return null;
        }
        Drawable drawableB = k.a.b(this.f942n.w(), this.f941m);
        this.f941m = 0;
        this.f940l = drawableB;
        return e(drawableB);
    }

    @Override // i0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f948t;
    }

    @Override // i0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f949u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f935g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f929a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // i0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f937i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f936h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f931c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f943o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f933e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f934f;
        return charSequence != null ? charSequence : this.f933e;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f947s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f942n.w().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f942n.w()).hasPermanentMenuKey()) {
            sb.append(resources.getString(j.h.f13947n));
        }
        int i10 = this.f942n.J() ? this.f939k : this.f937i;
        d(sb, i10, 65536, resources.getString(j.h.f13943j));
        d(sb, i10, BlockstoreClient.MAX_SIZE, resources.getString(j.h.f13939f));
        d(sb, i10, 2, resources.getString(j.h.f13938e));
        d(sb, i10, 1, resources.getString(j.h.f13944k));
        d(sb, i10, 4, resources.getString(j.h.f13946m));
        d(sb, i10, 8, resources.getString(j.h.f13942i));
        if (cG == '\b') {
            sb.append(resources.getString(j.h.f13940g));
        } else if (cG == '\n') {
            sb.append(resources.getString(j.h.f13941h));
        } else if (cG != ' ') {
            sb.append(cG);
        } else {
            sb.append(resources.getString(j.h.f13945l));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f943o != null;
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
        return (this.f953y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f953y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f953y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        q0.b bVar = this.B;
        if (bVar == null || !bVar.f()) {
            return (this.f953y & 8) == 0;
        }
        return (this.f953y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        q0.b bVar;
        if ((this.f954z & 8) != 0) {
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
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f945q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f942n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f944p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f935g != null) {
            try {
                this.f942n.w().startActivity(this.f935g);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        q0.b bVar = this.B;
        return bVar != null && bVar.d();
    }

    public boolean l() {
        return (this.f953y & 32) == 32;
    }

    public boolean m() {
        return (this.f953y & 4) != 0;
    }

    public boolean n() {
        return (this.f954z & 1) == 1;
    }

    public boolean o() {
        return (this.f954z & 2) == 2;
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public i0.b setActionView(int i10) {
        Context contextW = this.f942n.w();
        setActionView(LayoutInflater.from(contextW).inflate(i10, (ViewGroup) new LinearLayout(contextW), false));
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public i0.b setActionView(View view) {
        int i10;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f929a) > 0) {
            view.setId(i10);
        }
        this.f942n.L(this);
        return this;
    }

    public void r(boolean z10) {
        this.D = z10;
        this.f942n.N(false);
    }

    void s(boolean z10) {
        int i10 = this.f953y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f953y = i11;
        if (i10 != i11) {
            this.f942n.N(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f938j == c10) {
            return this;
        }
        this.f938j = Character.toLowerCase(c10);
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f953y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f953y = i11;
        if (i10 != i11) {
            this.f942n.N(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f953y & 4) != 0) {
            this.f942n.Y(this);
            return this;
        }
        s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f953y |= 16;
        } else {
            this.f953y &= -17;
        }
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f941m = 0;
        this.f940l = drawable;
        this.f952x = true;
        this.f942n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f948t = colorStateList;
        this.f950v = true;
        this.f952x = true;
        this.f942n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f949u = mode;
        this.f951w = true;
        this.f952x = true;
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f935g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f936h == c10) {
            return this;
        }
        this.f936h = c10;
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f945q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f936h = c10;
        this.f938j = Character.toLowerCase(c11);
        this.f942n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f954z = i10;
        this.f942n.L(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f933e = charSequence;
        this.f942n.N(false);
        p pVar = this.f943o;
        if (pVar != null) {
            pVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f934f = charSequence;
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f942n.M(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f953y = (z10 ? 4 : 0) | (this.f953y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f933e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f953y |= 32;
        } else {
            this.f953y &= -33;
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
        this.f943o = pVar;
        pVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f953y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f953y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f942n.C();
    }

    @Override // android.view.MenuItem
    public i0.b setContentDescription(CharSequence charSequence) {
        this.f946r = charSequence;
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public i0.b setTooltipText(CharSequence charSequence) {
        this.f947s = charSequence;
        this.f942n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f938j == c10 && this.f939k == i10) {
            return this;
        }
        this.f938j = Character.toLowerCase(c10);
        this.f939k = KeyEvent.normalizeMetaState(i10);
        this.f942n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f936h == c10 && this.f937i == i10) {
            return this;
        }
        this.f936h = c10;
        this.f937i = KeyEvent.normalizeMetaState(i10);
        this.f942n.N(false);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f936h = c10;
        this.f937i = KeyEvent.normalizeMetaState(i10);
        this.f938j = Character.toLowerCase(c11);
        this.f939k = KeyEvent.normalizeMetaState(i11);
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f940l = null;
        this.f941m = i10;
        this.f952x = true;
        this.f942n.N(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f942n.w().getString(i10));
    }
}
