package com.google.firebase.perf.v1;

import com.google.protobuf.k0;
import com.google.protobuf.l0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
