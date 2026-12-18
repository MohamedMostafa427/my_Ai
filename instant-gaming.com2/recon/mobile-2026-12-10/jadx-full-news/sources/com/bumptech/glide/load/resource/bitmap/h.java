package com.bumptech.glide.load.resource.bitmap;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f7004a;

    public h(k kVar) {
        this.f7004a = kVar;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(ByteBuffer byteBuffer, int i10, int i11, u2.d dVar) {
        return this.f7004a.g(byteBuffer, i10, i11, dVar);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, u2.d dVar) {
        return this.f7004a.q(byteBuffer);
    }
}
