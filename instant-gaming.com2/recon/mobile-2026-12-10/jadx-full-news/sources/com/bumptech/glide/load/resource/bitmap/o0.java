package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class o0 implements u2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f7046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.b f7047b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RecyclableBufferedInputStream f7048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p3.d f7049b;

        a(RecyclableBufferedInputStream recyclableBufferedInputStream, p3.d dVar) {
            this.f7048a = recyclableBufferedInputStream;
            this.f7049b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.k.b
        public void a() {
            this.f7048a.b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.k.b
        public void b(x2.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f7049b.a();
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
        this.f7046a = kVar;
        this.f7047b = bVar;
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
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f7047b);
        }
        p3.d dVarB = p3.d.b(recyclableBufferedInputStream);
        try {
            return this.f7046a.f(new p3.i(dVarB), i10, i11, dVar, new a(recyclableBufferedInputStream, dVarB));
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
        return this.f7046a.p(inputStream);
    }
}
