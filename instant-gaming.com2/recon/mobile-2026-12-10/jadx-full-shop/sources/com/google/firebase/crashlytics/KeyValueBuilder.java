package com.google.firebase.crashlytics;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyValueBuilder {
    private final CustomKeysAndValues.Builder builder;

    private KeyValueBuilder(CustomKeysAndValues.Builder builder) {
        this.builder = builder;
    }

    public final CustomKeysAndValues build$com_google_firebase_firebase_crashlytics() {
        CustomKeysAndValues customKeysAndValuesBuild = this.builder.build();
        j.e(customKeysAndValuesBuild, "build(...)");
        return customKeysAndValuesBuild;
    }

    public final void key(String key, boolean z10) {
        j.f(key, "key");
        this.builder.putBoolean(key, z10);
    }

    public final void key(String key, double d10) {
        j.f(key, "key");
        this.builder.putDouble(key, d10);
    }

    public KeyValueBuilder() {
        this(new CustomKeysAndValues.Builder());
    }

    public final void key(String key, float f10) {
        j.f(key, "key");
        this.builder.putFloat(key, f10);
    }

    public final void key(String key, int i10) {
        j.f(key, "key");
        this.builder.putInt(key, i10);
    }

    public final void key(String key, long j10) {
        j.f(key, "key");
        this.builder.putLong(key, j10);
    }

    public final void key(String key, String value) {
        j.f(key, "key");
        j.f(value, "value");
        this.builder.putString(key, value);
    }
}
