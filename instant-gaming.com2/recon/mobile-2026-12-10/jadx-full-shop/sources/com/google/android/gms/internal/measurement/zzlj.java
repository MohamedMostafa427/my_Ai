package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.common.base.Optional;
import com.google.common.base.Suppliers;
import com.google.common.base.j;
import com.google.common.base.n;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzlj {
    private Context zza;
    private n zzb;
    private n zzc;
    private n zzd;
    private n zze;
    private n zzf;

    private zzlj() {
        throw null;
    }

    public final zzlj zza(Context context) {
        this.zza = context;
        return this;
    }

    public final zzlk zzb() {
        j.j(this.zza);
        if (this.zzb == null) {
            this.zzb = zzlk.zzf;
        }
        if (this.zzc == null) {
            final Context context = this.zza;
            int i10 = zzlk.zza;
            this.zzc = Suppliers.a(new n() { // from class: com.google.android.gms.internal.measurement.zzln
                @Override // com.google.common.base.n
                public final /* synthetic */ Object get() {
                    int i11 = zzlk.zza;
                    return new zzmn(zzjx.zza(context));
                }
            });
        }
        if (this.zzd == null) {
            this.zzd = new n() { // from class: com.google.android.gms.internal.measurement.zzli
                @Override // com.google.common.base.n
                public final /* synthetic */ Object get() {
                    return this.zza.zzc();
                }
            };
        }
        if (this.zze == null) {
            Context context2 = this.zza;
            int i11 = zzlk.zza;
            final ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, zzrx.zza(context2).zza(), new zzsd());
            this.zze = Suppliers.a(new n() { // from class: com.google.android.gms.internal.measurement.zzlm
                @Override // com.google.common.base.n
                public final /* synthetic */ Object get() {
                    int i12 = zzlk.zza;
                    return new zzru(arrayList);
                }
            });
        }
        if (this.zzf == null) {
            this.zzf = new n() { // from class: com.google.android.gms.internal.measurement.zzlh
                @Override // com.google.common.base.n
                public final /* synthetic */ Object get() {
                    return this.zza.zzd();
                }
            };
        }
        return new zzlk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }

    final /* synthetic */ Optional zzc() {
        return Optional.d(new zzqi(this.zzb, 10));
    }

    final /* synthetic */ Optional zzd() {
        Context context = this.zza;
        int i10 = zzlk.zza;
        try {
            return Optional.d(context.getPackageManager().getApplicationInfo("com.google.android.gms", 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return Optional.a();
        }
    }

    /* synthetic */ zzlj(byte[] bArr) {
    }
}
