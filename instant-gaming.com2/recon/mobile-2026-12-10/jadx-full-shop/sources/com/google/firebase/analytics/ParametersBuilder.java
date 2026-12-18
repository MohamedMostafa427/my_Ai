package com.google.firebase.analytics;

import android.os.Bundle;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class ParametersBuilder {
    private final Bundle zza = new Bundle();

    public final Bundle getBundle() {
        return this.zza;
    }

    public final void param(String key, double d10) {
        j.f(key, "key");
        this.zza.putDouble(key, d10);
    }

    public final void param(String key, long j10) {
        j.f(key, "key");
        this.zza.putLong(key, j10);
    }

    public final void param(String key, Bundle value) {
        j.f(key, "key");
        j.f(value, "value");
        this.zza.putBundle(key, value);
    }

    public final void param(String key, String value) {
        j.f(key, "key");
        j.f(value, "value");
        this.zza.putString(key, value);
    }

    public final void param(String key, Bundle[] value) {
        j.f(key, "key");
        j.f(value, "value");
        this.zza.putParcelableArray(key, value);
    }
}
