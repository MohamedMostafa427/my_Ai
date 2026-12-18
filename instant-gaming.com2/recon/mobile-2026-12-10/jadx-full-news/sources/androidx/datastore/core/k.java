package androidx.datastore.core;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f3017b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Throwable finalException) {
        super(Api.BaseClientBuilder.API_PRIORITY_OTHER, null);
        kotlin.jvm.internal.k.f(finalException, "finalException");
        this.f3017b = finalException;
    }

    public final Throwable b() {
        return this.f3017b;
    }
}
