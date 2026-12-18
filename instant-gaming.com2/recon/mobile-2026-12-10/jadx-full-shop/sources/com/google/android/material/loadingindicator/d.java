package com.google.android.material.loadingindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.z;
import k5.e;
import k5.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f10052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f10055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f10056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f10057f;

    public d(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, LoadingIndicator.DEF_STYLE_RES);
    }

    private void a(Context context, TypedArray typedArray) {
        int i10 = m.f14717g4;
        if (!typedArray.hasValue(i10)) {
            this.f10056e = new int[]{o5.a.b(context, j.a.f13857z, -1)};
            return;
        }
        if (typedArray.peekValue(i10).type != 1) {
            this.f10056e = new int[]{typedArray.getColor(i10, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i10, -1));
        this.f10056e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    public d(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f10052a = false;
        this.f10056e = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(e.J);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(e.I);
        TypedArray typedArrayI = z.i(context, attributeSet, m.f14669c4, i10, i11, new int[0]);
        this.f10053b = typedArrayI.getDimensionPixelSize(m.f14728h4, dimensionPixelSize);
        this.f10054c = typedArrayI.getDimensionPixelSize(m.f14705f4, dimensionPixelSize2);
        this.f10055d = typedArrayI.getDimensionPixelSize(m.f14693e4, dimensionPixelSize2);
        a(context, typedArrayI);
        this.f10057f = typedArrayI.getColor(m.f14681d4, 0);
        typedArrayI.recycle();
    }
}
