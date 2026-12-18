package com.google.android.gms.iid;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
abstract class zzz<T> {
    final int what;
    final int zzcp;
    final TaskCompletionSource<T> zzcq = new TaskCompletionSource<>();
    final Bundle zzcr;

    zzz(int i10, int i11, Bundle bundle) {
        this.zzcp = i10;
        this.what = i11;
        this.zzcr = bundle;
    }

    public String toString() {
        int i10 = this.what;
        int i11 = this.zzcp;
        zzw();
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i10);
        sb.append(" id=");
        sb.append(i11);
        sb.append(" oneWay=false}");
        return sb.toString();
    }

    final void zzd(zzaa zzaaVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(this).length() + 14 + String.valueOf(zzaaVar).length());
        }
        this.zzcq.setException(zzaaVar);
    }

    abstract void zzh(Bundle bundle);

    abstract boolean zzw();
}
