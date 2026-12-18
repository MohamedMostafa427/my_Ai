package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10135p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10136q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10137r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10138s;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.f14362i);
    }

    public f(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, CircularProgressIndicator.DEF_STYLE_RES);
    }

    public f(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(k5.e.S0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(k5.e.R0);
        TypedArray typedArrayI = z.i(context, attributeSet, k5.m.f14638b2, i10, i11, new int[0]);
        this.f10134o = typedArrayI.getInt(k5.m.f14650c2, 0);
        this.f10135p = Math.max(u5.c.d(context, typedArrayI, k5.m.f14698g2, dimensionPixelSize), this.f10078a * 2);
        this.f10136q = u5.c.d(context, typedArrayI, k5.m.f14686f2, dimensionPixelSize2);
        this.f10137r = typedArrayI.getInt(k5.m.f14674e2, 0);
        this.f10138s = typedArrayI.getBoolean(k5.m.f14662d2, true);
        typedArrayI.recycle();
        h();
    }
}
