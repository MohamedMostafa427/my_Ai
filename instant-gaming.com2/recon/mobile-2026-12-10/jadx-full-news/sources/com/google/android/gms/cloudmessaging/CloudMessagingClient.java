package com.google.android.gms.cloudmessaging;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface CloudMessagingClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    Task<String> register(RegisterRequest registerRequest);

    Task<Void> unregister(UnregisterRequest unregisterRequest);
}
