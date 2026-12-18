package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u2.e f7005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f7006b;

    public a(Resources resources, u2.e eVar) {
        this.f7006b = (Resources) p3.k.e(resources);
        this.f7005a = (u2.e) p3.k.e(eVar);
    }

    @Override // u2.e
    public boolean a(Object obj, u2.d dVar) {
        return this.f7005a.a(obj, dVar);
    }

    @Override // u2.e
    public w2.c b(Object obj, int i10, int i11, u2.d dVar) {
        return l0.f(this.f7006b, this.f7005a.b(obj, i10, i11, dVar));
    }
}
