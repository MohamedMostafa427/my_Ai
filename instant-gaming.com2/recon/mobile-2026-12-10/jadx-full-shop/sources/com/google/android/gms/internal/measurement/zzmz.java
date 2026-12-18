package com.google.android.gms.internal.measurement;

import com.google.common.base.Suppliers;
import com.google.common.base.n;
import com.google.common.hash.f;
import com.google.common.io.BaseEncoding;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmz {
    private final BaseEncoding zza = BaseEncoding.a();
    private final n zzb;
    private final n zzc;

    public zzmz(final zzacr zzacrVar, final String str, String str2) {
        this.zzb = Suppliers.a(new n() { // from class: com.google.android.gms.internal.measurement.zzmy
            @Override // com.google.common.base.n
            public final /* synthetic */ Object get() {
                return this.zza.zzb(zzacrVar);
            }
        });
        final String str3 = "";
        this.zzc = Suppliers.a(new n(str, str3) { // from class: com.google.android.gms.internal.measurement.zzmx
            private final /* synthetic */ String zzb;
            private final /* synthetic */ String zzc = "";

            @Override // com.google.common.base.n
            public final /* synthetic */ Object get() {
                return this.zza.zzc(this.zzb, this.zzc);
            }
        });
    }

    public final File zza() {
        String str = (String) this.zzb.get();
        String str2 = (String) this.zzc.get();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3);
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append(".pb");
        return new File(sb.toString());
    }

    final /* synthetic */ String zzb(zzacr zzacrVar) {
        return this.zza.b(zzacrVar.zzm());
    }

    final /* synthetic */ String zzc(String str, String str2) {
        return this.zza.b(f.a().a().a(str.getBytes()).b((byte) 0).a("".getBytes()).c().a());
    }
}
