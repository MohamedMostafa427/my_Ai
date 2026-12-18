package com.bumptech.glide.load.resource.bitmap;

import android.graphics.ImageDecoder;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7037a = new f();

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(InputStream inputStream, int i10, int i11, u2.d dVar) {
        return this.f7037a.c(ImageDecoder.createSource(p3.a.b(inputStream)), i10, i11, dVar);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, u2.d dVar) {
        return true;
    }
}
