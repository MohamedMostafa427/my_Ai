package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import com.facebook.internal.r0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends r0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, LoginClient.Request request) {
        super(context, 65536, 65537, 20121101, request.b(), String.valueOf(request.r()), request.p());
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(request, "request");
    }

    @Override // com.facebook.internal.r0
    protected void d(Bundle data) {
        kotlin.jvm.internal.j.f(data, "data");
    }
}
