package androidx.work.impl.utils;

import android.net.NetworkRequest;
import android.net.NetworkSpecifier;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f5860a = new y();

    private y() {
    }

    public final NetworkSpecifier a(NetworkRequest request) {
        kotlin.jvm.internal.j.f(request, "request");
        return request.getNetworkSpecifier();
    }
}
