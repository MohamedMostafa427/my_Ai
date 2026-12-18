package com.google.android.material.loadingindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.z;
import k5.e;
import k5.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f10038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f10041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f10042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f10043f;

    public d(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, LoadingIndicator.DEF_STYLE_RES);
    }

    private void a(Context context, TypedArray typedArray) {
        int i10 = m.f14700g4;
        if (!typedArray.hasValue(i10)) {
            this.f10042e = new int[]{o5.a.b(context, j.a.f13840z, -1)};
            return;
        }
        if (typedArray.peekValue(i10).type != 1) {
            this.f10042e = new int[]{typedArray.getColor(i10, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i10, -1));
        this.f10042e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    public d(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f10038a = false;
        this.f10042e = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(e.J);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(e.I);
        TypedArray typedArrayI = z.i(context, attributeSet, m.f14652c4, i10, i11, new int[0]);
        this.f10039b = typedArrayI.getDimensionPixelSize(m.f14711h4, dimensionPixelSize);
        this.f10040c = typedArrayI.getDimensionPixelSize(m.f14688f4, dimensionPixelSize2);
        this.f10041d = typedArrayI.getDimensionPixelSize(m.f14676e4, dimensionPixelSize2);
        a(context, typedArrayI);
        this.f10043f = typedArrayI.getColor(m.f14664d4, 0);
        typedArrayI.recycle();
    }
}
