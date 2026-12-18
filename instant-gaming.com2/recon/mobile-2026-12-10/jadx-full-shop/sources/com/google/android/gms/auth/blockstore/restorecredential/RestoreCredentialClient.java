package com.google.android.gms.auth.blockstore.restorecredential;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface RestoreCredentialClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    Task<Boolean> clearRestoreCredential(ClearRestoreCredentialRequest clearRestoreCredentialRequest);

    Task<CreateRestoreCredentialResponse> createRestoreCredential(CreateRestoreCredentialRequest createRestoreCredentialRequest);

    Task<GetRestoreCredentialResponse> getRestoreCredential(GetRestoreCredentialRequest getRestoreCredentialRequest);
}
