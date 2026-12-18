package com.google.firebase.messaging;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.cloudmessaging.CloudMessaging;
import com.google.android.gms.cloudmessaging.CloudMessagingClient;
import com.google.android.gms.cloudmessaging.RegisterRequest;
import com.google.android.gms.cloudmessaging.UnregisterRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class GmsRegistrationClient {
    private static final int GMS_VERSION_Y2026W12 = 261200000;
    static final String MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED = "firebase_messaging_installation_id_enabled";
    private final FirebaseApp app;
    private final CloudMessagingClient client;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final GmsRpc gmsRpc;
    private final Metadata metadata;

    GmsRegistrationClient(Context context, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, GmsRpc gmsRpc, Metadata metadata) {
        this(firebaseApp, firebaseInstallationsApi, gmsRpc, CloudMessaging.getClient(context), metadata);
    }

    public static /* synthetic */ Task a(GmsRegistrationClient gmsRegistrationClient, Task task) {
        gmsRegistrationClient.getClass();
        return !task.isSuccessful() ? Tasks.forException(gmsRegistrationClient.getException(task)) : Tasks.forResult(null);
    }

    public static /* synthetic */ Task b(GmsRegistrationClient gmsRegistrationClient, ExecutorService executorService, Task task) {
        gmsRegistrationClient.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(gmsRegistrationClient.getException(task));
        }
        final String str = (String) task.getResult();
        return gmsRegistrationClient.registerOverV1Async(str).continueWith(executorService, new Continuation() { // from class: com.google.firebase.messaging.f0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return GmsRegistrationClient.e(str, task2);
            }
        });
    }

    public static /* synthetic */ Task c(final GmsRegistrationClient gmsRegistrationClient, ExecutorService executorService, Task task) {
        gmsRegistrationClient.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(gmsRegistrationClient.getException(task));
        }
        final String str = (String) task.getResult();
        return gmsRegistrationClient.firebaseInstallations.getToken(false).continueWithTask(executorService, new Continuation() { // from class: com.google.firebase.messaging.e0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return GmsRegistrationClient.d(this.f12022a, str, task2);
            }
        });
    }

    public static /* synthetic */ Task d(GmsRegistrationClient gmsRegistrationClient, String str, Task task) {
        gmsRegistrationClient.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(gmsRegistrationClient.getException(task));
        }
        String token = ((InstallationTokenResult) task.getResult()).getToken();
        return gmsRegistrationClient.client.unregister(new UnregisterRequest(Metadata.getDefaultSenderId(gmsRegistrationClient.app), gmsRegistrationClient.app.getOptions().getApiKey(), str, token));
    }

    public static /* synthetic */ String e(String str, Task task) throws ExecutionException {
        if (!task.isSuccessful()) {
            throw new ExecutionException(task.getException());
        }
        String str2 = (String) task.getResult();
        if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
            throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
        }
        return str;
    }

    public static /* synthetic */ Task f(GmsRegistrationClient gmsRegistrationClient, String str, Task task) {
        gmsRegistrationClient.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(gmsRegistrationClient.getException(task));
        }
        String token = ((InstallationTokenResult) task.getResult()).getToken();
        String apiKey = gmsRegistrationClient.app.getOptions().getApiKey();
        return gmsRegistrationClient.client.register(new RegisterRequest(Metadata.getDefaultSenderId(gmsRegistrationClient.app), gmsRegistrationClient.app.getOptions().getApplicationId(), apiKey, str, token, "22.0.1"));
    }

    private Exception getException(Task<?> task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    private boolean haveV1RegistrationSupport() {
        return this.metadata.getGmsVersionCode() >= GMS_VERSION_Y2026W12;
    }

    private Task<String> registerOverV1Async(final String str) {
        return this.firebaseInstallations.getToken(false).continueWithTask(FcmExecutors.newNetworkIOExecutor(), new Continuation() { // from class: com.google.firebase.messaging.g0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.f(this.f12026a, str, task);
            }
        });
    }

    private Task<Void> unregisterOverV1Async() {
        final ExecutorService executorServiceNewNetworkIOExecutor = FcmExecutors.newNetworkIOExecutor();
        return this.firebaseInstallations.getId().continueWithTask(executorServiceNewNetworkIOExecutor, new Continuation() { // from class: com.google.firebase.messaging.c0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.c(this.f12014a, executorServiceNewNetworkIOExecutor, task);
            }
        });
    }

    public boolean isV1RegistrationEnabled() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context applicationContext = this.app.getApplicationContext();
        try {
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)).metaData) == null || !bundle.containsKey(MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED)) {
                return false;
            }
            return applicationInfo.metaData.getBoolean(MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED);
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public Task<String> register() {
        boolean zIsV1RegistrationEnabled = isV1RegistrationEnabled();
        if (!zIsV1RegistrationEnabled || !haveV1RegistrationSupport()) {
            return this.gmsRpc.getToken(zIsV1RegistrationEnabled);
        }
        final ExecutorService executorServiceNewNetworkIOExecutor = FcmExecutors.newNetworkIOExecutor();
        return this.firebaseInstallations.getId().continueWithTask(executorServiceNewNetworkIOExecutor, new Continuation() { // from class: com.google.firebase.messaging.b0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.b(this.f12012a, executorServiceNewNetworkIOExecutor, task);
            }
        });
    }

    public Task<?> unregister() {
        boolean zIsV1RegistrationEnabled = isV1RegistrationEnabled();
        if (!zIsV1RegistrationEnabled || !haveV1RegistrationSupport()) {
            return this.gmsRpc.deleteToken(zIsV1RegistrationEnabled);
        }
        return unregisterOverV1Async().continueWithTask(FcmExecutors.newNetworkIOExecutor(), new Continuation() { // from class: com.google.firebase.messaging.d0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.a(this.f12018a, task);
            }
        });
    }

    GmsRegistrationClient(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, GmsRpc gmsRpc, CloudMessagingClient cloudMessagingClient, Metadata metadata) {
        this.client = cloudMessagingClient;
        this.app = firebaseApp;
        this.firebaseInstallations = firebaseInstallationsApi;
        this.gmsRpc = gmsRpc;
        this.metadata = metadata;
    }
}
