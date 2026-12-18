package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class g implements w2.c, w2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f7013a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x2.d f7014c;

    public g(Bitmap bitmap, x2.d dVar) {
        this.f7013a = (Bitmap) p3.k.f(bitmap, "Bitmap must not be null");
        this.f7014c = (x2.d) p3.k.f(dVar, "BitmapPool must not be null");
    }

    public static g f(Bitmap bitmap, x2.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new g(bitmap, dVar);
    }

    @Override // w2.c
    public void a() {
        this.f7014c.c(this.f7013a);
    }

    @Override // w2.b
    public void b() {
        this.f7013a.prepareToDraw();
    }

    @Override // w2.c
    public int c() {
        return p3.l.i(this.f7013a);
    }

    @Override // w2.c
    public Class d() {
        return Bitmap.class;
    }

    @Override // w2.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f7013a;
    }
}
