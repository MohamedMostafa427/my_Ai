package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.util.Pair;
import com.google.common.base.j;
import com.google.common.base.m;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.a0;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.t;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class zztt {
    private final ConcurrentMap zza = new ConcurrentHashMap();
    private final Executor zzb;
    private final zzru zzc;
    private final i zzd;
    private final Map zze;
    private final zzvc zzf;

    zztt(Executor executor, zzru zzruVar, zzvc zzvcVar, Map map, zzvf zzvfVar) {
        this.zzb = (Executor) j.j(executor);
        this.zzc = (zzru) j.j(zzruVar);
        this.zzf = (zzvc) j.j(zzvcVar);
        Map map2 = (Map) j.j(map);
        this.zze = map2;
        j.d(!map2.isEmpty());
        this.zzd = zzts.zza;
    }

    public final zztp zza(zztr zztrVar) {
        zztr zztrVar2;
        ConcurrentMap concurrentMap = this.zza;
        Uri uriZza = zztrVar.zza();
        Pair pairCreate = (Pair) concurrentMap.get(uriZza);
        if (pairCreate == null) {
            Uri uriZza2 = zztrVar.zza();
            j.g(uriZza2.isHierarchical(), "Uri must be hierarchical: %s", uriZza2);
            String strE = m.e(uriZza2.getLastPathSegment());
            int iLastIndexOf = strE.lastIndexOf(46);
            j.g((iLastIndexOf == -1 ? "" : strE.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", uriZza2);
            j.e(true, "Proto schema cannot be null");
            j.e(zztrVar.zzc() != null, "Handler cannot be null");
            zzuw zzuwVar = (zzuw) this.zze.get("singleproc");
            j.g(zzuwVar != null, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
            String strE2 = m.e(zztrVar.zza().getLastPathSegment());
            int iLastIndexOf2 = strE2.lastIndexOf(46);
            if (iLastIndexOf2 != -1) {
                strE2 = strE2.substring(0, iLastIndexOf2);
            }
            String str = strE2;
            ListenableFuture listenableFutureM = t.m(t.g(zztrVar.zza()), this.zzd, a0.a());
            Executor executor = this.zzb;
            zzru zzruVar = this.zzc;
            zzti zztiVar = zzti.ALLOWED;
            zztrVar2 = zztrVar;
            zztp zztpVar = new zztp(zzuwVar.zzb(zztrVar2, str, executor, zzruVar, zztiVar), this.zzf, listenableFutureM, false, zzuwVar.zza(zztiVar));
            ImmutableList immutableListZzd = zztrVar2.zzd();
            if (!immutableListZzd.isEmpty()) {
                zztpVar.zza(zzto.zza(immutableListZzd, executor));
            }
            pairCreate = Pair.create(zztpVar, zztrVar2);
            Pair pair = (Pair) concurrentMap.putIfAbsent(uriZza, pairCreate);
            if (pair != null) {
                pairCreate = pair;
            }
        } else {
            zztrVar2 = zztrVar;
        }
        zztp zztpVar2 = (zztp) pairCreate.first;
        zztr zztrVar3 = (zztr) pairCreate.second;
        if (zztrVar2.equals(zztrVar3)) {
            return zztpVar2;
        }
        String strC = m.c("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", zztrVar2.zzb().getClass().getSimpleName(), zztrVar2.zza());
        j.g(zztrVar2.zza().equals(zztrVar3.zza()), strC, "uri");
        j.g(zztrVar2.zzb().equals(zztrVar3.zzb()), strC, "schema");
        j.g(zztrVar2.zzc().equals(zztrVar3.zzc()), strC, "handler");
        j.g(zztrVar2.zzd().equals(zztrVar3.zzd()), strC, "migrations");
        j.g(zztrVar2.zze().equals(zztrVar3.zze()), strC, "variantConfig");
        j.g(zztrVar2.zzf() == zztrVar3.zzf(), strC, "useGeneratedExtensionRegistry");
        zztrVar3.zzg();
        j.g(true, strC, "enableTracing");
        throw new IllegalArgumentException(m.c(strC, "unknown"));
    }
}
