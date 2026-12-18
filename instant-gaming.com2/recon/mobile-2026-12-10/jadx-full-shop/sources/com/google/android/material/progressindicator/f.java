package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10152s;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.f14379i);
    }

    public f(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, CircularProgressIndicator.DEF_STYLE_RES);
    }

    public f(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(k5.e.S0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(k5.e.R0);
        TypedArray typedArrayI = z.i(context, attributeSet, k5.m.f14655b2, i10, i11, new int[0]);
        this.f10148o = typedArrayI.getInt(k5.m.f14667c2, 0);
        this.f10149p = Math.max(u5.c.d(context, typedArrayI, k5.m.f14715g2, dimensionPixelSize), this.f10092a * 2);
        this.f10150q = u5.c.d(context, typedArrayI, k5.m.f14703f2, dimensionPixelSize2);
        this.f10151r = typedArrayI.getInt(k5.m.f14691e2, 0);
        this.f10152s = typedArrayI.getBoolean(k5.m.f14679d2, true);
        typedArrayI.recycle();
        h();
    }
}
