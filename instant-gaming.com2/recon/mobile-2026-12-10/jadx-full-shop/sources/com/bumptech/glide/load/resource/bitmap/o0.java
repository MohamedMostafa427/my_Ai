package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class o0 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f7059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.b f7060b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a implements k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RecyclableBufferedInputStream f7061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p3.d f7062b;

        a(RecyclableBufferedInputStream recyclableBufferedInputStream, p3.d dVar) {
            this.f7061a = recyclableBufferedInputStream;
            this.f7062b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.k.b
        public void a() {
            this.f7061a.b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.k.b
        public void b(x2.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f7062b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.c(bitmap);
                throw iOExceptionA;
            }
        }
    }

    public o0(k kVar, x2.b bVar) {
        this.f7059a = kVar;
        this.f7060b = bVar;
    }

    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(InputStream inputStream, int i10, int i11, u2.d dVar) {
        boolean z10;
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z10 = false;
        } else {
            z10 = true;
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f7060b);
        }
        p3.d dVarB = p3.d.b(recyclableBufferedInputStream);
        try {
            return this.f7059a.f(new p3.i(dVarB), i10, i11, dVar, new a(recyclableBufferedInputStream, dVarB));
        } finally {
            dVarB.release();
            if (z10) {
                recyclableBufferedInputStream.release();
            }
        }
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, u2.d dVar) {
        return this.f7059a.p(inputStream);
    }
}
