package com.google.firebase.analytics;

import android.os.Bundle;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class ParametersBuilder {
    private final Bundle zza = new Bundle();

    public final Bundle getBundle() {
        return this.zza;
    }

    public final void param(String key, double d10) {
        k.f(key, "key");
        this.zza.putDouble(key, d10);
    }

    public final void param(String key, long j10) {
        k.f(key, "key");
        this.zza.putLong(key, j10);
    }

    public final void param(String key, Bundle value) {
        k.f(key, "key");
        k.f(value, "value");
        this.zza.putBundle(key, value);
    }

    public final void param(String key, String value) {
        k.f(key, "key");
        k.f(value, "value");
        this.zza.putString(key, value);
    }

    public final void param(String key, Bundle[] value) {
        k.f(key, "key");
        k.f(value, "value");
        this.zza.putParcelableArray(key, value);
    }
}
