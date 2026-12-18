package com.google.android.gms.identitycredentials;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
