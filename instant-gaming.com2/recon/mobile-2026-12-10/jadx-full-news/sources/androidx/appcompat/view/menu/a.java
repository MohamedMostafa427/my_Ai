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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a implements i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f841g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f843i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f847m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f848n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f849o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f842h = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f844j = BlockstoreClient.MAX_SIZE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f850p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f851q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f852r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f853s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f854t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f846l = context;
        this.f835a = i11;
        this.f836b = i10;
        this.f837c = i13;
        this.f838d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f845k;
        if (drawable != null) {
            if (this.f852r || this.f853s) {
                Drawable drawableR = h0.a.r(drawable);
                this.f845k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f845k = drawableMutate;
                if (this.f852r) {
                    h0.a.o(drawableMutate, this.f850p);
                }
                if (this.f853s) {
                    h0.a.p(this.f845k, this.f851q);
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
        return this.f844j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f843i;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f848n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f836b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f845k;
    }

    @Override // i0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f850p;
    }

    @Override // i0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f851q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f840f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f835a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // i0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f842h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f841g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f837c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f838d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f839e;
        return charSequence != null ? charSequence : this.f838d;
    }

    @Override // i0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f849o;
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
        return (this.f854t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f854t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f854t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f854t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f843i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f854t = (z10 ? 1 : 0) | (this.f854t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f854t = (z10 ? 2 : 0) | (this.f854t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f854t = (z10 ? 16 : 0) | (this.f854t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f845k = drawable;
        c();
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f850p = colorStateList;
        this.f852r = true;
        c();
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f851q = mode;
        this.f853s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f840f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f841g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f847m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f841g = c10;
        this.f843i = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f838d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f839e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f854t = (this.f854t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f843i = Character.toLowerCase(c10);
        this.f844j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public i0.b setContentDescription(CharSequence charSequence) {
        this.f848n = charSequence;
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f841g = c10;
        this.f842h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f838d = this.f846l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public i0.b setTooltipText(CharSequence charSequence) {
        this.f849o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f845k = d0.a.f(this.f846l, i10);
        c();
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f841g = c10;
        this.f842h = KeyEvent.normalizeMetaState(i10);
        this.f843i = Character.toLowerCase(c11);
        this.f844j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // i0.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }
}
