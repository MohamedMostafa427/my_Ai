package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class b implements u2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f7007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2.f f7008b;

    public b(x2.d dVar, u2.f fVar) {
        this.f7007a = dVar;
        this.f7008b = fVar;
    }

    @Override // u2.f
    public EncodeStrategy b(u2.d dVar) {
        return this.f7008b.b(dVar);
    }

    @Override // u2.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(w2.c cVar, File file, u2.d dVar) {
        return this.f7008b.a(new g(((BitmapDrawable) cVar.get()).getBitmap(), this.f7007a), file, dVar);
    }
}
