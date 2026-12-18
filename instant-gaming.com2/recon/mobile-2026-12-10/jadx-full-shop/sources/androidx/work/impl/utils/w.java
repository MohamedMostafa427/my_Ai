package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f5859a = new w();

    private w() {
    }

    public static final NetworkRequest a(int[] capabilities, int[] transports) {
        kotlin.jvm.internal.j.f(capabilities, "capabilities");
        kotlin.jvm.internal.j.f(transports, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i10 : capabilities) {
            try {
                builder.addCapability(i10);
            } catch (IllegalArgumentException e10) {
                androidx.work.t.e().l(c0.f5779b.a(), "Ignoring adding capability '" + i10 + '\'', e10);
            }
        }
        for (int i11 : d0.f5783a) {
            if (!kotlin.collections.e.z(capabilities, i11)) {
                try {
                    builder.removeCapability(i11);
                } catch (IllegalArgumentException e11) {
                    androidx.work.t.e().l(c0.f5779b.a(), "Ignoring removing default capability '" + i11 + '\'', e11);
                }
            }
        }
        for (int i12 : transports) {
            builder.addTransportType(i12);
        }
        NetworkRequest networkRequestBuild = builder.build();
        kotlin.jvm.internal.j.e(networkRequestBuild, "build(...)");
        return networkRequestBuild;
    }

    public final c0 b(int[] capabilities, int[] transports) {
        kotlin.jvm.internal.j.f(capabilities, "capabilities");
        kotlin.jvm.internal.j.f(transports, "transports");
        return new c0(a(capabilities, transports));
    }

    public final boolean c(NetworkRequest request, int i10) {
        kotlin.jvm.internal.j.f(request, "request");
        return request.hasCapability(i10);
    }

    public final boolean d(NetworkRequest request, int i10) {
        kotlin.jvm.internal.j.f(request, "request");
        return request.hasTransport(i10);
    }
}
