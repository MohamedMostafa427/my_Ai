package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zaal extends zaaq {
    final /* synthetic */ zaar zaa;
    private final Map zac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaal(zaar zaarVar, Map map) {
        super(zaarVar, null);
        Objects.requireNonNull(zaarVar);
        this.zaa = zaarVar;
        this.zac = map;
    }

    @Override // com.google.android.gms.common.api.internal.zaaq
    public final void zaa() {
        zaar zaarVar = this.zaa;
        com.google.android.gms.common.internal.zao zaoVar = new com.google.android.gms.common.internal.zao(zaarVar.zau());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map map = this.zac;
        for (Api.Client client : map.keySet()) {
            if (!client.requiresGooglePlayServices() || ((zaai) map.get(client)).zaa()) {
                arrayList2.add(client);
            } else {
                arrayList.add(client);
            }
        }
        int i10 = 0;
        int iZaa = -1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i10 < size) {
                iZaa = zaoVar.zaa(zaarVar.zat(), (Api.Client) arrayList.get(i10));
                i10++;
                if (iZaa != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i10 < size2) {
                iZaa = zaoVar.zaa(zaarVar.zat(), (Api.Client) arrayList2.get(i10));
                i10++;
                if (iZaa == 0) {
                    break;
                }
            }
        }
        if (iZaa != 0) {
            zaarVar.zar().zar(new zaaj(this, zaarVar, new ConnectionResult(iZaa, null)));
            return;
        }
        if (zaarVar.zaw() && zaarVar.zav() != null) {
            zaarVar.zav().zad();
        }
        for (Api.Client client2 : map.keySet()) {
            BaseGmsClient.ConnectionProgressReportCallbacks connectionProgressReportCallbacks = (BaseGmsClient.ConnectionProgressReportCallbacks) map.get(client2);
            if (!client2.requiresGooglePlayServices() || zaoVar.zaa(zaarVar.zat(), client2) == 0) {
                client2.connect(connectionProgressReportCallbacks);
            } else {
                zaarVar.zar().zar(new zaak(this, zaarVar, connectionProgressReportCallbacks));
            }
        }
    }
}
