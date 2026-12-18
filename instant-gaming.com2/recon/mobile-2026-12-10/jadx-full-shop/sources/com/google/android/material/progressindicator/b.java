package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.internal.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f10096e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10105n;

    protected b(Context context, AttributeSet attributeSet, int i10, int i11) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(k5.e.T0);
        TypedArray typedArrayI = z.i(context, attributeSet, k5.m.S, i10, i11, new int[0]);
        this.f10092a = u5.c.d(context, typedArrayI, k5.m.f14665c0, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayI.peekValue(k5.m.f14653b0);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                this.f10093b = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayI.getResources().getDisplayMetrics()), this.f10092a / 2);
                this.f10095d = false;
            } else if (i12 == 6) {
                this.f10094c = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f10095d = true;
            }
        }
        this.f10098g = typedArrayI.getInt(k5.m.Y, 0);
        this.f10099h = typedArrayI.getInt(k5.m.T, 0);
        this.f10100i = typedArrayI.getDimensionPixelSize(k5.m.W, 0);
        int iAbs = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14701f0, 0));
        this.f10101j = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14713g0, iAbs));
        this.f10102k = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14724h0, iAbs));
        this.f10103l = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14677d0, 0));
        this.f10104m = typedArrayI.getDimensionPixelSize(k5.m.f14689e0, 0);
        this.f10105n = typedArrayI.getFloat(k5.m.U, 1.0f);
        e(context, typedArrayI);
        f(context, typedArrayI);
        typedArrayI.recycle();
    }

    private void e(Context context, TypedArray typedArray) {
        int i10 = k5.m.V;
        if (!typedArray.hasValue(i10)) {
            this.f10096e = new int[]{o5.a.b(context, j.a.f13857z, -1)};
            return;
        }
        if (typedArray.peekValue(i10).type != 1) {
            this.f10096e = new int[]{typedArray.getColor(i10, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i10, -1));
        this.f10096e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void f(Context context, TypedArray typedArray) {
        int i10 = k5.m.f14641a0;
        if (typedArray.hasValue(i10)) {
            this.f10097f = typedArray.getColor(i10, -1);
            return;
        }
        this.f10097f = this.f10096e[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f10 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f10097f = o5.a.a(this.f10097f, (int) (f10 * 255.0f));
    }

    public int a() {
        return this.f10095d ? (int) (this.f10092a * this.f10094c) : this.f10093b;
    }

    public boolean b(boolean z10) {
        if (this.f10103l <= 0) {
            return false;
        }
        if (z10 || this.f10102k <= 0) {
            return z10 && this.f10101j > 0;
        }
        return true;
    }

    public boolean c() {
        return this.f10099h != 0;
    }

    public boolean d() {
        return this.f10098g != 0;
    }

    public boolean g() {
        return this.f10095d && this.f10094c == 0.5f;
    }

    void h() {
        if (this.f10100i < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
