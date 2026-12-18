package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f9656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f9657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f9658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f9659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x5.o f9661f;

    private a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, x5.o oVar, Rect rect) {
        p0.g.d(rect.left);
        p0.g.d(rect.top);
        p0.g.d(rect.right);
        p0.g.d(rect.bottom);
        this.f9656a = rect;
        this.f9657b = colorStateList2;
        this.f9658c = colorStateList;
        this.f9659d = colorStateList3;
        this.f9660e = i10;
        this.f9661f = oVar;
    }

    static a a(Context context, int i10) {
        p0.g.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, k5.m.f14822r5);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(k5.m.f14833s5, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(k5.m.f14855u5, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(k5.m.f14844t5, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(k5.m.f14866v5, 0));
        ColorStateList colorStateListA = u5.c.a(context, typedArrayObtainStyledAttributes, k5.m.f14877w5);
        ColorStateList colorStateListA2 = u5.c.a(context, typedArrayObtainStyledAttributes, k5.m.B5);
        ColorStateList colorStateListA3 = u5.c.a(context, typedArrayObtainStyledAttributes, k5.m.f14910z5);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(k5.m.A5, 0);
        x5.o oVarM = x5.o.b(context, typedArrayObtainStyledAttributes.getResourceId(k5.m.f14888x5, 0), typedArrayObtainStyledAttributes.getResourceId(k5.m.f14899y5, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new a(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, oVarM, rect);
    }

    int b() {
        return this.f9656a.bottom;
    }

    int c() {
        return this.f9656a.top;
    }

    void d(TextView textView) {
        e(textView, null, null);
    }

    void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        x5.i iVar = new x5.i();
        x5.i iVar2 = new x5.i();
        iVar.setShapeAppearanceModel(this.f9661f);
        iVar2.setShapeAppearanceModel(this.f9661f);
        if (colorStateList == null) {
            colorStateList = this.f9658c;
        }
        iVar.k0(colorStateList);
        iVar.v0(this.f9660e, this.f9659d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f9657b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f9657b.withAlpha(30), iVar, iVar2);
        Rect rect = this.f9656a;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
