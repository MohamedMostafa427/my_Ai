package a3;

import android.content.res.AssetManager;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f117c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0008a f119b;

    /* JADX INFO: renamed from: a3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface InterfaceC0008a {
        com.bumptech.glide.load.data.d a(AssetManager assetManager, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b implements o, InterfaceC0008a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f120a;

        public b(AssetManager assetManager) {
            this.f120a = assetManager;
        }

        @Override // a3.a.InterfaceC0008a
        public com.bumptech.glide.load.data.d a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new a(this.f120a, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c implements o, InterfaceC0008a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f121a;

        public c(AssetManager assetManager) {
            this.f121a = assetManager;
        }

        @Override // a3.a.InterfaceC0008a
        public com.bumptech.glide.load.data.d a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // a3.o
        public n d(r rVar) {
            return new a(this.f121a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0008a interfaceC0008a) {
        this.f118a = assetManager;
        this.f119b = interfaceC0008a;
    }

    @Override // a3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a b(Uri uri, int i10, int i11, u2.d dVar) {
        return new n.a(new o3.b(uri), this.f119b.a(this.f118a, uri.toString().substring(f117c)));
    }

    @Override // a3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
