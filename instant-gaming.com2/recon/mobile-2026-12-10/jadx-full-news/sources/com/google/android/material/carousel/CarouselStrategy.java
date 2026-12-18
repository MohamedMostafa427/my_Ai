package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class CarouselStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f9461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9462b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    enum StrategyType {
        CONTAINED,
        UNCONTAINED
    }

    static int[] a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = iArr[i10] * 2;
        }
        return iArr2;
    }

    public static float b(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    public float c() {
        return this.f9462b;
    }

    public float d() {
        return this.f9461a;
    }

    StrategyType e() {
        return StrategyType.CONTAINED;
    }

    void f(Context context) {
        float fH = this.f9461a;
        if (fH <= 0.0f) {
            fH = f.h(context);
        }
        this.f9461a = fH;
        float fG = this.f9462b;
        if (fG <= 0.0f) {
            fG = f.g(context);
        }
        this.f9462b = fG;
    }

    public abstract g g(b bVar, View view);

    public abstract boolean h(b bVar, int i10);
}
