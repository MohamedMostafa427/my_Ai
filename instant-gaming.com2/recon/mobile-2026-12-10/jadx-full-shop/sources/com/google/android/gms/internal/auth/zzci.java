package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.t;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
