package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.google.android.gms.auth.blockstore.BlockstoreClient;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a implements i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f836g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f838i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f843n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f844o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f837h = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f839j = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f845p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f846q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f847r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f848s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f849t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f841l = context;
        this.f830a = i11;
        this.f831b = i10;
        this.f832c = i13;
        this.f833d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f840k;
        if (drawable != null) {
            if (this.f847r || this.f848s) {
                Drawable drawableR = h0.a.r(drawable);
                this.f840k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f840k = drawableMutate;
                if (this.f847r) {
                    h0.a.o(drawableMutate, this.f845p);
                }
                if (this.f848s) {
                    h0.a.p(this.f840k, this.f846q);
                }
            }
        }
    }

    @Override // i0.b
    public q0.b a() {
        return null;
    }

    @Override // i0.b
    public i0.b b(q0.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // i0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public i0.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public i0.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // i0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // i0.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public i0.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // i0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // i0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f839j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f838i;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f843n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f831b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f840k;
    }

    @Override // i0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f845p;
    }

    @Override // i0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f846q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f835f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f830a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // i0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f837h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f836g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f832c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f833d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f834e;
        return charSequence != null ? charSequence : this.f833d;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f844o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // i0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f849t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f849t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f849t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f849t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f838i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f849t = (z10 ? 1 : 0) | (this.f849t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f849t = (z10 ? 2 : 0) | (this.f849t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f849t = (z10 ? 16 : 0) | (this.f849t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f840k = drawable;
        c();
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f845p = colorStateList;
        this.f847r = true;
        c();
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f846q = mode;
        this.f848s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f835f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f836g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f842m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f836g = c10;
        this.f838i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f833d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f834e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f849t = (this.f849t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f838i = Character.toLowerCase(c10);
        this.f839j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public i0.b setContentDescription(CharSequence charSequence) {
        this.f843n = charSequence;
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f836g = c10;
        this.f837h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f833d = this.f841l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public i0.b setTooltipText(CharSequence charSequence) {
        this.f844o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f840k = d0.a.f(this.f841l, i10);
        c();
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f836g = c10;
        this.f837h = KeyEvent.normalizeMetaState(i10);
        this.f838i = Character.toLowerCase(c11);
        this.f839j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
