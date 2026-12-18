package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzabh {
    private final int zza;
    private final zzza zzb;

    protected zzabh(zzza zzzaVar, int i10) {
        if (zzzaVar == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i10 >= 0) {
            this.zza = i10;
            this.zzb = zzzaVar;
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 15);
            sb.append("invalid index: ");
            sb.append(i10);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    protected abstract void zzb(zzabi zzabiVar, Object obj);

    public final int zzc() {
        return this.zza;
    }

    protected final zzza zzd() {
        return this.zzb;
    }

    public final void zze(zzabi zzabiVar, Object[] objArr) {
        int i10 = this.zza;
        if (i10 >= objArr.length) {
            zzabiVar.zze();
            return;
        }
        Object obj = objArr[i10];
        if (obj != null) {
            zzb(zzabiVar, obj);
        } else {
            zzabiVar.zzf();
        }
    }
}
