package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class n0 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e3.l f7044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.d f7045b;

    public n0(e3.l lVar, x2.d dVar) {
        this.f7044a = lVar;
        this.f7045b = dVar;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(Uri uri, int i10, int i11, u2.d dVar) {
        w2.c cVarB = this.f7044a.b(uri, i10, i11, dVar);
        if (cVarB == null) {
            return null;
        }
        return l.a(this.f7045b, (Drawable) cVarB.get(), i10, i11);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, u2.d dVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
