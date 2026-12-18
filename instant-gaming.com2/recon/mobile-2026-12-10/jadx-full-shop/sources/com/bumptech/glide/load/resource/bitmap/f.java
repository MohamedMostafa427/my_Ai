package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x2.d f7012a = new x2.e();

    @Override // u2.e
    public /* bridge */ /* synthetic */ boolean a(Object obj, u2.d dVar) {
        return d(d.a(obj), dVar);
    }

    @Override // u2.e
    public /* bridge */ /* synthetic */ w2.c b(Object obj, int i10, int i11, u2.d dVar) {
        return c(d.a(obj), i10, i11, dVar);
    }

    public w2.c c(ImageDecoder.Source source, int i10, int i11, u2.d dVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new c3.h(i10, i11, dVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new g(bitmapDecodeBitmap, this.f7012a);
    }

    public boolean d(ImageDecoder.Source source, u2.d dVar) {
        return true;
    }
}
