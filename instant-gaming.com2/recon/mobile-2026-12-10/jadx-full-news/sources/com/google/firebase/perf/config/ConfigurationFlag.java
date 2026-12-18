package com.google.firebase.perf.config;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
