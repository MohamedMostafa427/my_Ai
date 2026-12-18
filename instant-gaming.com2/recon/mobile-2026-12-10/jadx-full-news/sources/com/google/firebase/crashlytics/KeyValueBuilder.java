package com.google.firebase.crashlytics;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyValueBuilder {
    private final CustomKeysAndValues.Builder builder;

    private KeyValueBuilder(CustomKeysAndValues.Builder builder) {
        this.builder = builder;
    }

    public final CustomKeysAndValues build$com_google_firebase_firebase_crashlytics() {
        CustomKeysAndValues customKeysAndValuesBuild = this.builder.build();
        k.e(customKeysAndValuesBuild, "build(...)");
        return customKeysAndValuesBuild;
    }

    public final void key(String key, boolean z10) {
        k.f(key, "key");
        this.builder.putBoolean(key, z10);
    }

    public final void key(String key, double d10) {
        k.f(key, "key");
        this.builder.putDouble(key, d10);
    }

    public KeyValueBuilder() {
        this(new CustomKeysAndValues.Builder());
    }

    public final void key(String key, float f10) {
        k.f(key, "key");
        this.builder.putFloat(key, f10);
    }

    public final void key(String key, int i10) {
        k.f(key, "key");
        this.builder.putInt(key, i10);
    }

    public final void key(String key, long j10) {
        k.f(key, "key");
        this.builder.putLong(key, j10);
    }

    public final void key(String key, String value) {
        k.f(key, "key");
        k.f(value, "value");
        this.builder.putString(key, value);
    }
}
