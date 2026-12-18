package com.google.android.gms.identitycredentials.provider;

import android.app.PendingIntent;
import com.google.android.gms.identitycredentials.CreateCredentialException;
import com.google.android.gms.identitycredentials.CreateCredentialResponse;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface CreateCredentialCallback {
    void onConditionalCreateResult(CreateCredentialResponse createCredentialResponse, PendingIntent pendingIntent);

    void onError(CreateCredentialException createCredentialException);
}
