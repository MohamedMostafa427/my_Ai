package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class n0 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e3.l f7057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.d f7058b;

    public n0(e3.l lVar, x2.d dVar) {
        this.f7057a = lVar;
        this.f7058b = dVar;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(Uri uri, int i10, int i11, u2.d dVar) {
        w2.c cVarB = this.f7057a.b(uri, i10, i11, dVar);
        if (cVarB == null) {
            return null;
        }
        return l.a(this.f7058b, (Drawable) cVarB.get(), i10, i11);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, u2.d dVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
