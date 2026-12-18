package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.internal.MaterialCheckable;
import com.google.android.material.internal.z;
import com.google.android.material.navigation.NavigationBarView;
import java.util.List;
import k5.k;
import k5.l;
import k5.m;
import l5.h;
import q0.y0;
import r0.s;
import u5.d;
import u5.f;
import x5.j;
import x5.o;
import x5.r;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.b.a, r, MaterialCheckable<Chip> {
    private static final String BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.Button";
    private static final int CHIP_BODY_VIRTUAL_ID = 0;
    private static final int CLOSE_ICON_VIRTUAL_ID = 1;
    private static final String GENERIC_VIEW_ACCESSIBILITY_CLASS_NAME = "android.view.View";
    private static final String NAMESPACE_ANDROID = "http://schemas.android.com/apk/res/android";
    private static final String RADIO_BUTTON_ACCESSIBILITY_CLASS_NAME = "android.widget.RadioButton";
    private static final String TAG = "Chip";
    private CharSequence accessibilityClassName;
    private com.google.android.material.chip.b chipDrawable;
    private boolean closeIconFocused;
    private boolean closeIconHovered;
    private boolean closeIconPressed;
    private boolean deferredCheckedValue;
    private boolean ensureMinTouchTargetSize;
    private final f fontCallback;
    private InsetDrawable insetBackgroundDrawable;
    private int lastLayoutDirection;
    private int minTouchTargetSize;
    private CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
    private MaterialCheckable.a onCheckedChangeListenerInternal;
    private View.OnClickListener onCloseIconClickListener;
    private final Rect rect;
    private final RectF rectF;
    private RippleDrawable ripple;
    private final c touchHelper;
    private boolean touchHelperEnabled;
    private static final int DEF_STYLE_RES = l.G;
    private static final Rect EMPTY_BOUNDS = new Rect();
    private static final int[] SELECTED_STATE = {R.attr.state_selected};
    private static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.chipDrawable != null) {
                Chip.this.chipDrawable.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class c extends b1.a {
        c(Chip chip) {
            super(chip);
        }

        @Override // b1.a
        protected int B(float f10, float f11) {
            return (Chip.this.hasCloseIcon() && Chip.this.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
        }

        @Override // b1.a
        protected void C(List list) {
            list.add(0);
            if (Chip.this.hasCloseIcon() && Chip.this.isCloseIconVisible() && Chip.this.onCloseIconClickListener != null) {
                list.add(1);
            }
        }

        @Override // b1.a
        protected boolean L(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.performCloseIconClick();
            }
            return false;
        }

        @Override // b1.a
        protected void O(s sVar) {
            sVar.g0(Chip.this.isCheckable());
            sVar.j0(Chip.this.isClickable());
            sVar.i0(Chip.this.getAccessibilityClassName());
            sVar.L0(Chip.this.getText());
        }

        @Override // b1.a
        protected void P(int i10, s sVar) {
            if (i10 != 1) {
                sVar.m0("");
                sVar.d0(Chip.EMPTY_BOUNDS);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                sVar.m0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                sVar.m0(Chip.this.getContext().getString(k.f14608u, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            sVar.d0(Chip.this.getCloseIconTouchBoundsInt());
            sVar.b(s.a.f17071i);
            sVar.o0(Chip.this.isEnabled());
            sVar.i0(Button.class.getName());
        }

        @Override // b1.a
        protected void Q(int i10, boolean z10) {
            if (i10 == 1) {
                Chip.this.closeIconFocused = z10;
            }
            if (Chip.this.chipDrawable.T1(Chip.this.closeIconFocused)) {
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(Chip chip, CompoundButton compoundButton, boolean z10) {
        MaterialCheckable.a aVar = chip.onCheckedChangeListenerInternal;
        if (aVar != null) {
            aVar.a(chip, z10);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    private void applyChipDrawable(com.google.android.material.chip.b bVar) {
        bVar.M2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    private int[] createCloseIconDrawableState() {
        ?? IsEnabled = isEnabled();
        int i10 = IsEnabled;
        if (this.closeIconFocused) {
            i10 = IsEnabled + 1;
        }
        int i11 = i10;
        if (this.closeIconHovered) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (this.closeIconPressed) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (isChecked()) {
            i13 = i12 + 1;
        }
        int[] iArr = new int[i13];
        int i14 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i14 = 1;
        }
        if (this.closeIconFocused) {
            iArr[i14] = 16842908;
            i14++;
        }
        if (this.closeIconHovered) {
            iArr[i14] = 16843623;
            i14++;
        }
        if (this.closeIconPressed) {
            iArr[i14] = 16842919;
            i14++;
        }
        if (isChecked()) {
            iArr[i14] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.rectF.setEmpty();
        if (hasCloseIcon() && this.onCloseIconClickListener != null) {
            this.chipDrawable.s1(this.rectF);
        }
        return this.rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.rect.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.rect;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.C1();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasCloseIcon() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        return (bVar == null || bVar.l1() == null) ? false : true;
    }

    private void initMinTouchTarget(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayI = z.i(context, attributeSet, m.f14690e1, i10, DEF_STYLE_RES, new int[0]);
        this.ensureMinTouchTargetSize = typedArrayI.getBoolean(m.K1, false);
        this.minTouchTargetSize = (int) Math.ceil(typedArrayI.getDimension(m.f14912y1, u5.b.e(context)));
        typedArrayI.recycle();
    }

    private void initOutlineProvider() {
        setOutlineProvider(new b());
    }

    private void insetChipBackgroundDrawable(int i10, int i11, int i12, int i13) {
        this.insetBackgroundDrawable = new InsetDrawable((Drawable) this.chipDrawable, i10, i11, i12, i13);
    }

    private void removeBackgroundInset() {
        if (this.insetBackgroundDrawable != null) {
            this.insetBackgroundDrawable = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            updateBackgroundDrawable();
        }
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.closeIconHovered != z10) {
            this.closeIconHovered = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.closeIconPressed != z10) {
            this.closeIconPressed = z10;
            refreshDrawableState();
        }
    }

    private void unapplyChipDrawable(com.google.android.material.chip.b bVar) {
        if (bVar != null) {
            bVar.M2(null);
        }
    }

    private void updateAccessibilityDelegate() {
        if (hasCloseIcon() && isCloseIconVisible() && this.onCloseIconClickListener != null) {
            y0.j0(this, this.touchHelper);
            this.touchHelperEnabled = true;
        } else {
            y0.j0(this, null);
            this.touchHelperEnabled = false;
        }
    }

    private void updateBackgroundDrawable() {
        updateFrameworkRippleBackground();
    }

    private void updateFrameworkRippleBackground() {
        this.ripple = new RippleDrawable(v5.a.d(this.chipDrawable.z1()), getBackgroundDrawable(), null);
        this.chipDrawable.i3(false);
        setBackground(this.ripple);
        updatePaddingInternal();
    }

    private void updatePaddingInternal() {
        com.google.android.material.chip.b bVar;
        if (TextUtils.isEmpty(getText()) || (bVar = this.chipDrawable) == null) {
            return;
        }
        int iD1 = (int) (bVar.d1() + this.chipDrawable.D1() + this.chipDrawable.K0());
        int iI1 = (int) (this.chipDrawable.i1() + this.chipDrawable.E1() + this.chipDrawable.G0());
        if (this.insetBackgroundDrawable != null) {
            Rect rect = new Rect();
            this.insetBackgroundDrawable.getPadding(rect);
            iI1 += rect.left;
            iD1 += rect.right;
        }
        setPaddingRelative(iI1, getPaddingTop(), iD1, getPaddingBottom());
    }

    private void updateTextPaintDrawState() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.p(getContext(), paint, this.fontCallback);
        }
    }

    private void validateAttributes(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        attributeSet.getAttributeValue(NAMESPACE_ANDROID, "background");
        if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue(NAMESPACE_ANDROID, "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue(NAMESPACE_ANDROID, "singleLine", true) || attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "lines", 1) != 1 || attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "minLines", 1) != 1 || attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        attributeSet.getAttributeIntValue(NAMESPACE_ANDROID, "gravity", NavigationBarView.ITEM_GRAVITY_START_CENTER);
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.touchHelperEnabled) {
            return this.touchHelper.v(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.touchHelperEnabled) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.touchHelper.w(keyEvent) || this.touchHelper.A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if ((bVar == null || !bVar.L1()) ? false : this.chipDrawable.I2(createCloseIconDrawableState())) {
            invalidate();
        }
    }

    public boolean ensureAccessibleTouchTarget(int i10) {
        this.minTouchTargetSize = i10;
        if (!shouldEnsureMinTouchTargetSize()) {
            if (this.insetBackgroundDrawable != null) {
                removeBackgroundInset();
            } else {
                updateBackgroundDrawable();
            }
            return false;
        }
        int iMax = Math.max(0, i10 - this.chipDrawable.getIntrinsicHeight());
        int iMax2 = Math.max(0, i10 - this.chipDrawable.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.insetBackgroundDrawable != null) {
                removeBackgroundInset();
            } else {
                updateBackgroundDrawable();
            }
            return false;
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.insetBackgroundDrawable != null) {
            Rect rect = new Rect();
            this.insetBackgroundDrawable.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                updateBackgroundDrawable();
                return true;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        insetChipBackgroundDrawable(i11, i12, i11, i12);
        updateBackgroundDrawable();
        return true;
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.accessibilityClassName)) {
            return this.accessibilityClassName;
        }
        if (!isCheckable()) {
            return isClickable() ? BUTTON_ACCESSIBILITY_CLASS_NAME : GENERIC_VIEW_ACCESSIBILITY_CLASS_NAME;
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).isSingleSelection()) ? RADIO_BUTTON_ACCESSIBILITY_CLASS_NAME : BUTTON_ACCESSIBILITY_CLASS_NAME;
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.insetBackgroundDrawable;
        return insetDrawable == null ? this.chipDrawable : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.Z0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.a1();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.b1();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return Math.max(0.0f, bVar.c1());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.chipDrawable;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.d1();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.e1();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.f1();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.g1();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.h1();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.i1();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.j1();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.k1();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.l1();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.m1();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.n1();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.o1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.p1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.r1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.v1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.touchHelperEnabled && (this.touchHelper.A() == 1 || this.touchHelper.x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public h getHideMotionSpec() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.w1();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.x1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.y1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.z1();
        }
        return null;
    }

    public o getShapeAppearanceModel() {
        return this.chipDrawable.M();
    }

    public h getShowMotionSpec() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.A1();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.D1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            return bVar.E1();
        }
        return 0.0f;
    }

    public boolean isCheckable() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        return bVar != null && bVar.I1();
    }

    @Deprecated
    public boolean isCheckedIconEnabled() {
        return isCheckedIconVisible();
    }

    public boolean isCheckedIconVisible() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        return bVar != null && bVar.J1();
    }

    @Deprecated
    public boolean isChipIconEnabled() {
        return isChipIconVisible();
    }

    public boolean isChipIconVisible() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        return bVar != null && bVar.K1();
    }

    @Deprecated
    public boolean isCloseIconEnabled() {
        return isCloseIconVisible();
    }

    public boolean isCloseIconVisible() {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        return bVar != null && bVar.M1();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.f(this, this.chipDrawable);
    }

    @Override // com.google.android.material.chip.b.a
    public void onChipDrawableSizeChange() {
        ensureAccessibleTouchTarget(this.minTouchTargetSize);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, SELECTED_STATE);
        }
        if (isCheckable()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, CHECKABLE_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.touchHelperEnabled) {
            this.touchHelper.K(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            s.P0(accessibilityNodeInfo).l0(s.f.a(chipGroup.getRowIndex(this), 1, chipGroup.isSingleLine() ? chipGroup.getIndexOfChip(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.lastLayoutDirection != i10) {
            this.lastLayoutDirection = i10;
            updatePaddingInternal();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.closeIconPressed) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.closeIconPressed) {
                    performCloseIconClick();
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public boolean performCloseIconClick() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.onCloseIconClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.touchHelperEnabled) {
            this.touchHelper.W(1, 1);
        }
        return z10;
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.accessibilityClassName = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.ripple) {
            super.setBackground(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.ripple) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setCheckable(boolean z10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.U1(z10);
        }
    }

    public void setCheckableResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.V1(i10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar == null) {
            this.deferredCheckedValue = z10;
        } else if (bVar.I1()) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.W1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.X1(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.Y1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.Z1(i10);
        }
    }

    public void setCheckedIconVisible(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.a2(i10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.c2(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.d2(i10);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.e2(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.f2(i10);
        }
    }

    public void setChipDrawable(com.google.android.material.chip.b bVar) {
        com.google.android.material.chip.b bVar2 = this.chipDrawable;
        if (bVar2 != bVar) {
            unapplyChipDrawable(bVar2);
            this.chipDrawable = bVar;
            bVar.X2(false);
            applyChipDrawable(this.chipDrawable);
            ensureAccessibleTouchTarget(this.minTouchTargetSize);
        }
    }

    public void setChipEndPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.g2(f10);
        }
    }

    public void setChipEndPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.h2(i10);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.i2(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.j2(i10);
        }
    }

    public void setChipIconSize(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.k2(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.l2(i10);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.m2(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.n2(i10);
        }
    }

    public void setChipIconVisible(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.o2(i10);
        }
    }

    public void setChipMinHeight(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.q2(f10);
        }
    }

    public void setChipMinHeightResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.r2(i10);
        }
    }

    public void setChipStartPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.s2(f10);
        }
    }

    public void setChipStartPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.t2(i10);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.u2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.v2(i10);
        }
    }

    public void setChipStrokeWidth(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.w2(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.x2(i10);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.z2(drawable);
        }
        updateAccessibilityDelegate();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.A2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.B2(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.C2(i10);
        }
    }

    public void setCloseIconResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.D2(i10);
        }
        updateAccessibilityDelegate();
    }

    public void setCloseIconSize(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.E2(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.F2(i10);
        }
    }

    public void setCloseIconStartPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.G2(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.H2(i10);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.J2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.K2(i10);
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.j0(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.chipDrawable == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.N2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.ensureMinTouchTargetSize = z10;
        ensureAccessibleTouchTarget(this.minTouchTargetSize);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            return;
        }
        super.setGravity(i10);
    }

    public void setHideMotionSpec(h hVar) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.O2(hVar);
        }
    }

    public void setHideMotionSpecResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.P2(i10);
        }
    }

    public void setIconEndPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.Q2(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.R2(i10);
        }
    }

    public void setIconStartPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.S2(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.T2(i10);
        }
    }

    @Override // com.google.android.material.internal.MaterialCheckable
    public void setInternalOnCheckedChangeListener(MaterialCheckable.a aVar) {
        this.onCheckedChangeListenerInternal = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.chipDrawable == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.U2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.onCheckedChangeListener = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.onCloseIconClickListener = onClickListener;
        updateAccessibilityDelegate();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.V2(colorStateList);
        }
        if (this.chipDrawable.G1()) {
            return;
        }
        updateFrameworkRippleBackground();
    }

    public void setRippleColorResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.W2(i10);
            if (this.chipDrawable.G1()) {
                return;
            }
            updateFrameworkRippleBackground();
        }
    }

    @Override // x5.r
    public void setShapeAppearanceModel(o oVar) {
        this.chipDrawable.setShapeAppearanceModel(oVar);
    }

    public void setShowMotionSpec(h hVar) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.Y2(hVar);
        }
    }

    public void setShowMotionSpecResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.Z2(i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(bVar.j3() ? null : charSequence, bufferType);
        com.google.android.material.chip.b bVar2 = this.chipDrawable;
        if (bVar2 != null) {
            bVar2.a3(charSequence);
        }
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.b3(dVar);
        }
        updateTextPaintDrawState();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.d3(f10);
        }
    }

    public void setTextEndPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.e3(i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.f3(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        updateTextPaintDrawState();
    }

    public void setTextStartPadding(float f10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.g3(f10);
        }
    }

    public void setTextStartPaddingResource(int i10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.h3(i10);
        }
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return this.ensureMinTouchTargetSize;
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.f14377h);
    }

    public void setCloseIconVisible(boolean z10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.L2(z10);
        }
        updateAccessibilityDelegate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int i11 = DEF_STYLE_RES;
        super(z5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.rect = new Rect();
        this.rectF = new RectF();
        this.fontCallback = new a();
        Context context2 = getContext();
        validateAttributes(attributeSet);
        com.google.android.material.chip.b bVarP0 = com.google.android.material.chip.b.P0(context2, attributeSet, i10, i11);
        initMinTouchTarget(context2, attributeSet, i10);
        setChipDrawable(bVarP0);
        bVarP0.j0(getElevation());
        TypedArray typedArrayI = z.i(context2, attributeSet, m.f14690e1, i10, i11, new int[0]);
        boolean zHasValue = typedArrayI.hasValue(m.P1);
        typedArrayI.recycle();
        this.touchHelper = new c(this);
        updateAccessibilityDelegate();
        if (!zHasValue) {
            initOutlineProvider();
        }
        setChecked(this.deferredCheckedValue);
        setText(bVarP0.B1());
        setEllipsize(bVarP0.v1());
        updateTextPaintDrawState();
        if (!this.chipDrawable.j3()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(NavigationBarView.ITEM_GRAVITY_START_CENTER);
        updatePaddingInternal();
        if (shouldEnsureMinTouchTargetSize()) {
            setMinHeight(this.minTouchTargetSize);
        }
        this.lastLayoutDirection = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.google.android.material.chip.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip.a(this.f9537a, compoundButton, z10);
            }
        });
    }

    public void setCheckedIconVisible(boolean z10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.b2(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.p2(z10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.c3(i10);
        }
        updateTextPaintDrawState();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.b bVar = this.chipDrawable;
        if (bVar != null) {
            bVar.c3(i10);
        }
        updateTextPaintDrawState();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends f {
        a() {
        }

        @Override // u5.f
        public void b(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            chip.setText(chip.chipDrawable.j3() ? Chip.this.chipDrawable.B1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // u5.f
        public void a(int i10) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }
}
