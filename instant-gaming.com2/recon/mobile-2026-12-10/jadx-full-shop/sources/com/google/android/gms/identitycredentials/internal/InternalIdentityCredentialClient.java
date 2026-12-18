package com.google.android.gms.identitycredentials.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.identitycredentials.ClearCreationOptionsRequest;
import com.google.android.gms.identitycredentials.ClearCreationOptionsResponse;
import com.google.android.gms.identitycredentials.ClearCredentialStateRequest;
import com.google.android.gms.identitycredentials.ClearCredentialStateResponse;
import com.google.android.gms.identitycredentials.ClearRegistryRequest;
import com.google.android.gms.identitycredentials.ClearRegistryResponse;
import com.google.android.gms.identitycredentials.CreateCredentialHandle;
import com.google.android.gms.identitycredentials.CreateCredentialRequest;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.identitycredentials.IdentityCredentialClient;
import com.google.android.gms.identitycredentials.ImportCredentialsRequest;
import com.google.android.gms.identitycredentials.PendingGetCredentialHandle;
import com.google.android.gms.identitycredentials.PendingImportCredentialsHandle;
import com.google.android.gms.identitycredentials.RegisterCreationOptionsRequest;
import com.google.android.gms.identitycredentials.RegisterCreationOptionsResponse;
import com.google.android.gms.identitycredentials.RegisterExportRequest;
import com.google.android.gms.identitycredentials.RegisterExportResponse;
import com.google.android.gms.identitycredentials.RegistrationRequest;
import com.google.android.gms.identitycredentials.RegistrationResponse;
import com.google.android.gms.identitycredentials.SignalCredentialStateRequest;
import com.google.android.gms.identitycredentials.SignalCredentialStateResponse;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class InternalIdentityCredentialClient extends GoogleApi<Api.ApiOptions.NoOptions> implements IdentityCredentialClient {
    private static final Api<Api.ApiOptions.NoOptions> API;
    private static final InternalIdentityCredentialClient$Companion$CLIENT_BUILDER$1 CLIENT_BUILDER;
    private static final Api.ClientKey<IdentityCredentialClientImpl> CLIENT_KEY;
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.common.api.Api$AbstractClientBuilder, com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$Companion$CLIENT_BUILDER$1] */
    static {
        Api.ClientKey<IdentityCredentialClientImpl> clientKey = new Api.ClientKey<>();
        CLIENT_KEY = clientKey;
        ?? r10 = new Api.AbstractClientBuilder<IdentityCredentialClientImpl, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$Companion$CLIENT_BUILDER$1
            @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
            public IdentityCredentialClientImpl buildClient(Context context, Looper looper, ClientSettings commonSettings, Api.ApiOptions.NoOptions apiOptions, ConnectionCallbacks connectedListener, OnConnectionFailedListener connectionFailedListener) {
                j.f(context, "context");
                j.f(looper, "looper");
                j.f(commonSettings, "commonSettings");
                j.f(apiOptions, "apiOptions");
                j.f(connectedListener, "connectedListener");
                j.f(connectionFailedListener, "connectionFailedListener");
                return new IdentityCredentialClientImpl(context, looper, commonSettings, connectedListener, connectionFailedListener);
            }
        };
        CLIENT_BUILDER = r10;
        API = new Api<>("IdentityCredentials.API", r10, clientKey);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalIdentityCredentialClient(Context context) {
        super(context, API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        j.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCreationOptions$lambda$3(ClearCreationOptionsRequest clearCreationOptionsRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).clearCreationOptions(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$clearCreationOptions$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onClearCreationOptions(Status status, ClearCreationOptionsResponse clearCreationOptionsResponse) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, clearCreationOptionsResponse, taskCompletionSource);
            }
        }, clearCreationOptionsRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCredentialState$lambda$12(ClearCredentialStateRequest clearCredentialStateRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).clearCredentialState(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$clearCredentialState$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onClearCredentialState(Status status, ClearCredentialStateResponse clearCredentialStateResponse) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, clearCredentialStateResponse, taskCompletionSource);
            }
        }, clearCredentialStateRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearRegistry$lambda$4(ClearRegistryRequest clearRegistryRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).clearRegistry(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$clearRegistry$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onClearRegistry(Status status, ClearRegistryResponse clearRegistryResponse) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, clearRegistryResponse, taskCompletionSource);
            }
        }, clearRegistryRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createCredential$lambda$8(CreateCredentialRequest createCredentialRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).createCredential(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$createCredential$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onCreateCredentialV2(Status status, CreateCredentialHandle createCredentialHandle) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, createCredentialHandle, taskCompletionSource);
            }
        }, createCredentialRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCredential$lambda$0(GetCredentialRequest getCredentialRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).getCredential(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$getCredential$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onGetCredential(Status status, PendingGetCredentialHandle pendingGetCredentialHandle) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, pendingGetCredentialHandle, taskCompletionSource);
            }
        }, getCredentialRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void importCredentials$lambda$5(ImportCredentialsRequest importCredentialsRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).importCredentials(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$importCredentials$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onImportCredentials(Status status, PendingImportCredentialsHandle pendingImportCredentialsHandle) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, pendingImportCredentialsHandle, taskCompletionSource);
            }
        }, importCredentialsRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerCreationOptions$lambda$2(RegisterCreationOptionsRequest registerCreationOptionsRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).registerCreationOptions(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$registerCreationOptions$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onRegisterCreationOptions(Status status, RegisterCreationOptionsResponse registerCreationOptionsResponse) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, registerCreationOptionsResponse, taskCompletionSource);
            }
        }, registerCreationOptionsRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerCredentials$lambda$1(RegistrationRequest registrationRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).registerCredentials(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$registerCredentials$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onRegisterCredentials(Status status, RegistrationResponse registrationResponse) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, registrationResponse, taskCompletionSource);
            }
        }, registrationRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerExport$lambda$6(RegisterExportRequest registerExportRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).registerExport(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$registerExport$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onRegisterExport(Status status, RegisterExportResponse registerExportResponse) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, registerExportResponse, taskCompletionSource);
            }
        }, registerExportRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signalCredentialState$lambda$13(SignalCredentialStateRequest signalCredentialStateRequest, IdentityCredentialClientImpl identityCredentialClientImpl, final TaskCompletionSource taskCompletionSource) {
        ((IIdentityCredentialService) identityCredentialClientImpl.getService()).signalCredentialState(new IdentityCredentialBaseCallbacks() { // from class: com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient$signalCredentialState$1$callback$1
            @Override // com.google.android.gms.identitycredentials.internal.IdentityCredentialBaseCallbacks, com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks
            public void onSignalCredentialState(Status status, SignalCredentialStateResponse signalCredentialStateResponse) {
                j.f(status, "status");
                TaskUtil.setResultOrApiException(status, signalCredentialStateResponse, taskCompletionSource);
            }
        }, signalCredentialStateRequest, com.google.android.gms.internal.identity_credentials.zzh.zza(identityCredentialClientImpl.getContext()));
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<ClearCreationOptionsResponse> clearCreationOptions(final ClearCreationOptionsRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzd).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzc
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.clearCreationOptions$lambda$3(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32714).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<ClearCredentialStateResponse> clearCredentialState(final ClearCredentialStateRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zze).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzh
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.clearCredentialState$lambda$12(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32708).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<ClearRegistryResponse> clearRegistry(final ClearRegistryRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzc).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzd
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.clearRegistry$lambda$4(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32703).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<CreateCredentialHandle> createCredential(final CreateCredentialRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzf).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzg
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.createCredential$lambda$8(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32704).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<PendingGetCredentialHandle> getCredential(final GetCredentialRequest request) {
        j.f(request, "request");
        Task taskDoRead = doRead(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zza).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzj
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.getCredential$lambda$0(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32701).build());
        j.e(taskDoRead, "doRead(...)");
        return taskDoRead;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<PendingImportCredentialsHandle> importCredentials(final ImportCredentialsRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzi).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zze
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.importCredentials$lambda$5(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32706).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<RegisterCreationOptionsResponse> registerCreationOptions(final RegisterCreationOptionsRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzb).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzb
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.registerCreationOptions$lambda$2(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32707).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<RegistrationResponse> registerCredentials(final RegistrationRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzb).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zza
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.registerCredentials$lambda$1(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32702).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<RegisterExportResponse> registerExport(final RegisterExportRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzh).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzf
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.registerExport$lambda$6(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32705).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.identitycredentials.IdentityCredentialClient
    public Task<SignalCredentialStateResponse> signalCredentialState(final SignalCredentialStateRequest request) {
        j.f(request, "request");
        Task taskDoWrite = doWrite(TaskApiCall.builder().setFeatures(com.google.android.gms.internal.identity_credentials.zze.zzj).run(new RemoteCall() { // from class: com.google.android.gms.identitycredentials.internal.zzi
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                InternalIdentityCredentialClient.signalCredentialState$lambda$13(request, (IdentityCredentialClientImpl) obj, (TaskCompletionSource) obj2);
            }
        }).setMethodKey(32709).build());
        j.e(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }
}
