package com.google.android.gms.common.moduleinstall.internal;

import android.os.IInterface;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface zae extends IInterface {
    void zab(Status status, ModuleAvailabilityResponse moduleAvailabilityResponse);

    void zac(Status status, ModuleInstallResponse moduleInstallResponse);

    void zad(Status status, ModuleInstallIntentResponse moduleInstallIntentResponse);

    void zae(Status status);
}
