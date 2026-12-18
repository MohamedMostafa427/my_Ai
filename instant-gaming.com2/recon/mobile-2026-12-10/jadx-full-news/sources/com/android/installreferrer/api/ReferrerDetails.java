package com.android.installreferrer.api;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ReferrerDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f6586a;

    public ReferrerDetails(Bundle bundle) {
        this.f6586a = bundle;
    }

    public String a() {
        return this.f6586a.getString("install_referrer");
    }
}
