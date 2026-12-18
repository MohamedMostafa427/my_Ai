package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.z;
import d0.a;
import k5.c;
import k5.e;
import k5.l;
import k5.m;
import x5.i;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class MaterialDivider extends View {
    private static final int DEF_STYLE_RES = l.P;
    private int color;
    private final i dividerDrawable;
    private int insetEnd;
    private int insetStart;
    private int thickness;

    public MaterialDivider(Context context) {
        this(context, null);
    }

    public int getDividerColor() {
        return this.color;
    }

    public int getDividerInsetEnd() {
        return this.insetEnd;
    }

    public int getDividerInsetStart() {
        return this.insetStart;
    }

    public int getDividerThickness() {
        return this.thickness;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i10;
        super.onDraw(canvas);
        boolean z10 = getLayoutDirection() == 1;
        int i11 = z10 ? this.insetEnd : this.insetStart;
        if (z10) {
            width = getWidth();
            i10 = this.insetStart;
        } else {
            width = getWidth();
            i10 = this.insetEnd;
        }
        this.dividerDrawable.setBounds(i11, 0, width - i10, getBottom() - getTop());
        this.dividerDrawable.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i12 = this.thickness;
            if (i12 > 0 && measuredHeight != i12) {
                measuredHeight = i12;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i10) {
        if (this.color != i10) {
            this.color = i10;
            this.dividerDrawable.k0(ColorStateList.valueOf(i10));
            invalidate();
        }
    }

    public void setDividerColorResource(int i10) {
        setDividerColor(a.d(getContext(), i10));
    }

    public void setDividerInsetEnd(int i10) {
        this.insetEnd = i10;
    }

    public void setDividerInsetEndResource(int i10) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerInsetStart(int i10) {
        this.insetStart = i10;
    }

    public void setDividerInsetStartResource(int i10) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerThickness(int i10) {
        if (this.thickness != i10) {
            this.thickness = i10;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i10) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i10));
    }

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(Context context, AttributeSet attributeSet, int i10) {
        int i11 = DEF_STYLE_RES;
        super(z5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.dividerDrawable = new i();
        TypedArray typedArrayI = z.i(context2, attributeSet, m.Z5, i10, i11, new int[0]);
        this.thickness = typedArrayI.getDimensionPixelSize(m.f14666d6, getResources().getDimensionPixelSize(e.f14417b0));
        this.insetStart = typedArrayI.getDimensionPixelOffset(m.f14654c6, 0);
        this.insetEnd = typedArrayI.getDimensionPixelOffset(m.f14642b6, 0);
        setDividerColor(u5.c.a(context2, typedArrayI, m.f14630a6).getDefaultColor());
        typedArrayI.recycle();
    }
}
