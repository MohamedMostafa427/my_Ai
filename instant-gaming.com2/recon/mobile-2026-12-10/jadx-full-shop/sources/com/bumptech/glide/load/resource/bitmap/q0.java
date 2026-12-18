package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements w2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f7068a;

        a(Bitmap bitmap) {
            this.f7068a = bitmap;
        }

        @Override // w2.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f7068a;
        }

        @Override // w2.c
        public int c() {
            return p3.l.i(this.f7068a);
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
