package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f5776a = new b0();

    private b0() {
    }

    public final int[] a(NetworkRequest request) {
        kotlin.jvm.internal.j.f(request, "request");
        int[] capabilities = request.getCapabilities();
        kotlin.jvm.internal.j.e(capabilities, "getCapabilities(...)");
        return capabilities;
    }

    public final int[] b(NetworkRequest request) {
        kotlin.jvm.internal.j.f(request, "request");
        int[] transportTypes = request.getTransportTypes();
        kotlin.jvm.internal.j.e(transportTypes, "getTransportTypes(...)");
        return transportTypes;
    }
}
