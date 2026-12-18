package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zzzz extends zzaaa {
    private final Map zza;

    /* synthetic */ zzzz(zzzj zzzjVar, zzzj zzzjVar2, byte[] bArr) {
        super(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzd(linkedHashMap, zzzjVar);
        zzd(linkedHashMap, zzzjVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((zzyl) entry.getKey()).zzf()) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.zza = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void zzd(Map map, zzzj zzzjVar) {
        for (int i10 = 0; i10 < zzzjVar.zza(); i10++) {
            zzyl zzylVarZzb = zzzjVar.zzb(i10);
            Object obj = map.get(zzylVarZzb);
            if (zzylVarZzb.zzf()) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(zzylVarZzb, arrayList);
                }
                arrayList.add(zzylVarZzb.zze(zzzjVar.zzc(i10)));
            } else {
                map.put(zzylVarZzb, zzylVarZzb.zze(zzzjVar.zzc(i10)));
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaaa
    public final void zza(zzzq zzzqVar, Object obj) {
        for (Map.Entry entry : this.zza.entrySet()) {
            zzyl zzylVar = (zzyl) entry.getKey();
            Object value = entry.getValue();
            if (zzylVar.zzf()) {
                zzzqVar.zzb(zzylVar, ((List) value).iterator(), obj);
            } else {
                zzzqVar.zza(zzylVar, value, obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaaa
    public final int zzb() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzaaa
    public final Set zzc() {
        return this.zza.keySet();
    }
}
