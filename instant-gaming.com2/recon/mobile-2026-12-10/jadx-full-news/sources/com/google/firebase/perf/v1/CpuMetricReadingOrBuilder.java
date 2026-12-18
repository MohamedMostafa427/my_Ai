package com.google.firebase.perf.v1;

import com.google.protobuf.k0;
import com.google.protobuf.l0;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface CpuMetricReadingOrBuilder extends l0 {
    long getClientTimeUs();

    @Override // com.google.protobuf.l0
    /* synthetic */ k0 getDefaultInstanceForType();

    long getSystemTimeUs();

    long getUserTimeUs();

    boolean hasClientTimeUs();

    boolean hasSystemTimeUs();

    boolean hasUserTimeUs();

    @Override // com.google.protobuf.l0
    /* synthetic */ boolean isInitialized();
}
