package okhttp3;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public interface m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16377a = a.f16379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f16378b = new a.C0218a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f16379a = new a();

        /* JADX INFO: renamed from: okhttp3.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        private static final class C0218a implements m {
            @Override // okhttp3.m
            public void a(s url, List cookies) {
                kotlin.jvm.internal.j.f(url, "url");
                kotlin.jvm.internal.j.f(cookies, "cookies");
            }

            @Override // okhttp3.m
            public List b(s url) {
                kotlin.jvm.internal.j.f(url, "url");
                return kotlin.collections.k.l();
            }
        }

        private a() {
        }
    }

    void a(s sVar, List list);

    List b(s sVar);
}
