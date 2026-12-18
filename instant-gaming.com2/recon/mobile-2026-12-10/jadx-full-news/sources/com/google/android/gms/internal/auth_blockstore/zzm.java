package com.google.android.gms.internal.auth_blockstore;

import android.os.IInterface;
import com.google.android.gms.auth.blockstore.RetrieveBytesResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface zzm extends IInterface {
    void zza(Status status, byte[] bArr);

    void zzb(Status status, RetrieveBytesResponse retrieveBytesResponse);
}
