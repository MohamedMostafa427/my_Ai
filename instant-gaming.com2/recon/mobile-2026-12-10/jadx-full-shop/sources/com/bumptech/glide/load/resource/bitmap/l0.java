package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements w2.c, w2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f7052a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w2.c f7053c;

    private l0(Resources resources, w2.c cVar) {
        this.f7052a = (Resources) p3.k.e(resources);
        this.f7053c = (w2.c) p3.k.e(cVar);
    }

    public static w2.c f(Resources resources, w2.c cVar) {
        if (cVar == null) {
            return null;
        }
        return new l0(resources, cVar);
    }

    @Override // w2.c
    public void a() {
        this.f7053c.a();
    }

    @Override // w2.b
    public void b() {
        w2.c cVar = this.f7053c;
        if (cVar instanceof w2.b) {
            ((w2.b) cVar).b();
        }
    }

    @Override // w2.c
    public int c() {
        return this.f7053c.c();
    }

    @Override // w2.c
    public Class d() {
        return BitmapDrawable.class;
    }

    @Override // w2.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f7052a, (Bitmap) this.f7053c.get());
    }
}
