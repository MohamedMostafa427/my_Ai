package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u2.e f6992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f6993b;

    public a(Resources resources, u2.e eVar) {
        this.f6993b = (Resources) p3.k.e(resources);
        this.f6992a = (u2.e) p3.k.e(eVar);
    }

    @Override // u2.e
    public boolean a(Object obj, u2.d dVar) {
        return this.f6992a.a(obj, dVar);
    }

    @Override // u2.e
    public w2.c b(Object obj, int i10, int i11, u2.d dVar) {
        return l0.f(this.f6993b, this.f6992a.b(obj, i10, i11, dVar));
    }
}
