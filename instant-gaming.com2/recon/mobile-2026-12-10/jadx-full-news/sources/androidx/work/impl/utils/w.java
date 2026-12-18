package androidx.work.impl.utils;

import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f5864a = new w();

    private w() {
    }

    public static final NetworkRequest a(int[] capabilities, int[] transports) {
        kotlin.jvm.internal.k.f(capabilities, "capabilities");
        kotlin.jvm.internal.k.f(transports, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i10 : capabilities) {
            try {
                builder.addCapability(i10);
            } catch (IllegalArgumentException e10) {
                androidx.work.t.e().l(c0.f5784b.a(), "Ignoring adding capability '" + i10 + '\'', e10);
            }
        }
        for (int i11 : d0.f5788a) {
            if (!kotlin.collections.e.z(capabilities, i11)) {
                try {
                    builder.removeCapability(i11);
                } catch (IllegalArgumentException e11) {
                    androidx.work.t.e().l(c0.f5784b.a(), "Ignoring removing default capability '" + i11 + '\'', e11);
                }
            }
        }
        for (int i12 : transports) {
            builder.addTransportType(i12);
        }
        NetworkRequest networkRequestBuild = builder.build();
        kotlin.jvm.internal.k.e(networkRequestBuild, "build(...)");
        return networkRequestBuild;
    }

    public final c0 b(int[] capabilities, int[] transports) {
        kotlin.jvm.internal.k.f(capabilities, "capabilities");
        kotlin.jvm.internal.k.f(transports, "transports");
        return new c0(a(capabilities, transports));
    }

    public final boolean c(NetworkRequest request, int i10) {
        kotlin.jvm.internal.k.f(request, "request");
        return request.hasCapability(i10);
    }

    public final boolean d(NetworkRequest request, int i10) {
        kotlin.jvm.internal.k.f(request, "request");
        return request.hasTransport(i10);
    }
}
