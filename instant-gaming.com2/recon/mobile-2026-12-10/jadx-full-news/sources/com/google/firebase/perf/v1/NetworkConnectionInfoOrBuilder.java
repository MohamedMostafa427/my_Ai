package com.google.firebase.perf.v1;

import com.google.protobuf.k0;
import com.google.protobuf.l0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface NetworkConnectionInfoOrBuilder extends l0 {
    @Override // com.google.protobuf.l0
    /* synthetic */ k0 getDefaultInstanceForType();

    NetworkConnectionInfo.MobileSubtype getMobileSubtype();

    NetworkConnectionInfo.NetworkType getNetworkType();

    boolean hasMobileSubtype();

    boolean hasNetworkType();

    @Override // com.google.protobuf.l0
    /* synthetic */ boolean isInitialized();
}
