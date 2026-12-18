package com.google.android.gms.identitycredentials.provider;

import android.app.PendingIntent;
import com.google.android.gms.identitycredentials.CreateCredentialException;
import com.google.android.gms.identitycredentials.CreateCredentialResponse;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface CreateCredentialCallback {
    void onConditionalCreateResult(CreateCredentialResponse createCredentialResponse, PendingIntent pendingIntent);

    void onError(CreateCredentialException createCredentialException);
}
