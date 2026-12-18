package com.bumptech.glide.load.resource.bitmap;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7013a = new f();

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(ByteBuffer byteBuffer, int i10, int i11, u2.d dVar) {
        return this.f7013a.c(ImageDecoder.createSource(byteBuffer), i10, i11, dVar);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, u2.d dVar) {
        return true;
    }
}
