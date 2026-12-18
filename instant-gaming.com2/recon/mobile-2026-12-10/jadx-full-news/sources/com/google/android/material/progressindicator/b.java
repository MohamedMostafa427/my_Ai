package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.internal.z;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f10082e = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10089l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10090m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10091n;

    protected b(Context context, AttributeSet attributeSet, int i10, int i11) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(k5.e.T0);
        TypedArray typedArrayI = z.i(context, attributeSet, k5.m.S, i10, i11, new int[0]);
        this.f10078a = u5.c.d(context, typedArrayI, k5.m.f14648c0, dimensionPixelSize);
        TypedValue typedValuePeekValue = typedArrayI.peekValue(k5.m.f14636b0);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                this.f10079b = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayI.getResources().getDisplayMetrics()), this.f10078a / 2);
                this.f10081d = false;
            } else if (i12 == 6) {
                this.f10080c = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f10081d = true;
            }
        }
        this.f10084g = typedArrayI.getInt(k5.m.Y, 0);
        this.f10085h = typedArrayI.getInt(k5.m.T, 0);
        this.f10086i = typedArrayI.getDimensionPixelSize(k5.m.W, 0);
        int iAbs = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14684f0, 0));
        this.f10087j = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14696g0, iAbs));
        this.f10088k = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14707h0, iAbs));
        this.f10089l = Math.abs(typedArrayI.getDimensionPixelSize(k5.m.f14660d0, 0));
        this.f10090m = typedArrayI.getDimensionPixelSize(k5.m.f14672e0, 0);
        this.f10091n = typedArrayI.getFloat(k5.m.U, 1.0f);
        e(context, typedArrayI);
        f(context, typedArrayI);
        typedArrayI.recycle();
    }

    private void e(Context context, TypedArray typedArray) {
        int i10 = k5.m.V;
        if (!typedArray.hasValue(i10)) {
            this.f10082e = new int[]{o5.a.b(context, j.a.f13840z, -1)};
            return;
        }
        if (typedArray.peekValue(i10).type != 1) {
            this.f10082e = new int[]{typedArray.getColor(i10, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i10, -1));
        this.f10082e = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    private void f(Context context, TypedArray typedArray) {
        int i10 = k5.m.f14624a0;
        if (typedArray.hasValue(i10)) {
            this.f10083f = typedArray.getColor(i10, -1);
            return;
        }
        this.f10083f = this.f10082e[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f10 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f10083f = o5.a.a(this.f10083f, (int) (f10 * 255.0f));
    }

    public int a() {
        return this.f10081d ? (int) (this.f10078a * this.f10080c) : this.f10079b;
    }

    public boolean b(boolean z10) {
        if (this.f10089l <= 0) {
            return false;
        }
        if (z10 || this.f10088k <= 0) {
            return z10 && this.f10087j > 0;
        }
        return true;
    }

    public boolean c() {
        return this.f10085h != 0;
    }

    public boolean d() {
        return this.f10084g != 0;
    }

    public boolean g() {
        return this.f10081d && this.f10080c == 0.5f;
    }

    void h() {
        if (this.f10086i < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
