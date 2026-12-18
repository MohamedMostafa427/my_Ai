package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.Preconditions;
import com.google.firebase.sessions.dagger.internal.Provider;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Blocking"})
@DaggerGenerated
public final class FirebaseSessionsComponent_MainModule_Companion_SessionDataStoreFactory implements Factory<androidx.datastore.core.g> {
    private final Provider<Context> appContextProvider;
    private final Provider<kotlin.coroutines.d> blockingDispatcherProvider;
    private final Provider<SessionDataSerializer> sessionDataSerializerProvider;

    private FirebaseSessionsComponent_MainModule_Companion_SessionDataStoreFactory(Provider<Context> provider, Provider<kotlin.coroutines.d> provider2, Provider<SessionDataSerializer> provider3) {
        this.appContextProvider = provider;
        this.blockingDispatcherProvider = provider2;
        this.sessionDataSerializerProvider = provider3;
    }

    public static FirebaseSessionsComponent_MainModule_Companion_SessionDataStoreFactory create(Provider<Context> provider, Provider<kotlin.coroutines.d> provider2, Provider<SessionDataSerializer> provider3) {
        return new FirebaseSessionsComponent_MainModule_Companion_SessionDataStoreFactory(provider, provider2, provider3);
    }

    public static androidx.datastore.core.g sessionDataStore(Context context, kotlin.coroutines.d dVar, SessionDataSerializer sessionDataSerializer) {
        return (androidx.datastore.core.g) Preconditions.checkNotNullFromProvides(FirebaseSessionsComponent.MainModule.Companion.sessionDataStore(context, dVar, sessionDataSerializer));
    }

    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, y7.a
    public androidx.datastore.core.g get() {
        return sessionDataStore((Context) this.appContextProvider.get(), (kotlin.coroutines.d) this.blockingDispatcherProvider.get(), (SessionDataSerializer) this.sessionDataSerializerProvider.get());
    }
}
