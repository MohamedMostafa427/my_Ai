package com.google.firebase.sessions.settings;

import androidx.datastore.core.g;
import com.google.firebase.sessions.TimeProvider;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.Provider;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import kotlin.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class SettingsCacheImpl_Factory implements Factory<SettingsCacheImpl> {
    private final Provider<d> backgroundDispatcherProvider;
    private final Provider<g> sessionConfigsDataStoreProvider;
    private final Provider<TimeProvider> timeProvider;

    private SettingsCacheImpl_Factory(Provider<d> provider, Provider<TimeProvider> provider2, Provider<g> provider3) {
        this.backgroundDispatcherProvider = provider;
        this.timeProvider = provider2;
        this.sessionConfigsDataStoreProvider = provider3;
    }

    public static SettingsCacheImpl_Factory create(Provider<d> provider, Provider<TimeProvider> provider2, Provider<g> provider3) {
        return new SettingsCacheImpl_Factory(provider, provider2, provider3);
    }

    public static SettingsCacheImpl newInstance(d dVar, TimeProvider timeProvider, g gVar) {
        return new SettingsCacheImpl(dVar, timeProvider, gVar);
    }

    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, y7.a
    public SettingsCacheImpl get() {
        return newInstance((d) this.backgroundDispatcherProvider.get(), (TimeProvider) this.timeProvider.get(), (g) this.sessionConfigsDataStoreProvider.get());
    }
}
