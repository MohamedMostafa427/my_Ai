package e3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f13070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.b f13071b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a implements w2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f13072a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f13072a = animatedImageDrawable;
        }

        @Override // w2.c
        public void a() {
            this.f13072a.stop();
            this.f13072a.clearAnimationCallbacks();
        }

        @Override // w2.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f13072a;
        }

        @Override // w2.c
        public int c() {
            return this.f13072a.getIntrinsicWidth() * this.f13072a.getIntrinsicHeight() * p3.l.j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // w2.c
        public Class d() {
            return Drawable.class;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b implements u2.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f13073a;

        b(h hVar) {
            this.f13073a = hVar;
        }

        @Override // u2.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public w2.c b(ByteBuffer byteBuffer, int i10, int i11, u2.d dVar) {
            return this.f13073a.b(ImageDecoder.createSource(byteBuffer), i10, i11, dVar);
        }

        @Override // u2.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ByteBuffer byteBuffer, u2.d dVar) {
            return this.f13073a.d(byteBuffer);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c implements u2.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f13074a;

        c(h hVar) {
            this.f13074a = hVar;
        }

        @Override // u2.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public w2.c b(InputStream inputStream, int i10, int i11, u2.d dVar) {
            return this.f13074a.b(ImageDecoder.createSource(p3.a.b(inputStream)), i10, i11, dVar);
        }

        @Override // u2.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(InputStream inputStream, u2.d dVar) {
            return this.f13074a.c(inputStream);
        }
    }

    private h(List list, x2.b bVar) {
        this.f13070a = list;
        this.f13071b = bVar;
    }

    public static u2.e a(List list, x2.b bVar) {
        return new b(new h(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    public static u2.e f(List list, x2.b bVar) {
        return new c(new h(list, bVar));
    }

    w2.c b(ImageDecoder.Source source, int i10, int i11, u2.d dVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new c3.h(i10, i11, dVar));
        if (e3.b.a(drawableDecodeDrawable)) {
            return new a(e3.c.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) {
        return e(com.bumptech.glide.load.a.f(this.f13070a, inputStream, this.f13071b));
    }

    boolean d(ByteBuffer byteBuffer) {
        return e(com.bumptech.glide.load.a.g(this.f13070a, byteBuffer));
    }
}
