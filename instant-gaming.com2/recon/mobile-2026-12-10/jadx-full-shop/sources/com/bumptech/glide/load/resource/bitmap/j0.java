package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
interface j0 {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f7030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x2.b f7031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f7032c;

        b(InputStream inputStream, List list, x2.b bVar) {
            this.f7031b = (x2.b) p3.k.e(bVar);
            this.f7032c = (List) p3.k.e(list);
            this.f7030a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public int a() {
            return com.bumptech.glide.load.a.b(this.f7032c, this.f7030a.a(), this.f7031b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public Bitmap b(BitmapFactory.Options options) {
            return g0.b(this.f7030a.a(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public boolean c() {
            return com.bumptech.glide.load.a.j(this.f7032c, this.f7030a.a(), this.f7031b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public void d() {
            this.f7030a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public ImageHeaderParser.ImageType e() {
            return com.bumptech.glide.load.a.f(this.f7032c, this.f7030a.a(), this.f7031b);
        }
    }

    int a();

    Bitmap b(BitmapFactory.Options options);

    boolean c();

    void d();

    ImageHeaderParser.ImageType e();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f7027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f7028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x2.b f7029c;

        a(ByteBuffer byteBuffer, List list, x2.b bVar) {
            this.f7027a = byteBuffer;
            this.f7028b = list;
            this.f7029c = bVar;
        }

        private InputStream f() {
            return p3.a.g(p3.a.d(this.f7027a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public int a() {
            return com.bumptech.glide.load.a.c(this.f7028b, p3.a.d(this.f7027a), this.f7029c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public Bitmap b(BitmapFactory.Options options) {
            return g0.b(f(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public boolean c() {
            return com.bumptech.glide.load.a.k(this.f7028b, p3.a.d(this.f7027a), this.f7029c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public ImageHeaderParser.ImageType e() {
            return com.bumptech.glide.load.a.g(this.f7028b, p3.a.d(this.f7027a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public void d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x2.b f7033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f7034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f7035c;

        c(ParcelFileDescriptor parcelFileDescriptor, List list, x2.b bVar) {
            this.f7033a = (x2.b) p3.k.e(bVar);
            this.f7034b = (List) p3.k.e(list);
            this.f7035c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public int a() {
            return com.bumptech.glide.load.a.a(this.f7034b, this.f7035c, this.f7033a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public Bitmap b(BitmapFactory.Options options) {
            return g0.a(this.f7035c.a().getFileDescriptor(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public boolean c() {
            return com.bumptech.glide.load.a.i(this.f7034b, this.f7035c, this.f7033a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public ImageHeaderParser.ImageType e() {
            return com.bumptech.glide.load.a.e(this.f7034b, this.f7035c, this.f7033a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.j0
        public void d() {
        }
    }
}
