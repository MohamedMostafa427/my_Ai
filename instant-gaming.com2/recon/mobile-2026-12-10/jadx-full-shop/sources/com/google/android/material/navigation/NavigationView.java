package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.widget.o0;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.q;
import com.google.android.material.internal.r;
import com.google.android.material.internal.z;
import java.util.Objects;
import k5.l;
import k5.m;
import q0.x1;
import x5.o;
import x5.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements t5.b {
    private static final int PRESENTER_NAVIGATION_VIEW_ID = 1;
    private final DrawerLayout.e backDrawerListener;
    private final t5.c backOrchestrator;
    private boolean bottomInsetScrimEnabled;
    private int drawerLayoutCornerSize;
    private final boolean drawerLayoutCornerSizeBackAnimationEnabled;
    private final int drawerLayoutCornerSizeBackAnimationMax;
    private boolean endInsetScrimEnabled;
    d listener;
    private final int maxWidth;
    private final q menu;
    private MenuInflater menuInflater;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    private final r presenter;
    private final s shapeableDelegate;
    private final t5.j sideContainerBackHelper;
    private boolean startInsetScrimEnabled;
    private final int[] tmpLocation;
    private boolean topInsetScrimEnabled;
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] DISABLED_STATE_SET = {-16842910};
    private static final int DEF_STYLE_RES = l.f14626m;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends DrawerLayout.g {
        a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                final t5.c cVar = navigationView.backOrchestrator;
                Objects.requireNonNull(cVar);
                view.post(new Runnable() { // from class: com.google.android.material.navigation.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.e();
                    }
                });
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
            NavigationView navigationView = NavigationView.this;
            if (view == navigationView) {
                navigationView.backOrchestrator.f();
                NavigationView.this.maybeClearCornerSizeAnimationForDrawerLayout();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.tmpLocation);
            boolean z10 = true;
            boolean z11 = NavigationView.this.tmpLocation[1] == 0;
            NavigationView.this.presenter.v(z11);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z11 && navigationView2.isTopInsetScrimEnabled());
            boolean z12 = NavigationView.this.getLayoutDirection() == 1;
            boolean z13 = NavigationView.this.tmpLocation[0] == 0 || NavigationView.this.tmpLocation[0] + NavigationView.this.getWidth() == 0;
            NavigationView navigationView3 = NavigationView.this;
            navigationView3.setDrawLeftInsetForeground(z13 && (!z12 ? !navigationView3.isStartInsetScrimEnabled() : !navigationView3.isEndInsetScrimEnabled()));
            Activity activityA = com.google.android.material.internal.c.a(NavigationView.this.getContext());
            if (activityA != null) {
                Rect rectA = d0.a(activityA);
                boolean z14 = rectA.height() - NavigationView.this.getHeight() == NavigationView.this.tmpLocation[1];
                boolean z15 = Color.alpha(activityA.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView4 = NavigationView.this;
                navigationView4.setDrawBottomInsetForeground(z14 && z15 && navigationView4.isBottomInsetScrimEnabled());
                boolean z16 = rectA.width() == NavigationView.this.tmpLocation[0] || rectA.width() - NavigationView.this.getWidth() == NavigationView.this.tmpLocation[0];
                NavigationView navigationView5 = NavigationView.this;
                if (!z16 || (!z12 ? !navigationView5.isEndInsetScrimEnabled() : !navigationView5.isStartInsetScrimEnabled())) {
                    z10 = false;
                }
                navigationView5.setDrawRightInsetForeground(z10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    private ColorStateList createDefaultColorStateList(int i10) {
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
        return new ColorStateList(new int[][]{iArr, CHECKED_STATE_SET, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateListA.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    private Drawable createDefaultItemBackground(o0 o0Var) {
        return createDefaultItemDrawable(o0Var, u5.c.b(getContext(), o0Var, m.f14754j8));
    }

    private Drawable createDefaultItemDrawable(o0 o0Var, ColorStateList colorStateList) {
        x5.i iVar = new x5.i(o.b(getContext(), o0Var.n(m.f14732h8, 0), o0Var.n(m.f14743i8, 0)).m());
        iVar.k0(colorStateList);
        return new InsetDrawable((Drawable) iVar, o0Var.f(m.f14787m8, 0), o0Var.f(m.f14798n8, 0), o0Var.f(m.f14776l8, 0), o0Var.f(m.f14765k8, 0));
    }

    private MenuInflater getMenuInflater() {
        if (this.menuInflater == null) {
            this.menuInflater = new androidx.appcompat.view.g(getContext());
        }
        return this.menuInflater;
    }

    private boolean hasShapeAppearance(o0 o0Var) {
        return o0Var.s(m.f14732h8) || o0Var.s(m.f14743i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeClearCornerSizeAnimationForDrawerLayout() {
        if (!this.drawerLayoutCornerSizeBackAnimationEnabled || this.drawerLayoutCornerSize == 0) {
            return;
        }
        this.drawerLayoutCornerSize = 0;
        maybeUpdateCornerSizeForDrawerLayout(getWidth(), getHeight());
    }

    private void maybeUpdateCornerSizeForDrawerLayout(int i10, int i11) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.f)) {
            if ((this.drawerLayoutCornerSize > 0 || this.drawerLayoutCornerSizeBackAnimationEnabled) && (getBackground() instanceof x5.i)) {
                boolean z10 = Gravity.getAbsoluteGravity(((DrawerLayout.f) getLayoutParams()).f3351a, getLayoutDirection()) == 3;
                x5.i iVar = (x5.i) getBackground();
                o.b bVarO = iVar.M().w().o(this.drawerLayoutCornerSize);
                if (z10) {
                    bVarO.E(0.0f);
                    bVarO.v(0.0f);
                } else {
                    bVarO.I(0.0f);
                    bVarO.z(0.0f);
                }
                o oVarM = bVarO.m();
                iVar.setShapeAppearanceModel(oVarM);
                this.shapeableDelegate.g(this, oVarM);
                this.shapeableDelegate.f(this, new RectF(0.0f, 0.0f, i10, i11));
                this.shapeableDelegate.i(this, true);
            }
        }
    }

    private Pair<DrawerLayout, DrawerLayout.f> requireDrawerLayoutParent() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.f)) {
            return new Pair<>((DrawerLayout) parent, (DrawerLayout.f) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    private void setupInsetScrimsListener() {
        this.onGlobalLayoutListener = new c();
        getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
    }

    public void addHeaderView(View view) {
        this.presenter.b(view);
    }

    @Override // t5.b
    public void cancelBackProgress() {
        requireDrawerLayoutParent();
        this.sideContainerBackHelper.f();
        maybeClearCornerSizeAnimationForDrawerLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.shapeableDelegate.e(canvas, new n5.a.InterfaceC0204a() { // from class: com.google.android.material.navigation.i
            @Override // n5.a.InterfaceC0204a
            public final void a(Canvas canvas2) {
                super/*android.view.View*/.dispatchDraw(canvas2);
            }
        });
    }

    t5.j getBackHelper() {
        return this.sideContainerBackHelper;
    }

    public MenuItem getCheckedItem() {
        return this.presenter.d();
    }

    public int getDividerInsetEnd() {
        return this.presenter.e();
    }

    public int getDividerInsetStart() {
        return this.presenter.f();
    }

    public int getHeaderCount() {
        return this.presenter.g();
    }

    public View getHeaderView(int i10) {
        return this.presenter.h(i10);
    }

    public Drawable getItemBackground() {
        return this.presenter.i();
    }

    public int getItemHorizontalPadding() {
        return this.presenter.j();
    }

    public int getItemIconPadding() {
        return this.presenter.k();
    }

    public ColorStateList getItemIconTintList() {
        return this.presenter.n();
    }

    public int getItemMaxLines() {
        return this.presenter.l();
    }

    public ColorStateList getItemTextColor() {
        return this.presenter.m();
    }

    public int getItemVerticalPadding() {
        return this.presenter.o();
    }

    public Menu getMenu() {
        return this.menu;
    }

    public int getSubheaderInsetEnd() {
        return this.presenter.q();
    }

    public int getSubheaderInsetStart() {
        return this.presenter.r();
    }

    @Override // t5.b
    public void handleBackInvoked() {
        Pair<DrawerLayout, DrawerLayout.f> pairRequireDrawerLayoutParent = requireDrawerLayoutParent();
        DrawerLayout drawerLayout = (DrawerLayout) pairRequireDrawerLayoutParent.first;
        androidx.activity.b bVarC = this.sideContainerBackHelper.c();
        if (bVarC == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.closeDrawer(this);
            return;
        }
        this.sideContainerBackHelper.h(bVarC, ((DrawerLayout.f) pairRequireDrawerLayoutParent.second).f3351a, com.google.android.material.navigation.c.b(drawerLayout, this), com.google.android.material.navigation.c.c(drawerLayout));
    }

    public View inflateHeaderView(int i10) {
        return this.presenter.t(i10);
    }

    public void inflateMenu(int i10) {
        this.presenter.Q(true);
        getMenuInflater().inflate(i10, this.menu);
        this.presenter.Q(false);
        this.presenter.updateMenuView(false);
    }

    public boolean isBottomInsetScrimEnabled() {
        return this.bottomInsetScrimEnabled;
    }

    public boolean isEndInsetScrimEnabled() {
        return this.endInsetScrimEnabled;
    }

    public boolean isStartInsetScrimEnabled() {
        return this.startInsetScrimEnabled;
    }

    public boolean isTopInsetScrimEnabled() {
        return this.topInsetScrimEnabled;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        x5.j.e(this);
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.backOrchestrator.b()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.removeDrawerListener(this.backDrawerListener);
            drawerLayout.addDrawerListener(this.backDrawerListener);
            if (drawerLayout.isDrawerOpen(this)) {
                this.backOrchestrator.e();
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).removeDrawerListener(this.backDrawerListener);
        }
        this.backOrchestrator.f();
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    protected void onInsetsChanged(x1 x1Var) {
        this.presenter.c(x1Var);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), this.maxWidth), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(this.maxWidth, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.menu.T(savedState.f10070e);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f10070e = bundle;
        this.menu.V(bundle);
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        maybeUpdateCornerSizeForDrawerLayout(i10, i11);
    }

    public void removeHeaderView(View view) {
        this.presenter.u(view);
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.bottomInsetScrimEnabled = z10;
    }

    public void setCheckedItem(int i10) {
        MenuItem menuItemFindItem = this.menu.findItem(i10);
        if (menuItemFindItem != null) {
            this.presenter.w((androidx.appcompat.view.menu.g) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i10) {
        this.presenter.x(i10);
    }

    public void setDividerInsetStart(int i10) {
        this.presenter.y(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        x5.j.d(this, f10);
    }

    public void setEndInsetScrimEnabled(boolean z10) {
        this.endInsetScrimEnabled = z10;
    }

    public void setForceCompatClippingEnabled(boolean z10) {
        this.shapeableDelegate.h(this, z10);
    }

    public void setItemBackground(Drawable drawable) {
        this.presenter.A(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        setItemBackground(getContext().getDrawable(i10));
    }

    public void setItemHorizontalPadding(int i10) {
        this.presenter.C(i10);
    }

    public void setItemHorizontalPaddingResource(int i10) {
        this.presenter.C(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconPadding(int i10) {
        this.presenter.D(i10);
    }

    public void setItemIconPaddingResource(int i10) {
        this.presenter.D(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconSize(int i10) {
        this.presenter.E(i10);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.presenter.F(colorStateList);
    }

    public void setItemMaxLines(int i10) {
        this.presenter.G(i10);
    }

    public void setItemTextAppearance(int i10) {
        this.presenter.H(i10);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.presenter.I(z10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.presenter.J(colorStateList);
    }

    public void setItemVerticalPadding(int i10) {
        this.presenter.K(i10);
    }

    public void setItemVerticalPaddingResource(int i10) {
        this.presenter.K(getResources().getDimensionPixelSize(i10));
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        r rVar = this.presenter;
        if (rVar != null) {
            rVar.L(i10);
        }
    }

    public void setStartInsetScrimEnabled(boolean z10) {
        this.startInsetScrimEnabled = z10;
    }

    public void setSubheaderInsetEnd(int i10) {
        this.presenter.N(i10);
    }

    public void setSubheaderInsetStart(int i10) {
        this.presenter.O(i10);
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.topInsetScrimEnabled = z10;
    }

    @Override // t5.b
    public void startBackProgress(androidx.activity.b bVar) {
        requireDrawerLayoutParent();
        this.sideContainerBackHelper.j(bVar);
    }

    @Override // t5.b
    public void updateBackProgress(androidx.activity.b bVar) {
        this.sideContainerBackHelper.l(bVar, ((DrawerLayout.f) requireDrawerLayoutParent().second).f3351a);
        if (this.drawerLayoutCornerSizeBackAnimationEnabled) {
            this.drawerLayoutCornerSize = l5.a.c(0, this.drawerLayoutCornerSizeBackAnimationMax, this.sideContainerBackHelper.a(bVar.a()));
            maybeUpdateCornerSizeForDrawerLayout(getWidth(), getHeight());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f10070e;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10070e = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f10070e);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.f14382j0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(Context context, AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListCreateDefaultColorStateList;
        int i11;
        int i12 = DEF_STYLE_RES;
        super(z5.a.d(context, attributeSet, i10, i12), attributeSet, i10);
        r rVar = new r();
        this.presenter = rVar;
        this.tmpLocation = new int[2];
        this.topInsetScrimEnabled = true;
        this.bottomInsetScrimEnabled = true;
        this.startInsetScrimEnabled = true;
        this.endInsetScrimEnabled = true;
        this.drawerLayoutCornerSize = 0;
        this.shapeableDelegate = s.a(this);
        this.sideContainerBackHelper = new t5.j(this);
        this.backOrchestrator = new t5.c(this);
        this.backDrawerListener = new a();
        Context context2 = getContext();
        q qVar = new q(context2);
        this.menu = qVar;
        o0 o0VarJ = z.j(context2, attributeSet, m.P7, i10, i12, new int[0]);
        int i13 = m.Q7;
        if (o0VarJ.s(i13)) {
            setBackground(o0VarJ.g(i13));
        }
        int iF = o0VarJ.f(m.W7, 0);
        this.drawerLayoutCornerSize = iF;
        this.drawerLayoutCornerSizeBackAnimationEnabled = iF == 0;
        this.drawerLayoutCornerSizeBackAnimationMax = getResources().getDimensionPixelSize(k5.e.L);
        Drawable background = getBackground();
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(background);
        if (background == null || colorStateListG != null) {
            x5.i iVar = new x5.i(o.e(context2, attributeSet, i10, i12).m());
            if (colorStateListG != null) {
                iVar.k0(colorStateListG);
            }
            iVar.Y(context2);
            setBackground(iVar);
        }
        int i14 = m.X7;
        if (o0VarJ.s(i14)) {
            setElevation(o0VarJ.f(i14, 0));
        }
        setFitsSystemWindows(o0VarJ.a(m.R7, false));
        this.maxWidth = o0VarJ.f(m.S7, 0);
        int i15 = m.f14875u8;
        ColorStateList colorStateListC = o0VarJ.s(i15) ? o0VarJ.c(i15) : null;
        int i16 = m.f14908x8;
        int iN = o0VarJ.s(i16) ? o0VarJ.n(i16, 0) : 0;
        if (iN == 0 && colorStateListC == null) {
            colorStateListC = createDefaultColorStateList(R.attr.textColorSecondary);
        }
        int i17 = m.f14697e8;
        if (o0VarJ.s(i17)) {
            colorStateListCreateDefaultColorStateList = o0VarJ.c(i17);
        } else {
            colorStateListCreateDefaultColorStateList = createDefaultColorStateList(R.attr.textColorSecondary);
        }
        int i18 = m.f14809o8;
        int iN2 = o0VarJ.s(i18) ? o0VarJ.n(i18, 0) : 0;
        boolean zA = o0VarJ.a(m.f14820p8, true);
        int i19 = m.f14685d8;
        if (o0VarJ.s(i19)) {
            setItemIconSize(o0VarJ.f(i19, 0));
        }
        int i20 = m.f14831q8;
        ColorStateList colorStateListC2 = o0VarJ.s(i20) ? o0VarJ.c(i20) : null;
        if (iN2 == 0 && colorStateListC2 == null) {
            colorStateListC2 = createDefaultColorStateList(R.attr.textColorPrimary);
        }
        Drawable drawableG = o0VarJ.g(m.f14649a8);
        if (drawableG == null && hasShapeAppearance(o0VarJ)) {
            drawableG = createDefaultItemBackground(o0VarJ);
            ColorStateList colorStateListB = u5.c.b(context2, o0VarJ, m.f14721g8);
            if (colorStateListB != null) {
                rVar.B(new RippleDrawable(v5.a.d(colorStateListB), null, createDefaultItemDrawable(o0VarJ, null)));
            }
        }
        int i21 = m.f14661b8;
        if (o0VarJ.s(i21)) {
            i11 = 0;
            setItemHorizontalPadding(o0VarJ.f(i21, 0));
        } else {
            i11 = 0;
        }
        int i22 = m.f14842r8;
        if (o0VarJ.s(i22)) {
            setItemVerticalPadding(o0VarJ.f(i22, i11));
        }
        setDividerInsetStart(o0VarJ.f(m.V7, i11));
        setDividerInsetEnd(o0VarJ.f(m.U7, i11));
        setSubheaderInsetStart(o0VarJ.f(m.f14897w8, i11));
        setSubheaderInsetEnd(o0VarJ.f(m.f14886v8, i11));
        setTopInsetScrimEnabled(o0VarJ.a(m.f14919y8, this.topInsetScrimEnabled));
        setBottomInsetScrimEnabled(o0VarJ.a(m.T7, this.bottomInsetScrimEnabled));
        setStartInsetScrimEnabled(o0VarJ.a(m.f14864t8, this.startInsetScrimEnabled));
        setEndInsetScrimEnabled(o0VarJ.a(m.Y7, this.endInsetScrimEnabled));
        int iF2 = o0VarJ.f(m.f14673c8, 0);
        setItemMaxLines(o0VarJ.k(m.f14709f8, 1));
        qVar.W(new b());
        rVar.z(1);
        rVar.initForMenu(context2, qVar);
        if (iN != 0) {
            rVar.P(iN);
        }
        rVar.M(colorStateListC);
        rVar.F(colorStateListCreateDefaultColorStateList);
        rVar.L(getOverScrollMode());
        if (iN2 != 0) {
            rVar.H(iN2);
        }
        rVar.I(zA);
        rVar.J(colorStateListC2);
        rVar.A(drawableG);
        rVar.D(iF2);
        qVar.b(rVar);
        addView((View) rVar.p(this));
        int i23 = m.f14853s8;
        if (o0VarJ.s(i23)) {
            inflateMenu(o0VarJ.n(i23, 0));
        }
        int i24 = m.Z7;
        if (o0VarJ.s(i24)) {
            inflateHeaderView(o0VarJ.n(i24, 0));
        }
        o0VarJ.x();
        setupInsetScrimsListener();
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.menu.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.presenter.w((androidx.appcompat.view.menu.g) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements androidx.appcompat.view.menu.e.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
        }
    }

    public void setNavigationItemSelectedListener(d dVar) {
    }
}
