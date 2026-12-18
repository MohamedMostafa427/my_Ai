package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.util.concurrent.a0;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzlp implements n {
    static final /* synthetic */ zzlp zza = new zzlp();

    private /* synthetic */ zzlp() {
    }

    @Override // com.google.common.base.n
    public final /* synthetic */ Object get() {
        int i10 = zzlk.zza;
        return a0.b(Executors.newSingleThreadScheduledExecutor(zzlo.zza));
    }
}
