package com.google.android.gms.internal.measurement;

import com.google.common.base.n;
import com.google.common.util.concurrent.a0;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
