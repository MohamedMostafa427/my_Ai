package com.android.installreferrer.api;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class ReferrerDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f6599a;

    public ReferrerDetails(Bundle bundle) {
        this.f6599a = bundle;
    }

    public String a() {
        return this.f6599a.getString("install_referrer");
    }
}
