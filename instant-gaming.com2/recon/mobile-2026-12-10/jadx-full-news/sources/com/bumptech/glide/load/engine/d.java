package com.bumptech.glide.load.engine;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class d implements y2.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u2.a f6819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f6820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u2.d f6821c;

    d(u2.a aVar, Object obj, u2.d dVar) {
        this.f6819a = aVar;
        this.f6820b = obj;
        this.f6821c = dVar;
    }

    @Override // y2.a.b
    public boolean a(File file) {
        return this.f6819a.a(this.f6820b, file, this.f6821c);
    }
}
