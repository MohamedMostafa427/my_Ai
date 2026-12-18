package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import com.facebook.internal.q0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends q0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, LoginClient.Request request) {
        super(context, 65536, 65537, 20121101, request.b(), String.valueOf(request.r()), request.p());
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(request, "request");
    }

    @Override // com.facebook.internal.q0
    protected void d(Bundle data) {
        kotlin.jvm.internal.k.f(data, "data");
    }
}
