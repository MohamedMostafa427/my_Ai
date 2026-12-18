package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpu {
    public static final /* synthetic */ int zza = 0;
    private static final zzvb zzb = new zzvb(zznu.zzb());
    private static final Object zzc = new Object();
    private static volatile zztt zzd = null;

    static ListenableFuture zza(zzlk zzlkVar, final String str, String str2) {
        zztq zztqVarZzh = zztr.zzh();
        zzrz zzrzVarZza = zzsa.zza(zzlkVar.zzc());
        zzrzVarZza.zzb("phenotype");
        zzrzVarZza.zzc("all_accounts.pb");
        zztqVarZzh.zza(zzrzVarZza.zzd());
        zztqVarZzh.zzb(zznu.zzb());
        zztqVarZzh.zzc(zzb);
        zztqVarZzh.zzf(false);
        zztr zztrVarZzg = zztqVarZzh.zzg();
        zztt zzttVarZzd = zzd;
        if (zzttVarZzd == null) {
            synchronized (zzc) {
                try {
                    zzttVarZzd = zzd;
                    if (zzttVarZzd == null) {
                        zztu zztuVar = new zztu();
                        zztuVar.zza(zzlkVar.zzg());
                        zztuVar.zzb(zzlkVar.zzi());
                        zztuVar.zzc(zzui.zza());
                        zzttVarZzd = zztuVar.zzd();
                        zzd = zzttVarZzd;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        final String str3 = "";
        return zzttVarZzd.zza(zztrVarZzg).zzb(new com.google.common.base.c(str, str3) { // from class: com.google.android.gms.internal.measurement.zzpt
            private final /* synthetic */ String zza;

            @Override // com.google.common.base.c
            public final /* synthetic */ Object apply(Object obj) {
                zznu zznuVar = (zznu) obj;
                int i10 = zzpu.zza;
                String str4 = this.zza;
                zznq zznqVar = (zznq) zznuVar.zza(str4, zznr.zzb()).zzco();
                if (!zznqVar.zza().contains("")) {
                    zznqVar.zzb("");
                }
                zznt zzntVar = (zznt) zznuVar.zzco();
                zznqVar.zzc("");
                zzntVar.zza(str4, (zznr) zznqVar.zzbd());
                return (zznu) zzntVar.zzbd();
            }
        }, zzlkVar.zzg());
    }
}
