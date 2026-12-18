package androidx.datastore.core;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f3012b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Throwable finalException) {
        super(Api.BaseClientBuilder.API_PRIORITY_OTHER, null);
        kotlin.jvm.internal.j.f(finalException, "finalException");
        this.f3012b = finalException;
    }

    public final Throwable b() {
        return this.f3012b;
    }
}
