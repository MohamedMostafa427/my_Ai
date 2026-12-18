package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CarouselStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f9475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9476b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        return this.f9476b;
    }

    public float d() {
        return this.f9475a;
    }

    StrategyType e() {
        return StrategyType.CONTAINED;
    }

    void f(Context context) {
        float fH = this.f9475a;
        if (fH <= 0.0f) {
            fH = f.h(context);
        }
        this.f9475a = fH;
        float fG = this.f9476b;
        if (fG <= 0.0f) {
            fG = f.g(context);
        }
        this.f9476b = fG;
    }

    public abstract g g(b bVar, View view);

    public abstract boolean h(b bVar, int i10);
}
