package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.t;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzci {
    private final t zza;

    zzci(t tVar) {
        this.zza = tVar;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        t tVar;
        if (uri != null) {
            tVar = (t) this.zza.get(uri.toString());
        } else {
            tVar = null;
        }
        if (tVar == null) {
            return null;
        }
        return (String) tVar.get("".concat(str3));
    }
}
