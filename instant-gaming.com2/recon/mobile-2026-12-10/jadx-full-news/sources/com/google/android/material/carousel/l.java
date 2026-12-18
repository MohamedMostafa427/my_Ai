package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends CarouselStrategy {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f9511d = {1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f9512e = {1, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9513c = 0;

    @Override // com.google.android.material.carousel.CarouselStrategy
    public g g(b bVar, View view) {
        boolean z10;
        int iB = bVar.b();
        if (bVar.f()) {
            iB = bVar.a();
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (bVar.f()) {
            f10 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float fD = d() + f10;
        float fMax = Math.max(c() + f10, fD);
        float f11 = iB;
        float fMin = Math.min(measuredHeight + f10, f11);
        float fA = j0.a.a((measuredHeight / 3.0f) + f10, fD + f10, fMax + f10);
        float f12 = (fMin + fA) / 2.0f;
        int[] iArrA = f9511d;
        float f13 = 2.0f * fD;
        if (f11 <= f13) {
            iArrA = new int[]{0};
        }
        int[] iArrA2 = f9512e;
        if (bVar.d() == 1) {
            iArrA = CarouselStrategy.a(iArrA);
            iArrA2 = CarouselStrategy.a(iArrA2);
        }
        int[] iArr = iArrA2;
        int[] iArr2 = iArrA;
        float f14 = f10;
        int iMax = (int) Math.max(1.0d, Math.floor(((f11 - (f.i(iArr) * f12)) - (f.i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f11 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        a aVarC = a.c(f11, fA, fD, fMax, iArr2, f12, iArr, fMin, iArr3);
        this.f9513c = aVarC.e();
        boolean zI = i(aVarC, bVar.e());
        int i12 = aVarC.f9469d;
        if (i12 == 0 && aVarC.f9468c == 0 && f11 > f13) {
            aVarC.f9468c = 1;
            z10 = true;
        } else {
            z10 = zI;
        }
        if (z10) {
            aVarC = a.c(f11, fA, fD, fMax, new int[]{aVarC.f9468c}, f12, new int[]{i12}, fMin, new int[]{aVarC.f9472g});
        }
        return f.d(view.getContext(), f14, iB, aVarC, bVar.d());
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    public boolean h(b bVar, int i10) {
        if (i10 >= this.f9513c || bVar.e() < this.f9513c) {
            return i10 >= this.f9513c && bVar.e() < this.f9513c;
        }
        return true;
    }

    boolean i(a aVar, int i10) {
        int iE = aVar.e() - i10;
        boolean z10 = iE > 0 && (aVar.f9468c > 0 || aVar.f9469d > 1);
        while (iE > 0) {
            int i11 = aVar.f9468c;
            if (i11 > 0) {
                aVar.f9468c = i11 - 1;
            } else {
                int i12 = aVar.f9469d;
                if (i12 > 1) {
                    aVar.f9469d = i12 - 1;
                }
            }
            iE--;
        }
        return z10;
    }
}
