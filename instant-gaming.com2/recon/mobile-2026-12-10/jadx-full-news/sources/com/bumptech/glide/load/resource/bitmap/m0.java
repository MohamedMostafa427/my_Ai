package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f7043a;

    public m0(k kVar) {
        this.f7043a = kVar;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, u2.d dVar) {
        return this.f7043a.d(parcelFileDescriptor, i10, i11, dVar);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, u2.d dVar) {
        return e(parcelFileDescriptor) && this.f7043a.o(parcelFileDescriptor);
    }
}
