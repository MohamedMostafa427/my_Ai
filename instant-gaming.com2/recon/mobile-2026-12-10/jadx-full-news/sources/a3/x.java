package a3;

import android.content.ContentResolver;
import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class x implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f220b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", FirebaseAnalytics.Param.CONTENT, "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f221a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f223b;

        public a(ContentResolver contentResolver, boolean z10) {
            this.f222a = contentResolver;
            this.f223b = z10;
        }

        @Override // a3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f222a, uri, this.f223b);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new x(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f225b;

        public b(ContentResolver contentResolver, boolean z10) {
            this.f224a = contentResolver;
            this.f225b = z10;
        }

        @Override // a3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f224a, uri, this.f225b);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new x(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface c {
        com.bumptech.glide.load.data.d a(Uri uri);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class d implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f227b;

        public d(ContentResolver contentResolver, boolean z10) {
            this.f226a = contentResolver;
            this.f227b = z10;
        }

        @Override // a3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f226a, uri, this.f227b);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new x(this);
        }
    }

    public x(c cVar) {
        this.f221a = cVar;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, u2.d dVar) {
        return new n.a(new o3.b(uri), this.f221a.a(uri));
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return f220b.contains(uri.getScheme());
    }
}
