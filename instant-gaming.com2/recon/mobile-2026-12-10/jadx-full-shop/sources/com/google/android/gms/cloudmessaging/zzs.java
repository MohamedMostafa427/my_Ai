package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzs {
    final int zza;
    final TaskCompletionSource zzb = new TaskCompletionSource();
    final int zzc;
    final Bundle zzd;

    zzs(int i10, int i11, Bundle bundle) {
        this.zza = i10;
        this.zzc = i11;
        this.zzd = bundle;
    }

    public final String toString() {
        int i10 = this.zzc;
        int length = String.valueOf(i10).length();
        int i11 = this.zza;
        int length2 = String.valueOf(i11).length();
        boolean zZza = zza();
        StringBuilder sb = new StringBuilder(length + 19 + length2 + 8 + String.valueOf(zZza).length() + 1);
        sb.append("Request { what=");
        sb.append(i10);
        sb.append(" id=");
        sb.append(i11);
        sb.append(" oneWay=");
        sb.append(zZza);
        sb.append("}");
        return sb.toString();
    }

    abstract boolean zza();

    abstract void zzb(Bundle bundle);

    final void zzc(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(toString().length() + 16 + String.valueOf(obj).length());
        }
        this.zzb.setResult(obj);
    }

    final void zzd(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(toString().length() + 14 + zztVar.toString().length());
        }
        this.zzb.setException(zztVar);
    }
}
