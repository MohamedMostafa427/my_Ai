package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
interface j0 {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f7017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x2.b f7018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f7019c;

        b(InputStream inputStream, List list, x2.b bVar) {
            this.f7018b = (x2.b) p3.k.e(bVar);
            this.f7019c = (List) p3.k.e(list);
            this.f7017a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public int a() {
            return com.bumptech.glide.load.a.b(this.f7019c, this.f7017a.a(), this.f7018b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public Bitmap b(BitmapFactory.Options options) {
            return g0.b(this.f7017a.a(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public boolean c() {
            return com.bumptech.glide.load.a.j(this.f7019c, this.f7017a.a(), this.f7018b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public void d() {
            this.f7017a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public ImageHeaderParser.ImageType e() {
            return com.bumptech.glide.load.a.f(this.f7019c, this.f7017a.a(), this.f7018b);
        }
    }

    int a();

    Bitmap b(BitmapFactory.Options options);

    boolean c();

    void d();

    ImageHeaderParser.ImageType e();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f7014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f7015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x2.b f7016c;

        a(ByteBuffer byteBuffer, List list, x2.b bVar) {
            this.f7014a = byteBuffer;
            this.f7015b = list;
            this.f7016c = bVar;
        }

        private InputStream f() {
            return p3.a.g(p3.a.d(this.f7014a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public int a() {
            return com.bumptech.glide.load.a.c(this.f7015b, p3.a.d(this.f7014a), this.f7016c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public Bitmap b(BitmapFactory.Options options) {
            return g0.b(f(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public boolean c() {
            return com.bumptech.glide.load.a.k(this.f7015b, p3.a.d(this.f7014a), this.f7016c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public ImageHeaderParser.ImageType e() {
            return com.bumptech.glide.load.a.g(this.f7015b, p3.a.d(this.f7014a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public void d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x2.b f7020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f7021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f7022c;

        c(ParcelFileDescriptor parcelFileDescriptor, List list, x2.b bVar) {
            this.f7020a = (x2.b) p3.k.e(bVar);
            this.f7021b = (List) p3.k.e(list);
            this.f7022c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public int a() {
            return com.bumptech.glide.load.a.a(this.f7021b, this.f7022c, this.f7020a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public Bitmap b(BitmapFactory.Options options) {
            return g0.a(this.f7022c.a().getFileDescriptor(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public boolean c() {
            return com.bumptech.glide.load.a.i(this.f7021b, this.f7022c, this.f7020a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public ImageHeaderParser.ImageType e() {
            return com.bumptech.glide.load.a.e(this.f7021b, this.f7022c, this.f7020a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public void d() {
        }
    }
}
