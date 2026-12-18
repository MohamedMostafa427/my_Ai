package p9;

import com.google.firebase.perf.FirebasePerformance;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16662a = new f();

    private f() {
    }

    public static final boolean a(String method) {
        kotlin.jvm.internal.j.f(method, "method");
        return (kotlin.jvm.internal.j.a(method, FirebasePerformance.HttpMethod.GET) || kotlin.jvm.internal.j.a(method, FirebasePerformance.HttpMethod.HEAD)) ? false : true;
    }

    public static final boolean d(String method) {
        kotlin.jvm.internal.j.f(method, "method");
        return kotlin.jvm.internal.j.a(method, FirebasePerformance.HttpMethod.POST) || kotlin.jvm.internal.j.a(method, FirebasePerformance.HttpMethod.PUT) || kotlin.jvm.internal.j.a(method, FirebasePerformance.HttpMethod.PATCH) || kotlin.jvm.internal.j.a(method, "PROPPATCH") || kotlin.jvm.internal.j.a(method, "REPORT");
    }

    public final boolean b(String method) {
        kotlin.jvm.internal.j.f(method, "method");
        return !kotlin.jvm.internal.j.a(method, "PROPFIND");
    }

    public final boolean c(String method) {
        kotlin.jvm.internal.j.f(method, "method");
        return kotlin.jvm.internal.j.a(method, "PROPFIND");
    }
}
