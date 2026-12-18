package okhttp3;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16361a = a.f16363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f16362b = new a.C0217a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f16363a = new a();

        /* JADX INFO: renamed from: okhttp3.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        private static final class C0217a implements m {
            @Override // okhttp3.m
            public void a(s url, List cookies) {
                kotlin.jvm.internal.k.f(url, "url");
                kotlin.jvm.internal.k.f(cookies, "cookies");
            }

            @Override // okhttp3.m
            public List b(s url) {
                kotlin.jvm.internal.k.f(url, "url");
                return kotlin.collections.k.l();
            }
        }

        private a() {
        }
    }

    void a(s sVar, List list);

    List b(s sVar);
}
