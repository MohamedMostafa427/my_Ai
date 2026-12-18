package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class b implements u2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f6994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2.f f6995b;

    public b(x2.d dVar, u2.f fVar) {
        this.f6994a = dVar;
        this.f6995b = fVar;
    }

    @Override // u2.f
    public EncodeStrategy b(u2.d dVar) {
        return this.f6995b.b(dVar);
    }

    @Override // u2.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(w2.c cVar, File file, u2.d dVar) {
        return this.f6995b.a(new g(((BitmapDrawable) cVar.get()).getBitmap(), this.f6994a), file, dVar);
    }
}
