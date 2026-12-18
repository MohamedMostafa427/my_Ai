package com.google.android.material.carousel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f9480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f9481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f9482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f9483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f9484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f9485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f9486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f9487h;

    public a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f9480a = i10;
        this.f9481b = j0.a.a(f10, f11, f12);
        this.f9482c = i11;
        this.f9484e = f13;
        this.f9483d = i12;
        this.f9485f = f14;
        this.f9486g = i13;
        d(f15, f11, f12, f14);
        this.f9487h = b(f14);
    }

    private float a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    private float b(float f10) {
        if (g()) {
            return Math.abs(f10 - this.f9485f) * this.f9480a;
        }
        return Float.MAX_VALUE;
    }

    public static a c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    a aVar2 = new a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f9487h < aVar.f9487h) {
                        if (aVar2.f9487h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return aVar;
    }

    private void d(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f();
        int i10 = this.f9482c;
        if (i10 > 0 && f14 > 0.0f) {
            float f15 = this.f9481b;
            this.f9481b = f15 + Math.min(f14 / i10, f12 - f15);
        } else if (i10 > 0 && f14 < 0.0f) {
            float f16 = this.f9481b;
            this.f9481b = f16 + Math.max(f14 / i10, f11 - f16);
        }
        int i11 = this.f9482c;
        float f17 = i11 > 0 ? this.f9481b : 0.0f;
        this.f9481b = f17;
        float fA = a(f10, i11, f17, this.f9483d, this.f9486g);
        this.f9485f = fA;
        float f18 = (this.f9481b + fA) / 2.0f;
        this.f9484e = f18;
        int i12 = this.f9483d;
        if (i12 <= 0 || fA == f13) {
            return;
        }
        float f19 = (f13 - fA) * this.f9486g;
        float fMin = Math.min(Math.abs(f19), f18 * 0.1f * i12);
        if (f19 > 0.0f) {
            this.f9484e -= fMin / this.f9483d;
            this.f9485f += fMin / this.f9486g;
        } else {
            this.f9484e += fMin / this.f9483d;
            this.f9485f -= fMin / this.f9486g;
        }
    }

    private float f() {
        return (this.f9485f * this.f9486g) + (this.f9484e * this.f9483d) + (this.f9481b * this.f9482c);
    }

    private boolean g() {
        int i10 = this.f9486g;
        if (i10 <= 0 || this.f9482c <= 0 || this.f9483d <= 0) {
            return i10 <= 0 || this.f9482c <= 0 || this.f9485f > this.f9481b;
        }
        float f10 = this.f9485f;
        float f11 = this.f9484e;
        return f10 > f11 && f11 > this.f9481b;
    }

    int e() {
        return this.f9482c + this.f9483d + this.f9486g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f9480a + ", smallCount=" + this.f9482c + ", smallSize=" + this.f9481b + ", mediumCount=" + this.f9483d + ", mediumSize=" + this.f9484e + ", largeCount=" + this.f9486g + ", largeSize=" + this.f9485f + ", cost=" + this.f9487h + "]";
    }
}
