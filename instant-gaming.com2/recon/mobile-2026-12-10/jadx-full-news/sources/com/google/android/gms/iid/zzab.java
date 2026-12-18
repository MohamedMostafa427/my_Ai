package com.google.android.gms.iid;

import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes.dex */
final class zzab extends zzz<Bundle> {
    zzab(int i10, int i11, Bundle bundle) {
        super(i10, 1, bundle);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.iid.zzz
    final void zzh(Bundle bundle) {
        Object bundle2 = bundle.getBundle(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            new StringBuilder(String.valueOf(this).length() + 16 + String.valueOf(bundle2).length());
        }
        this.zzcq.setResult((T) bundle2);
    }

    @Override // com.google.android.gms.iid.zzz
    final boolean zzw() {
        return false;
    }
}
