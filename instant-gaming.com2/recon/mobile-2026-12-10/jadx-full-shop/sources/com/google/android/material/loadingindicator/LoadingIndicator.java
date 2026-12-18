package com.google.android.material.loadingindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import java.util.Arrays;
import k5.l;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class LoadingIndicator extends View implements Drawable.Callback {
    static final int DEF_STYLE_RES = l.f14635v;
    private final b drawable;
    private final d specs;

    public LoadingIndicator(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    public int getContainerColor() {
        return this.specs.f10057f;
    }

    public int getContainerHeight() {
        return this.specs.f10055d;
    }

    public int getContainerWidth() {
        return this.specs.f10054c;
    }

    public b getDrawable() {
        return this.drawable;
    }

    public int[] getIndicatorColor() {
        return this.specs.f10056e;
    }

    public int getIndicatorSize() {
        return this.specs.f10053b;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    boolean isEffectivelyVisible() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iSave = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        this.drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        c cVarC = this.drawable.c();
        int iE = cVarC.e() + getPaddingLeft() + getPaddingRight();
        int iD = cVarC.d() + getPaddingTop() + getPaddingBottom();
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(size, iE), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(iE, 1073741824);
        }
        if (mode2 == Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(size2, iD), 1073741824);
        } else if (mode2 == 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(iD, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.drawable.setBounds(0, 0, i10, i11);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        this.drawable.f(visibleToUser(), false, i10 == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.drawable.f(visibleToUser(), false, i10 == 0);
    }

    public void setAnimatorDurationScaleProvider(com.google.android.material.progressindicator.a aVar) {
        this.drawable.f10036a = aVar;
    }

    public void setContainerColor(int i10) {
        d dVar = this.specs;
        if (dVar.f10057f != i10) {
            dVar.f10057f = i10;
            invalidate();
        }
    }

    public void setContainerHeight(int i10) {
        d dVar = this.specs;
        if (dVar.f10055d != i10) {
            dVar.f10055d = i10;
            requestLayout();
            invalidate();
        }
    }

    public void setContainerWidth(int i10) {
        d dVar = this.specs;
        if (dVar.f10054c != i10) {
            dVar.f10054c = i10;
            requestLayout();
            invalidate();
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{o5.a.b(getContext(), j.a.f13857z, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.specs.f10056e = iArr;
        this.drawable.b().h();
        invalidate();
    }

    public void setIndicatorSize(int i10) {
        d dVar = this.specs;
        if (dVar.f10053b != i10) {
            dVar.f10053b = i10;
            requestLayout();
            invalidate();
        }
    }

    boolean visibleToUser() {
        return isAttachedToWindow() && getWindowVisibility() == 0 && isEffectivelyVisible();
    }

    public LoadingIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.B);
    }

    public LoadingIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(z5.a.d(context, attributeSet, i10, DEF_STYLE_RES), attributeSet, i10);
        Context context2 = getContext();
        b bVarA = b.a(context2, new d(context2, attributeSet, i10));
        this.drawable = bVarA;
        bVarA.setCallback(this);
        this.specs = bVarA.c().f10046a;
        setAnimatorDurationScaleProvider(new com.google.android.material.progressindicator.a());
    }
}
