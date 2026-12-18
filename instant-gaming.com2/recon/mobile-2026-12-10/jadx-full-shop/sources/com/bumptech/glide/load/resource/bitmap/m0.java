package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f7056a;

    public m0(k kVar) {
        this.f7056a = kVar;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, u2.d dVar) {
        return this.f7056a.d(parcelFileDescriptor, i10, i11, dVar);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, u2.d dVar) {
        return e(parcelFileDescriptor) && this.f7056a.o(parcelFileDescriptor);
    }
}
