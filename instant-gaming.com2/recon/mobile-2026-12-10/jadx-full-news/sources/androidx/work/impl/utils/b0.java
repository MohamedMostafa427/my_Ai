package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f5781a = new b0();

    private b0() {
    }

    public final int[] a(NetworkRequest request) {
        kotlin.jvm.internal.k.f(request, "request");
        int[] capabilities = request.getCapabilities();
        kotlin.jvm.internal.k.e(capabilities, "getCapabilities(...)");
        return capabilities;
    }

    public final int[] b(NetworkRequest request) {
        kotlin.jvm.internal.k.f(request, "request");
        int[] transportTypes = request.getTransportTypes();
        kotlin.jvm.internal.k.e(transportTypes, "getTransportTypes(...)");
        return transportTypes;
    }
}
