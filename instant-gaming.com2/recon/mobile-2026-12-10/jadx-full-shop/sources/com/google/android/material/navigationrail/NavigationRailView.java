package com.google.android.material.navigationrail;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.o0;
import androidx.transition.k;
import androidx.transition.r;
import androidx.transition.t;
import com.google.android.gms.common.api.Api;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.z;
import com.google.android.material.navigation.NavigationBarDividerView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarView;
import k5.e;
import k5.l;
import k5.m;
import q0.x1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class NavigationRailView extends NavigationBarView {
    static final int COLLAPSED_MAX_ITEM_COUNT = 7;
    private static final TimeInterpolator CUBIC_BEZIER_INTERPOLATOR = new PathInterpolator(0.38f, 1.21f, 0.22f, 1.0f);
    private static final int DEFAULT_HEADER_GRAVITY = 49;
    static final int DEFAULT_MENU_GRAVITY = 49;
    private static final int EXPAND_DURATION = 500;
    private static final int FADE_DURATION = 100;
    static final int NO_ITEM_MINIMUM_HEIGHT = -1;
    private int collapsedIconGravity;
    private int collapsedItemGravity;
    private int collapsedItemMinHeight;
    private int collapsedItemSpacing;
    private NavigationRailFrameLayout contentContainer;
    private final int contentMarginTop;
    private boolean expanded;
    private int expandedIconGravity;
    private int expandedItemGravity;
    private int expandedItemMinHeight;
    private int expandedItemSpacing;
    private final int headerMarginBottom;
    private View headerView;
    private final int maxExpandedWidth;
    private final int minExpandedWidth;
    private Boolean paddingBottomSystemWindowInsets;
    private Boolean paddingStartSystemWindowInsets;
    private Boolean paddingTopSystemWindowInsets;
    private final boolean scrollingEnabled;
    private boolean submenuDividersEnabled;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements c0.d {
        a() {
        }

        @Override // com.google.android.material.internal.c0.d
        public x1 a(View view, x1 x1Var, c0.e eVar) {
            g0.b bVarF = x1Var.f(x1.l.e());
            g0.b bVarF2 = x1Var.f(x1.l.a());
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.shouldApplyWindowInsetPadding(navigationRailView.paddingTopSystemWindowInsets)) {
                eVar.f9950b += bVarF.f13441b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.shouldApplyWindowInsetPadding(navigationRailView2.paddingBottomSystemWindowInsets)) {
                eVar.f9952d += bVarF.f13443d;
            }
            NavigationRailView navigationRailView3 = NavigationRailView.this;
            if (navigationRailView3.shouldApplyWindowInsetPadding(navigationRailView3.paddingStartSystemWindowInsets)) {
                if (c0.n(view)) {
                    eVar.f9949a += Math.max(bVarF.f13442c, bVarF2.f13442c);
                } else {
                    eVar.f9949a += Math.max(bVarF.f13440a, bVarF2.f13440a);
                }
            }
            eVar.a(view);
            return x1Var;
        }
    }

    public NavigationRailView(Context context) {
        this(context, null);
    }

    private void addContentContainer() {
        View view = (View) getMenuView();
        NavigationRailFrameLayout navigationRailFrameLayout = new NavigationRailFrameLayout(getContext());
        this.contentContainer = navigationRailFrameLayout;
        navigationRailFrameLayout.setPaddingTop(this.contentMarginTop);
        this.contentContainer.setScrollingEnabled(this.scrollingEnabled);
        this.contentContainer.setClipChildren(false);
        this.contentContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.contentContainer.addView(view);
        if (!this.scrollingEnabled) {
            addView(this.contentContainer);
            return;
        }
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(this.contentContainer);
        scrollView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(scrollView);
    }

    private void applyWindowInsets() {
        c0.f(this, new a());
    }

    private int getMaxChildWidth() {
        int childCount = getNavigationRailMenuView().getChildCount();
        int iMax = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getNavigationRailMenuView().getChildAt(i10);
            if (childAt.getVisibility() != 8 && !(childAt instanceof NavigationBarDividerView)) {
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
        }
        return iMax;
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    private int makeExpandedWidthMeasureSpec(int i10, int i11) {
        int iMin = Math.min(this.minExpandedWidth, View.MeasureSpec.getSize(i10));
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            return i10;
        }
        int iMax = Math.max(i11, iMin);
        View view = this.headerView;
        if (view != null) {
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(getSuggestedMinimumWidth(), Math.min(iMax, this.maxExpandedWidth)), 1073741824);
    }

    private int makeMinWidthSpec(int i10) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i10) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    private void setExpanded(boolean z10) {
        if (this.expanded == z10) {
            return;
        }
        startTransitionAnimation();
        this.expanded = z10;
        int i10 = this.collapsedIconGravity;
        int i11 = this.collapsedItemSpacing;
        int i12 = this.collapsedItemMinHeight;
        int i13 = this.collapsedItemGravity;
        if (z10) {
            i10 = this.expandedIconGravity;
            i11 = this.expandedItemSpacing;
            i12 = this.expandedItemMinHeight;
            i13 = this.expandedItemGravity;
        }
        getNavigationRailMenuView().setItemGravity(i13);
        super.setItemIconGravity(i10);
        getNavigationRailMenuView().setItemSpacing(i11);
        getNavigationRailMenuView().setItemMinimumHeight(i12);
        getNavigationRailMenuView().setExpanded(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldApplyWindowInsetPadding(Boolean bool) {
        return bool != null ? bool.booleanValue() : getFitsSystemWindows();
    }

    private void startTransitionAnimation() {
        if (isLaidOut()) {
            k kVarF0 = new androidx.transition.b().d0(500L).f0(CUBIC_BEZIER_INTERPOLATOR);
            k kVarD0 = new androidx.transition.c().d0(100L);
            k kVarD1 = new androidx.transition.c().d0(100L);
            b bVar = new b();
            k kVarD2 = new androidx.transition.c().d0(100L);
            int childCount = getNavigationRailMenuView().getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getNavigationRailMenuView().getChildAt(i10);
                if (childAt instanceof NavigationBarItemView) {
                    NavigationBarItemView navigationBarItemView = (NavigationBarItemView) childAt;
                    kVarF0.s(navigationBarItemView.getLabelGroup(), true);
                    kVarF0.s(navigationBarItemView.getExpandedLabelGroup(), true);
                    if (this.expanded) {
                        kVarD1.e(navigationBarItemView.getExpandedLabelGroup());
                        kVarD0.e(navigationBarItemView.getLabelGroup());
                    } else {
                        kVarD1.e(navigationBarItemView.getLabelGroup());
                        kVarD0.e(navigationBarItemView.getExpandedLabelGroup());
                    }
                    bVar.e(navigationBarItemView.getExpandedLabelGroup());
                }
                kVarD2.e(childAt);
            }
            t tVar = new t();
            tVar.v0(0);
            tVar.n0(kVarF0).n0(kVarD0).n0(bVar);
            if (!this.expanded) {
                tVar.n0(kVarD2);
            }
            t tVar2 = new t();
            tVar2.v0(0);
            tVar2.n0(kVarD1);
            if (this.expanded) {
                tVar2.n0(kVarD2);
            }
            t tVar3 = new t();
            tVar3.v0(1);
            tVar3.n0(tVar2).n0(tVar);
            r.a((ViewGroup) getParent(), tVar3);
        }
    }

    public void addHeaderView(int i10) {
        addHeaderView(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this, false));
    }

    public void collapse() {
        if (this.expanded) {
            setExpanded(false);
            announceForAccessibility(getResources().getString(k5.k.f14585a0));
        }
    }

    public void expand() {
        if (this.expanded) {
            return;
        }
        setExpanded(true);
        announceForAccessibility(getResources().getString(k5.k.f14587b0));
    }

    public int getCollapsedItemMinimumHeight() {
        return this.collapsedItemMinHeight;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getCollapsedMaxItemCount() {
        return 7;
    }

    public int getExpandedItemMinimumHeight() {
        return this.expandedItemMinHeight;
    }

    public View getHeaderView() {
        return this.headerView;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getItemGravity() {
        return getNavigationRailMenuView().getItemGravity();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getItemIconGravity() {
        return getNavigationRailMenuView().getItemIconGravity();
    }

    public int getItemMinimumHeight() {
        return getNavigationRailMenuView().getItemMinimumHeight();
    }

    public int getItemSpacing() {
        return getNavigationRailMenuView().getItemSpacing();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    public boolean getSubmenuDividersEnabled() {
        return this.submenuDividersEnabled;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    protected boolean isSubMenuSupported() {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMakeMinWidthSpec = makeMinWidthSpec(i10);
        if (this.expanded) {
            measureChild(getNavigationRailMenuView(), i10, i11);
            View view = this.headerView;
            if (view != null) {
                measureChild(view, i10, i11);
            }
            iMakeMinWidthSpec = makeExpandedWidthMeasureSpec(i10, getMaxChildWidth());
            if (getItemActiveIndicatorExpandedWidth() == -1) {
                getNavigationRailMenuView().updateActiveIndicator(View.MeasureSpec.getSize(iMakeMinWidthSpec));
            }
        }
        super.onMeasure(iMakeMinWidthSpec, i11);
        if (this.contentContainer.getMeasuredHeight() < getMeasuredHeight()) {
            measureChild(this.contentContainer, iMakeMinWidthSpec, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void removeHeaderView() {
        View view = this.headerView;
        if (view != null) {
            this.contentContainer.removeView(view);
            this.headerView = null;
        }
    }

    public void setCollapsedItemMinimumHeight(int i10) {
        this.collapsedItemMinHeight = i10;
        if (this.expanded) {
            return;
        }
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i10);
    }

    public void setCollapsedItemSpacing(int i10) {
        this.collapsedItemSpacing = i10;
        if (this.expanded) {
            return;
        }
        getNavigationRailMenuView().setItemSpacing(i10);
    }

    public void setExpandedItemMinimumHeight(int i10) {
        this.expandedItemMinHeight = i10;
        if (this.expanded) {
            ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i10);
        }
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemGravity(int i10) {
        this.collapsedItemGravity = i10;
        this.expandedItemGravity = i10;
        super.setItemGravity(i10);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public void setItemIconGravity(int i10) {
        this.collapsedIconGravity = i10;
        this.expandedIconGravity = i10;
        super.setItemIconGravity(i10);
    }

    public void setItemMinimumHeight(int i10) {
        this.collapsedItemMinHeight = i10;
        this.expandedItemMinHeight = i10;
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i10);
    }

    public void setItemSpacing(int i10) {
        this.collapsedItemSpacing = i10;
        this.expandedItemSpacing = i10;
        getNavigationRailMenuView().setItemSpacing(i10);
    }

    public void setMenuGravity(int i10) {
        getNavigationRailMenuView().setMenuGravity(i10);
    }

    public void setSubmenuDividersEnabled(boolean z10) {
        if (this.submenuDividersEnabled == z10) {
            return;
        }
        this.submenuDividersEnabled = z10;
        getNavigationRailMenuView().setSubmenuDividersEnabled(z10);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public boolean shouldAddMenuView() {
        return true;
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.f14380i0);
    }

    public void addHeaderView(View view) {
        removeHeaderView();
        this.headerView = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.bottomMargin = this.headerMarginBottom;
        this.contentContainer.addView(view, 0, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.navigation.NavigationBarView
    public NavigationRailMenuView createNavigationBarMenuView(Context context) {
        return new NavigationRailMenuView(context);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, l.Q);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.paddingTopSystemWindowInsets = null;
        this.paddingBottomSystemWindowInsets = null;
        this.paddingStartSystemWindowInsets = null;
        this.expanded = false;
        this.collapsedItemMinHeight = -1;
        this.collapsedIconGravity = 0;
        this.collapsedItemGravity = 49;
        Context context2 = getContext();
        this.expandedItemSpacing = getContext().getResources().getDimensionPixelSize(e.O);
        this.expandedItemGravity = NavigationBarView.ITEM_GRAVITY_START_CENTER;
        this.expandedIconGravity = 1;
        o0 o0VarJ = z.j(context2, attributeSet, m.f14918y7, i10, i11, new int[0]);
        int i12 = m.A7;
        Resources resources = getResources();
        int i13 = e.Q0;
        this.contentMarginTop = o0VarJ.f(i12, resources.getDimensionPixelSize(i13));
        this.headerMarginBottom = o0VarJ.f(m.G7, getResources().getDimensionPixelSize(i13));
        this.scrollingEnabled = o0VarJ.a(m.N7, false);
        setSubmenuDividersEnabled(o0VarJ.a(m.O7, false));
        addContentContainer();
        int iN = o0VarJ.n(m.F7, 0);
        if (iN != 0) {
            addHeaderView(iN);
        }
        setMenuGravity(o0VarJ.k(m.J7, 49));
        int i14 = m.H7;
        int iF = o0VarJ.f(i14, -1);
        int iF2 = o0VarJ.f(i14, -1);
        int i15 = m.f14929z7;
        iF = o0VarJ.s(i15) ? o0VarJ.f(i15, -1) : iF;
        int i16 = m.C7;
        iF2 = o0VarJ.s(i16) ? o0VarJ.f(i16, -1) : iF2;
        setCollapsedItemMinimumHeight(iF);
        setExpandedItemMinimumHeight(iF2);
        this.minExpandedWidth = o0VarJ.f(m.E7, context2.getResources().getDimensionPixelSize(e.S));
        this.maxExpandedWidth = o0VarJ.f(m.D7, context2.getResources().getDimensionPixelSize(e.R));
        int i17 = m.M7;
        if (o0VarJ.s(i17)) {
            this.paddingTopSystemWindowInsets = Boolean.valueOf(o0VarJ.a(i17, false));
        }
        int i18 = m.K7;
        if (o0VarJ.s(i18)) {
            this.paddingBottomSystemWindowInsets = Boolean.valueOf(o0VarJ.a(i18, false));
        }
        int i19 = m.L7;
        if (o0VarJ.s(i19)) {
            this.paddingStartSystemWindowInsets = Boolean.valueOf(o0VarJ.a(i19, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(e.Q);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(e.P);
        float fB = l5.a.b(0.0f, 1.0f, 0.3f, 1.0f, u5.c.f(context2) - 1.0f);
        float fC = l5.a.c(getItemPaddingTop(), dimensionPixelOffset, fB);
        float fC2 = l5.a.c(getItemPaddingBottom(), dimensionPixelOffset2, fB);
        setItemPaddingTop(Math.round(fC));
        setItemPaddingBottom(Math.round(fC2));
        setCollapsedItemSpacing(o0VarJ.f(m.I7, 0));
        setExpanded(o0VarJ.a(m.B7, false));
        o0VarJ.x();
        applyWindowInsets();
    }
}
