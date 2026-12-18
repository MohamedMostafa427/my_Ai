package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.internal.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f10235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10236r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f10237s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10238t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f10239u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10240v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10241w;

    public q(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k5.c.A);
    }

    @Override // com.google.android.material.progressindicator.b
    public boolean g() {
        return super.g() && i() == a();
    }

    @Override // com.google.android.material.progressindicator.b
    void h() {
        super.h();
        if (this.f10236r < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f10233o == 0) {
            if ((a() > 0 || (this.f10241w && i() > 0)) && this.f10100i == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.f10096e.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public int i() {
        if (this.f10241w) {
            return this.f10240v ? (int) (this.f10092a * this.f10239u) : this.f10238t;
        }
        return a();
    }

    public q(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, LinearProgressIndicator.DEF_STYLE_RES);
    }

    public q(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayI = z.i(context, attributeSet, k5.m.W3, k5.c.A, LinearProgressIndicator.DEF_STYLE_RES, new int[0]);
        this.f10233o = typedArrayI.getInt(k5.m.X3, 1);
        this.f10234p = typedArrayI.getInt(k5.m.Y3, 0);
        this.f10236r = Math.min(typedArrayI.getDimensionPixelSize(k5.m.f14657b4, 0), this.f10092a);
        int i12 = k5.m.f14645a4;
        if (typedArrayI.hasValue(i12)) {
            this.f10237s = Integer.valueOf(typedArrayI.getDimensionPixelSize(i12, 0));
        }
        TypedValue typedValuePeekValue = typedArrayI.peekValue(k5.m.Z3);
        if (typedValuePeekValue != null) {
            int i13 = typedValuePeekValue.type;
            if (i13 == 5) {
                this.f10238t = Math.min(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayI.getResources().getDisplayMetrics()), this.f10092a / 2);
                this.f10240v = false;
                this.f10241w = true;
            } else if (i13 == 6) {
                this.f10239u = Math.min(typedValuePeekValue.getFraction(1.0f, 1.0f), 0.5f);
                this.f10240v = true;
                this.f10241w = true;
            }
        }
        typedArrayI.recycle();
        h();
        this.f10235q = this.f10234p == 1;
    }
}
