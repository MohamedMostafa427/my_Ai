package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
