package com.google.android.material.navigation;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.appcompat.view.menu.l;
import androidx.transition.r;
import androidx.transition.t;
import com.google.android.material.internal.x;
import java.util.HashSet;
import r0.s;
import t5.k;
import x5.o;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements l {
    private static final int DEFAULT_COLLAPSED_MAX_COUNT = 7;
    private static final int NO_PADDING = -1;
    private static final int NO_SELECTED_ITEM = -1;
    private final SparseArray<com.google.android.material.badge.a> badgeDrawables;
    private g[] buttons;
    private MenuItem checkedItem;
    private int collapsedMaxItemCount;
    private boolean dividersEnabled;
    private boolean expanded;
    private int horizontalItemTextAppearanceActive;
    private int horizontalItemTextAppearanceInactive;
    private int iconLabelHorizontalSpacing;
    private ColorStateList itemActiveIndicatorColor;
    private boolean itemActiveIndicatorEnabled;
    private int itemActiveIndicatorExpandedHeight;
    private int itemActiveIndicatorExpandedMarginHorizontal;
    private final Rect itemActiveIndicatorExpandedPadding;
    private int itemActiveIndicatorExpandedWidth;
    private int itemActiveIndicatorHeight;
    private int itemActiveIndicatorLabelPadding;
    private int itemActiveIndicatorMarginHorizontal;
    private boolean itemActiveIndicatorResizeable;
    private o itemActiveIndicatorShapeAppearance;
    private int itemActiveIndicatorWidth;
    private Drawable itemBackground;
    private int itemBackgroundRes;
    private int itemGravity;
    private int itemIconGravity;
    private int itemIconSize;
    private ColorStateList itemIconTint;
    private int itemPaddingBottom;
    private int itemPaddingTop;
    private p0.d itemPool;
    private int itemPoolSize;
    private ColorStateList itemRippleColor;
    private int itemTextAppearanceActive;
    private boolean itemTextAppearanceActiveBoldEnabled;
    private int itemTextAppearanceInactive;
    private final ColorStateList itemTextColorDefault;
    private ColorStateList itemTextColorFromUser;
    private int labelMaxLines;
    private int labelVisibilityMode;
    private boolean measurePaddingFromLabelBaseline;
    private f menu;
    private final View.OnClickListener onClickListener;
    private final SparseArray<View.OnTouchListener> onTouchListeners;
    private NavigationBarPresenter presenter;
    private boolean scaleLabelWithFont;
    private int selectedItemId;
    private int selectedItemPosition;
    private final t set;
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] DISABLED_STATE_SET = {-16842910};

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            androidx.appcompat.view.menu.g itemData = ((NavigationBarItemView) view).getItemData();
            boolean zE = NavigationBarMenuView.this.menu.e(itemData, NavigationBarMenuView.this.presenter, 0);
            if (itemData == null || !itemData.isCheckable()) {
                return;
            }
            if (!zE || itemData.isChecked()) {
                NavigationBarMenuView.this.setCheckedItem(itemData);
            }
        }
    }

    public NavigationBarMenuView(Context context) {
        super(context);
        this.onTouchListeners = new SparseArray<>();
        this.selectedItemId = -1;
        this.selectedItemPosition = -1;
        this.badgeDrawables = new SparseArray<>();
        this.itemPaddingTop = -1;
        this.itemPaddingBottom = -1;
        this.itemActiveIndicatorLabelPadding = -1;
        this.iconLabelHorizontalSpacing = -1;
        this.itemGravity = 49;
        this.itemActiveIndicatorResizeable = false;
        this.labelMaxLines = 1;
        this.itemPoolSize = 0;
        this.checkedItem = null;
        this.collapsedMaxItemCount = 7;
        this.dividersEnabled = false;
        this.itemActiveIndicatorExpandedPadding = new Rect();
        this.itemTextColorDefault = createDefaultColorStateList(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.set = null;
        } else {
            androidx.transition.a aVar = new androidx.transition.a();
            this.set = aVar;
            aVar.v0(0);
            aVar.t(TextView.class, true);
            aVar.d0(k.f(getContext(), k5.c.W, getResources().getInteger(k5.h.f14555b)));
            aVar.f0(k.g(getContext(), k5.c.f14374f0, l5.a.f15491b));
            aVar.n0(new x());
        }
        this.onClickListener = new a();
        setImportantForAccessibility(1);
    }

    private Drawable createItemActiveIndicatorDrawable() {
        if (this.itemActiveIndicatorShapeAppearance == null || this.itemActiveIndicatorColor == null) {
            return null;
        }
        x5.i iVar = new x5.i(this.itemActiveIndicatorShapeAppearance);
        iVar.k0(this.itemActiveIndicatorColor);
        return iVar;
    }

    private NavigationBarItemView createMenuItem(int i10, androidx.appcompat.view.menu.g gVar, boolean z10, boolean z11) {
        this.presenter.c(true);
        gVar.setCheckable(true);
        this.presenter.c(false);
        NavigationBarItemView newItem = getNewItem();
        newItem.setShifting(z10);
        newItem.setLabelMaxLines(this.labelMaxLines);
        newItem.setIconTintList(this.itemIconTint);
        newItem.setIconSize(this.itemIconSize);
        newItem.setTextColor(this.itemTextColorDefault);
        newItem.setTextAppearanceInactive(this.itemTextAppearanceInactive);
        newItem.setTextAppearanceActive(this.itemTextAppearanceActive);
        newItem.setHorizontalTextAppearanceInactive(this.horizontalItemTextAppearanceInactive);
        newItem.setHorizontalTextAppearanceActive(this.horizontalItemTextAppearanceActive);
        newItem.setTextAppearanceActiveBoldEnabled(this.itemTextAppearanceActiveBoldEnabled);
        newItem.setTextColor(this.itemTextColorFromUser);
        int i11 = this.itemPaddingTop;
        if (i11 != -1) {
            newItem.setItemPaddingTop(i11);
        }
        int i12 = this.itemPaddingBottom;
        if (i12 != -1) {
            newItem.setItemPaddingBottom(i12);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.measurePaddingFromLabelBaseline);
        newItem.setLabelFontScalingEnabled(this.scaleLabelWithFont);
        int i13 = this.itemActiveIndicatorLabelPadding;
        if (i13 != -1) {
            newItem.setActiveIndicatorLabelPadding(i13);
        }
        int i14 = this.iconLabelHorizontalSpacing;
        if (i14 != -1) {
            newItem.setIconLabelHorizontalSpacing(i14);
        }
        newItem.setActiveIndicatorWidth(this.itemActiveIndicatorWidth);
        newItem.setActiveIndicatorHeight(this.itemActiveIndicatorHeight);
        newItem.setActiveIndicatorExpandedWidth(this.itemActiveIndicatorExpandedWidth);
        newItem.setActiveIndicatorExpandedHeight(this.itemActiveIndicatorExpandedHeight);
        newItem.setActiveIndicatorMarginHorizontal(this.itemActiveIndicatorMarginHorizontal);
        newItem.setItemGravity(this.itemGravity);
        newItem.setActiveIndicatorExpandedPadding(this.itemActiveIndicatorExpandedPadding);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.itemActiveIndicatorExpandedMarginHorizontal);
        newItem.setActiveIndicatorDrawable(createItemActiveIndicatorDrawable());
        newItem.setActiveIndicatorResizeable(this.itemActiveIndicatorResizeable);
        newItem.setActiveIndicatorEnabled(this.itemActiveIndicatorEnabled);
        Drawable drawable = this.itemBackground;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.itemBackgroundRes);
        }
        newItem.setItemRippleColor(this.itemRippleColor);
        newItem.setLabelVisibilityMode(this.labelVisibilityMode);
        newItem.setItemIconGravity(this.itemIconGravity);
        newItem.setOnlyShowWhenExpanded(z11);
        newItem.setExpanded(this.expanded);
        newItem.initialize(gVar, 0);
        newItem.setItemPosition(i10);
        int itemId = gVar.getItemId();
        newItem.setOnTouchListener(this.onTouchListeners.get(itemId));
        newItem.setOnClickListener(this.onClickListener);
        int i15 = this.selectedItemId;
        if (i15 != 0 && itemId == i15) {
            this.selectedItemPosition = i10;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.collapsedMaxItemCount, this.menu.d());
    }

    private NavigationBarItemView getNewItem() {
        p0.d dVar = this.itemPool;
        NavigationBarItemView navigationBarItemView = dVar != null ? (NavigationBarItemView) dVar.b() : null;
        return navigationBarItemView == null ? createNavigationBarItemView(getContext()) : navigationBarItemView;
    }

    private boolean isMenuStructureSame() {
        f fVar;
        if (this.buttons == null || (fVar = this.menu) == null || fVar.g() != this.buttons.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= this.buttons.length) {
                return true;
            }
            if ((this.menu.b(i10) instanceof com.google.android.material.navigation.a) && !(this.buttons[i10] instanceof NavigationBarDividerView)) {
                return false;
            }
            boolean z10 = this.menu.b(i10).hasSubMenu() && !(this.buttons[i10] instanceof NavigationBarSubheaderView);
            boolean z11 = (this.menu.b(i10).hasSubMenu() || (this.buttons[i10] instanceof NavigationBarItemView)) ? false : true;
            if (!(this.menu.b(i10) instanceof com.google.android.material.navigation.a) && (z10 || z11)) {
                break;
            }
            i10++;
        }
        return false;
    }

    private boolean isValidId(int i10) {
        return i10 != -1;
    }

    private void releaseItemPool() {
        g[] gVarArr = this.buttons;
        if (gVarArr == null || this.itemPool == null) {
            return;
        }
        for (g gVar : gVarArr) {
            if (gVar instanceof NavigationBarItemView) {
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                this.itemPool.a(navigationBarItemView);
                navigationBarItemView.clear();
            }
        }
    }

    private void removeUnusedBadges() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.menu.g(); i10++) {
            hashSet.add(Integer.valueOf(this.menu.b(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.badgeDrawables.size(); i11++) {
            int iKeyAt = this.badgeDrawables.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.badgeDrawables.delete(iKeyAt);
            }
        }
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        com.google.android.material.badge.a aVar;
        int id = navigationBarItemView.getId();
        if (isValidId(id) && (aVar = this.badgeDrawables.get(id)) != null) {
            navigationBarItemView.setBadge(aVar);
        }
    }

    private void validateMenuItemId(int i10) {
        if (isValidId(i10)) {
            return;
        }
        throw new IllegalArgumentException(i10 + " is not a valid view id");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public void buildMenuView() {
        View viewCreateMenuItem;
        removeAllViews();
        releaseItemPool();
        this.presenter.c(true);
        this.menu.f();
        this.presenter.c(false);
        int iA = this.menu.a();
        if (iA == 0) {
            this.selectedItemId = 0;
            this.selectedItemPosition = 0;
            this.buttons = null;
            this.itemPool = null;
            return;
        }
        if (this.itemPool == null || this.itemPoolSize != iA) {
            this.itemPoolSize = iA;
            this.itemPool = new p0.f(iA);
        }
        removeUnusedBadges();
        int iG = this.menu.g();
        this.buttons = new g[iG];
        boolean zIsShifting = isShifting(this.labelVisibilityMode, getCurrentVisibleContentItemCount());
        int size = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iG; i11++) {
            MenuItem menuItemB = this.menu.b(i11);
            boolean z10 = menuItemB instanceof com.google.android.material.navigation.a;
            if (z10) {
                NavigationBarDividerView navigationBarDividerView = new NavigationBarDividerView(getContext());
                navigationBarDividerView.setOnlyShowWhenExpanded(true);
                navigationBarDividerView.setDividersEnabled(this.dividersEnabled);
                viewCreateMenuItem = navigationBarDividerView;
            } else if (menuItemB.hasSubMenu()) {
                if (size > 0) {
                    throw new IllegalArgumentException("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                }
                NavigationBarSubheaderView navigationBarSubheaderView = new NavigationBarSubheaderView(getContext());
                int i12 = this.horizontalItemTextAppearanceActive;
                if (i12 == 0) {
                    i12 = this.itemTextAppearanceActive;
                }
                navigationBarSubheaderView.setTextAppearance(i12);
                navigationBarSubheaderView.setTextColor(this.itemTextColorFromUser);
                navigationBarSubheaderView.setOnlyShowWhenExpanded(true);
                navigationBarSubheaderView.initialize((androidx.appcompat.view.menu.g) menuItemB, 0);
                size = menuItemB.getSubMenu().size();
                viewCreateMenuItem = navigationBarSubheaderView;
            } else if (size > 0) {
                size--;
                viewCreateMenuItem = createMenuItem(i11, (androidx.appcompat.view.menu.g) menuItemB, zIsShifting, true);
            } else {
                androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) menuItemB;
                boolean z11 = i10 >= this.collapsedMaxItemCount;
                i10++;
                viewCreateMenuItem = createMenuItem(i11, gVar, zIsShifting, z11);
            }
            if (!z10 && menuItemB.isCheckable() && this.selectedItemPosition == -1) {
                this.selectedItemPosition = i11;
            }
            this.buttons[i11] = viewCreateMenuItem;
            addView(viewCreateMenuItem);
        }
        int iMin = Math.min(iG - 1, this.selectedItemPosition);
        this.selectedItemPosition = iMin;
        setCheckedItem(this.buttons[iMin].getItemData());
    }

    public ColorStateList createDefaultColorStateList(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListA = k.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(j.a.f13857z, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateListA.getDefaultColor();
        int[] iArr = DISABLED_STATE_SET;
        return new ColorStateList(new int[][]{iArr, CHECKED_STATE_SET, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListA.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    protected abstract NavigationBarItemView createNavigationBarItemView(Context context);

    public NavigationBarItemView findItemView(int i10) {
        validateMenuItemId(i10);
        g[] gVarArr = this.buttons;
        if (gVarArr == null) {
            return null;
        }
        for (g gVar : gVarArr) {
            if (gVar instanceof NavigationBarItemView) {
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                if (navigationBarItemView.getId() == i10) {
                    return navigationBarItemView;
                }
            }
        }
        return null;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.itemActiveIndicatorLabelPadding;
    }

    public com.google.android.material.badge.a getBadge(int i10) {
        return this.badgeDrawables.get(i10);
    }

    SparseArray<com.google.android.material.badge.a> getBadgeDrawables() {
        return this.badgeDrawables;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.expanded ? this.menu.c() : getCollapsedVisibleItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.horizontalItemTextAppearanceActive;
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.horizontalItemTextAppearanceInactive;
    }

    public int getIconLabelHorizontalSpacing() {
        return this.iconLabelHorizontalSpacing;
    }

    public ColorStateList getIconTintList() {
        return this.itemIconTint;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.itemActiveIndicatorColor;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.itemActiveIndicatorEnabled;
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.itemActiveIndicatorExpandedHeight;
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.itemActiveIndicatorExpandedMarginHorizontal;
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.itemActiveIndicatorExpandedWidth;
    }

    public int getItemActiveIndicatorHeight() {
        return this.itemActiveIndicatorHeight;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.itemActiveIndicatorMarginHorizontal;
    }

    public o getItemActiveIndicatorShapeAppearance() {
        return this.itemActiveIndicatorShapeAppearance;
    }

    public int getItemActiveIndicatorWidth() {
        return this.itemActiveIndicatorWidth;
    }

    public Drawable getItemBackground() {
        g[] gVarArr = this.buttons;
        if (gVarArr != null && gVarArr.length > 0) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    return ((NavigationBarItemView) gVar).getBackground();
                }
            }
        }
        return this.itemBackground;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.itemBackgroundRes;
    }

    public int getItemGravity() {
        return this.itemGravity;
    }

    public int getItemIconGravity() {
        return this.itemIconGravity;
    }

    public int getItemIconSize() {
        return this.itemIconSize;
    }

    public int getItemPaddingBottom() {
        return this.itemPaddingBottom;
    }

    public int getItemPaddingTop() {
        return this.itemPaddingTop;
    }

    public ColorStateList getItemRippleColor() {
        return this.itemRippleColor;
    }

    public int getItemTextAppearanceActive() {
        return this.itemTextAppearanceActive;
    }

    public int getItemTextAppearanceInactive() {
        return this.itemTextAppearanceInactive;
    }

    public ColorStateList getItemTextColor() {
        return this.itemTextColorFromUser;
    }

    public int getLabelMaxLines() {
        return this.labelMaxLines;
    }

    public int getLabelVisibilityMode() {
        return this.labelVisibilityMode;
    }

    protected f getMenu() {
        return this.menu;
    }

    com.google.android.material.badge.a getOrCreateBadge(int i10) {
        validateMenuItemId(i10);
        com.google.android.material.badge.a aVarE = this.badgeDrawables.get(i10);
        if (aVarE == null) {
            aVarE = com.google.android.material.badge.a.e(getContext());
            this.badgeDrawables.put(i10, aVarE);
        }
        NavigationBarItemView navigationBarItemViewFindItemView = findItemView(i10);
        if (navigationBarItemViewFindItemView != null) {
            navigationBarItemViewFindItemView.setBadge(aVarE);
        }
        return aVarE;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.scaleLabelWithFont;
    }

    public int getSelectedItemId() {
        return this.selectedItemId;
    }

    protected int getSelectedItemPosition() {
        return this.selectedItemPosition;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.l
    public void initialize(androidx.appcompat.view.menu.e eVar) {
        this.menu = new f(eVar);
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    protected boolean isItemActiveIndicatorResizeable() {
        return this.itemActiveIndicatorResizeable;
    }

    protected boolean isShifting(int i10, int i11) {
        if (i10 == -1) {
            return i11 > 3;
        }
        return i10 == 0;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        s.P0(accessibilityNodeInfo).k0(s.e.b(1, getCurrentVisibleContentItemCount(), false, 1));
    }

    void removeBadge(int i10) {
        validateMenuItemId(i10);
        NavigationBarItemView navigationBarItemViewFindItemView = findItemView(i10);
        if (navigationBarItemViewFindItemView != null) {
            navigationBarItemViewFindItemView.removeBadge();
        }
        this.badgeDrawables.put(i10, null);
    }

    void restoreBadgeDrawables(SparseArray<com.google.android.material.badge.a> sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            if (this.badgeDrawables.indexOfKey(iKeyAt) < 0) {
                this.badgeDrawables.append(iKeyAt, sparseArray.get(iKeyAt));
            }
        }
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                    com.google.android.material.badge.a aVar = this.badgeDrawables.get(navigationBarItemView.getId());
                    if (aVar != null) {
                        navigationBarItemView.setBadge(aVar);
                    }
                }
            }
        }
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.itemActiveIndicatorLabelPadding = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorLabelPadding(i10);
                }
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        if (this.checkedItem == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.checkedItem;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.checkedItem.setChecked(false);
        }
        menuItem.setChecked(true);
        this.checkedItem = menuItem;
    }

    public void setCollapsedMaxItemCount(int i10) {
        this.collapsedMaxItemCount = i10;
    }

    public void setExpanded(boolean z10) {
        this.expanded = z10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                gVar.setExpanded(z10);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i10) {
        this.horizontalItemTextAppearanceActive = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setHorizontalTextAppearanceActive(i10);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(int i10) {
        this.horizontalItemTextAppearanceInactive = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setHorizontalTextAppearanceInactive(i10);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(int i10) {
        this.iconLabelHorizontalSpacing = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setIconLabelHorizontalSpacing(i10);
                }
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.itemIconTint = colorStateList;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.itemActiveIndicatorColor = colorStateList;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorDrawable(createItemActiveIndicatorDrawable());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.itemActiveIndicatorEnabled = z10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorEnabled(z10);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(int i10) {
        this.itemActiveIndicatorExpandedHeight = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorExpandedHeight(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i10) {
        this.itemActiveIndicatorExpandedMarginHorizontal = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorExpandedMarginHorizontal(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedPadding(int i10, int i11, int i12, int i13) {
        Rect rect = this.itemActiveIndicatorExpandedPadding;
        rect.left = i10;
        rect.top = i11;
        rect.right = i12;
        rect.bottom = i13;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorExpandedPadding(this.itemActiveIndicatorExpandedPadding);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(int i10) {
        this.itemActiveIndicatorExpandedWidth = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorExpandedWidth(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.itemActiveIndicatorHeight = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorHeight(i10);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.itemActiveIndicatorMarginHorizontal = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorMarginHorizontal(i10);
                }
            }
        }
    }

    protected void setItemActiveIndicatorResizeable(boolean z10) {
        this.itemActiveIndicatorResizeable = z10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorResizeable(z10);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(o oVar) {
        this.itemActiveIndicatorShapeAppearance = oVar;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorDrawable(createItemActiveIndicatorDrawable());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.itemActiveIndicatorWidth = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setActiveIndicatorWidth(i10);
                }
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.itemBackground = drawable;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.itemBackgroundRes = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setItemBackground(i10);
                }
            }
        }
    }

    public void setItemGravity(int i10) {
        this.itemGravity = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setItemGravity(i10);
                }
            }
        }
    }

    public void setItemIconGravity(int i10) {
        this.itemIconGravity = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setItemIconGravity(i10);
                }
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.itemIconSize = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setIconSize(i10);
                }
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setItemOnTouchListener(int i10, View.OnTouchListener onTouchListener) {
        if (onTouchListener == null) {
            this.onTouchListeners.remove(i10);
        } else {
            this.onTouchListeners.put(i10, onTouchListener);
        }
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if ((gVar instanceof NavigationBarItemView) && gVar.getItemData() != null && gVar.getItemData().getItemId() == i10) {
                    ((NavigationBarItemView) gVar).setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.itemPaddingBottom = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setItemPaddingBottom(this.itemPaddingBottom);
                }
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.itemPaddingTop = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setItemPaddingTop(i10);
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.itemRippleColor = colorStateList;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.itemTextAppearanceActive = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setTextAppearanceActive(i10);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.itemTextAppearanceActiveBoldEnabled = z10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setTextAppearanceActiveBoldEnabled(z10);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.itemTextAppearanceInactive = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setTextAppearanceInactive(i10);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.itemTextColorFromUser = colorStateList;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z10) {
        this.scaleLabelWithFont = z10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setLabelFontScalingEnabled(z10);
                }
            }
        }
    }

    public void setLabelMaxLines(int i10) {
        this.labelMaxLines = i10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setLabelMaxLines(i10);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.labelVisibilityMode = i10;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z10) {
        this.measurePaddingFromLabelBaseline = z10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).setMeasureBottomPaddingFromLabelBaseline(z10);
                }
            }
        }
    }

    public void setPresenter(NavigationBarPresenter navigationBarPresenter) {
        this.presenter = navigationBarPresenter;
    }

    public void setSubmenuDividersEnabled(boolean z10) {
        if (this.dividersEnabled == z10) {
            return;
        }
        this.dividersEnabled = z10;
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarDividerView) {
                    ((NavigationBarDividerView) gVar).setDividersEnabled(z10);
                }
            }
        }
    }

    void tryRestoreSelectedItemId(int i10) {
        int iG = this.menu.g();
        for (int i11 = 0; i11 < iG; i11++) {
            MenuItem menuItemB = this.menu.b(i11);
            if (i10 == menuItemB.getItemId()) {
                this.selectedItemId = i10;
                this.selectedItemPosition = i11;
                setCheckedItem(menuItemB);
                return;
            }
        }
    }

    public void updateActiveIndicator(int i10) {
        g[] gVarArr = this.buttons;
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                if (gVar instanceof NavigationBarItemView) {
                    ((NavigationBarItemView) gVar).updateActiveIndicatorLayoutParams(i10);
                }
            }
        }
    }

    public void updateMenuView() {
        t tVar;
        if (this.menu == null || this.buttons == null) {
            return;
        }
        this.presenter.c(true);
        this.menu.f();
        this.presenter.c(false);
        if (!isMenuStructureSame()) {
            buildMenuView();
            return;
        }
        int i10 = this.selectedItemId;
        int iG = this.menu.g();
        for (int i11 = 0; i11 < iG; i11++) {
            MenuItem menuItemB = this.menu.b(i11);
            if (menuItemB.isChecked()) {
                setCheckedItem(menuItemB);
                this.selectedItemId = menuItemB.getItemId();
                this.selectedItemPosition = i11;
            }
        }
        if (i10 != this.selectedItemId && (tVar = this.set) != null) {
            r.a(this, tVar);
        }
        boolean zIsShifting = isShifting(this.labelVisibilityMode, getCurrentVisibleContentItemCount());
        for (int i12 = 0; i12 < iG; i12++) {
            this.presenter.c(true);
            this.buttons[i12].setExpanded(this.expanded);
            g gVar = this.buttons[i12];
            if (gVar instanceof NavigationBarItemView) {
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) gVar;
                navigationBarItemView.setLabelVisibilityMode(this.labelVisibilityMode);
                navigationBarItemView.setItemIconGravity(this.itemIconGravity);
                navigationBarItemView.setItemGravity(this.itemGravity);
                navigationBarItemView.setShifting(zIsShifting);
            }
            if (this.menu.b(i12) instanceof androidx.appcompat.view.menu.g) {
                this.buttons[i12].initialize((androidx.appcompat.view.menu.g) this.menu.b(i12), 0);
            }
            this.presenter.c(false);
        }
    }
}
