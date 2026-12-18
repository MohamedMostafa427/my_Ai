package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzsj implements Closeable {
    private final Closeable zza;

    private zzsj(Closeable closeable) {
        this.zza = closeable;
    }

    public static zzsj zza(Closeable closeable) {
        return new zzsj(closeable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Closeable closeable = this.zza;
        if (closeable != null) {
            closeable.close();
        }
    }

    public final Closeable zzb() {
        return this.zza;
    }
}
