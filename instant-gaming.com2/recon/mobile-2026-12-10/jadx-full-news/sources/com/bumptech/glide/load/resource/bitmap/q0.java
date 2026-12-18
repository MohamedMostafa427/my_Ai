package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements u2.e {
    @Override // u2.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public w2.c b(Bitmap bitmap, int i10, int i11, u2.d dVar) {
        return new a(bitmap);
    }

    @Override // u2.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Bitmap bitmap, u2.d dVar) {
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements w2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f7055a;

        a(Bitmap bitmap) {
            this.f7055a = bitmap;
        }

        @Override // w2.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f7055a;
        }

        @Override // w2.c
        public int c() {
            return p3.l.i(this.f7055a);
        }

        @Override // w2.c
        public Class d() {
            return Bitmap.class;
        }

        @Override // w2.c
        public void a() {
        }
    }
}
