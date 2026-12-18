package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zzvb extends zztf {
    private final zzafc zza;

    public zzvb(zzafc zzafcVar) {
        this.zza = zzafcVar;
    }

    @Override // com.google.android.gms.internal.measurement.zztf
    public final ListenableFuture zza(final IOException iOException, zztg zztgVar) {
        return !(iOException.getCause() instanceof zzaeh) ? t.f(iOException) : t.c(zztgVar.zza(t.g(this.zza)), IOException.class, new i() { // from class: com.google.android.gms.internal.measurement.zzva
            @Override // com.google.common.util.concurrent.i
            public final /* synthetic */ ListenableFuture apply(Object obj) throws IOException {
                IOException iOException2 = iOException;
                iOException2.addSuppressed((IOException) obj);
                throw iOException2;
            }
        }, a0.a());
    }
}
