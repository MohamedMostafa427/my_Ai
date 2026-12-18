package com.google.android.gms.internal.measurement;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.InputStream;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzna implements zzrt {
    private final boolean zza;

    public zzna(boolean z10) {
        this.zza = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzrt
    public final /* bridge */ /* synthetic */ Object zza(zzrs openContext) {
        zznd zzndVarZzb;
        j.f(openContext, "openContext");
        InputStream inputStreamZzc = zzst.zzc(openContext);
        try {
            boolean z10 = this.zza;
            int i10 = BlockstoreClient.MAX_SIZE;
            if (z10) {
                if (inputStreamZzc instanceof zzsf) {
                    long length = ((zzsf) inputStreamZzc).zza().length();
                    if (length == 0) {
                        i10 = UserVerificationMethods.USER_VERIFY_NONE;
                    } else if (length < 4096) {
                        i10 = (int) length;
                    }
                }
                zzndVarZzb = zznd.zzb(zzacv.zzM(inputStreamZzc, i10), true);
                j.e(zzndVarZzb, "parseFrom(...)");
            } else {
                zzndVarZzb = zznd.zzb(zzacv.zzM(inputStreamZzc, BlockstoreClient.MAX_SIZE), false);
                j.e(zzndVarZzb, "parseFrom(...)");
            }
            j8.b.a(inputStreamZzc, null);
            return zzndVarZzb;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j8.b.a(inputStreamZzc, th);
                throw th2;
            }
        }
    }
}
