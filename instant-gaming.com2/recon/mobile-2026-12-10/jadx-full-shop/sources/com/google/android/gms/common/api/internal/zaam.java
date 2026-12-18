package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zaam extends zaaq {
    final /* synthetic */ zaar zaa;
    private final ArrayList zac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaam(zaar zaarVar, ArrayList arrayList) {
        super(zaarVar, null);
        Objects.requireNonNull(zaarVar);
        this.zaa = zaarVar;
        this.zac = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.zaaq
    public final void zaa() {
        zaar zaarVar = this.zaa;
        zaarVar.zar().zag.zad = zaarVar.zap();
        ArrayList arrayList = this.zac;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Api.Client) arrayList.get(i10)).getRemoteService(zaarVar.zax(), zaarVar.zar().zag.zad);
        }
    }
}
