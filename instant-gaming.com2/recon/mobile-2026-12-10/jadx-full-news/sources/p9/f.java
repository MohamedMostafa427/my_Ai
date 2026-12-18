package p9;

import com.google.firebase.perf.FirebasePerformance;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16646a = new f();

    private f() {
    }

    public static final boolean a(String method) {
        kotlin.jvm.internal.k.f(method, "method");
        return (kotlin.jvm.internal.k.a(method, FirebasePerformance.HttpMethod.GET) || kotlin.jvm.internal.k.a(method, FirebasePerformance.HttpMethod.HEAD)) ? false : true;
    }

    public static final boolean d(String method) {
        kotlin.jvm.internal.k.f(method, "method");
        return kotlin.jvm.internal.k.a(method, FirebasePerformance.HttpMethod.POST) || kotlin.jvm.internal.k.a(method, FirebasePerformance.HttpMethod.PUT) || kotlin.jvm.internal.k.a(method, FirebasePerformance.HttpMethod.PATCH) || kotlin.jvm.internal.k.a(method, "PROPPATCH") || kotlin.jvm.internal.k.a(method, "REPORT");
    }

    public final boolean b(String method) {
        kotlin.jvm.internal.k.f(method, "method");
        return !kotlin.jvm.internal.k.a(method, "PROPFIND");
    }

    public final boolean c(String method) {
        kotlin.jvm.internal.k.f(method, "method");
        return kotlin.jvm.internal.k.a(method, "PROPFIND");
    }
}
