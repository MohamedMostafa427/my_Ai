package a3;

import android.content.ContentResolver;
import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class x implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f216b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", FirebaseAnalytics.Param.CONTENT, "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f217a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f219b;

        public a(ContentResolver contentResolver, boolean z10) {
            this.f218a = contentResolver;
            this.f219b = z10;
        }

        @Override // a3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f218a, uri, this.f219b);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new x(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f221b;

        public b(ContentResolver contentResolver, boolean z10) {
            this.f220a = contentResolver;
            this.f221b = z10;
        }

        @Override // a3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f220a, uri, this.f221b);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new x(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface c {
        com.bumptech.glide.load.data.d a(Uri uri);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class d implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f223b;

        public d(ContentResolver contentResolver, boolean z10) {
            this.f222a = contentResolver;
            this.f223b = z10;
        }

        @Override // a3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f222a, uri, this.f223b);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new x(this);
        }
    }

    public x(c cVar) {
        this.f217a = cVar;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, u2.d dVar) {
        return new n.a(new o3.b(uri), this.f217a.a(uri));
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return f216b.contains(uri.getScheme());
    }
}
