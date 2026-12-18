package com.google.android.gms.identitycredentials;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface IdentityCredentialClient {
    Task<ClearCreationOptionsResponse> clearCreationOptions(ClearCreationOptionsRequest clearCreationOptionsRequest);

    Task<ClearCredentialStateResponse> clearCredentialState(ClearCredentialStateRequest clearCredentialStateRequest);

    Task<ClearRegistryResponse> clearRegistry(ClearRegistryRequest clearRegistryRequest);

    Task<CreateCredentialHandle> createCredential(CreateCredentialRequest createCredentialRequest);

    Task<PendingGetCredentialHandle> getCredential(GetCredentialRequest getCredentialRequest);

    Task<PendingImportCredentialsHandle> importCredentials(ImportCredentialsRequest importCredentialsRequest);

    Task<RegisterCreationOptionsResponse> registerCreationOptions(RegisterCreationOptionsRequest registerCreationOptionsRequest);

    Task<RegistrationResponse> registerCredentials(RegistrationRequest registrationRequest);

    Task<RegisterExportResponse> registerExport(RegisterExportRequest registerExportRequest);

    Task<SignalCredentialStateResponse> signalCredentialState(SignalCredentialStateRequest signalCredentialStateRequest);
}
