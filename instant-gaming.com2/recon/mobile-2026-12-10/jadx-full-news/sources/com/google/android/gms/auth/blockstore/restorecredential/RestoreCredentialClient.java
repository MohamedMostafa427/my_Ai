package com.google.android.gms.auth.blockstore.restorecredential;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface RestoreCredentialClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    Task<Boolean> clearRestoreCredential(ClearRestoreCredentialRequest clearRestoreCredentialRequest);

    Task<CreateRestoreCredentialResponse> createRestoreCredential(CreateRestoreCredentialRequest createRestoreCredentialRequest);

    Task<GetRestoreCredentialResponse> getRestoreCredential(GetRestoreCredentialRequest getRestoreCredentialRequest);
}
