package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzvl extends AbstractFuture {
    private final int zza;

    zzvl(int i10) {
        this.zza = i10;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final boolean setFuture(ListenableFuture listenableFuture) {
        return super.setFuture(listenableFuture);
    }

    final /* synthetic */ int zza() {
        return this.zza;
    }
}
