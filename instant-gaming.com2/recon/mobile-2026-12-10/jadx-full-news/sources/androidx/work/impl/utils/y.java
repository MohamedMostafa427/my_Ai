package androidx.work.impl.utils;

import android.net.NetworkRequest;
import android.net.NetworkSpecifier;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f5865a = new y();

    private y() {
    }

    public final NetworkSpecifier a(NetworkRequest request) {
        kotlin.jvm.internal.k.f(request, "request");
        return request.getNetworkSpecifier();
    }
}
