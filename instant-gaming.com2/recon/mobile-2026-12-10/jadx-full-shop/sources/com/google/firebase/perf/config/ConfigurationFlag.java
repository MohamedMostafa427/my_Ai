package com.google.firebase.perf.config;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class ConfigurationFlag<T> {
    ConfigurationFlag() {
    }

    protected abstract T getDefault();

    protected T getDefaultOnRcFetchFail() {
        return getDefault();
    }

    String getDeviceCacheFlag() {
        return null;
    }

    String getMetadataFlag() {
        return null;
    }

    String getRemoteConfigFlag() {
        return null;
    }
}
