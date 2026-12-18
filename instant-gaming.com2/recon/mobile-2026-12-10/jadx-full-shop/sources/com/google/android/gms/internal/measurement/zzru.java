package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.k;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class zzru {
    private final Map zza;
    private final Map zzb;
    private final List zzc;

    public zzru(List list) {
        zztc zztcVar;
        zzsx zzsxVar;
        List<zztc> list2 = Collections.EMPTY_LIST;
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzsx zzsxVar2 = (zzsx) it.next();
            if (!TextUtils.isEmpty(zzsxVar2.zzc()) && (zzsxVar = (zzsx) this.zza.put(zzsxVar2.zzc(), zzsxVar2)) != null) {
                String canonicalName = zzsxVar.getClass().getCanonicalName();
                String canonicalName2 = zzsxVar2.getClass().getCanonicalName();
                StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length());
                sb.append("Cannot override Backend ");
                sb.append(canonicalName);
                sb.append(" with ");
                sb.append(canonicalName2);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        for (zztc zztcVar2 : list2) {
            if (!TextUtils.isEmpty(zztcVar2.zza()) && (zztcVar = (zztc) this.zzb.put(zztcVar2.zza(), zztcVar2)) != null) {
                String canonicalName3 = zztcVar.getClass().getCanonicalName();
                String canonicalName4 = zztcVar2.getClass().getCanonicalName();
                StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName3).length() + 35 + String.valueOf(canonicalName4).length());
                sb2.append("Cannot to override Transform ");
                sb2.append(canonicalName3);
                sb2.append(" with ");
                sb2.append(canonicalName4);
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        this.zzc.addAll(list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final zzrs zze(Uri uri) throws zzsk {
        ImmutableList.a aVarP = ImmutableList.p();
        ImmutableList.a aVarP2 = ImmutableList.p();
        String encodedFragment = uri.getEncodedFragment();
        ImmutableList immutableListY = (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) ? ImmutableList.y() : ImmutableList.s(k.h("+").e().i(encodedFragment.substring(10)));
        int size = immutableListY.size();
        for (int i10 = 0; i10 < size; i10++) {
            aVarP2.a(zzsp.zza((String) immutableListY.get(i10)));
        }
        ImmutableList immutableListK = aVarP2.k();
        int size2 = immutableListK.size();
        for (int i11 = 0; i11 < size2; i11++) {
            String str = (String) immutableListK.get(i11);
            zztc zztcVar = (zztc) this.zzb.get(str);
            if (zztcVar == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + strValueOf.length());
                sb.append("Requested transform isn't registered: ");
                sb.append(str);
                sb.append(": ");
                sb.append(strValueOf);
                throw new zzsk(sb.toString());
            }
            aVarP.a(zztcVar);
        }
        ImmutableList immutableListH = aVarP.k().H();
        zzrr zzrrVar = new zzrr(null);
        String scheme = uri.getScheme();
        zzsx zzsxVar = (zzsx) this.zza.get(scheme);
        if (zzsxVar == null) {
            throw new zzsk(String.format("Requested backend isn't registered: %s", scheme));
        }
        zzrrVar.zza(zzsxVar);
        zzrrVar.zzc(this.zzc);
        zzrrVar.zzb(immutableListH);
        zzrrVar.zze(uri);
        if (!immutableListH.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                ListIterator<E> listIterator = immutableListH.listIterator(immutableListH.size());
                while (listIterator.hasPrevious()) {
                }
                arrayList.set(arrayList.size() - 1, str2);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        zzrrVar.zzd(uri);
        return new zzrs(zzrrVar);
    }

    public final Object zza(Uri uri, zzrt zzrtVar) {
        return zzrtVar.zza(zze(uri));
    }

    public final void zzb(Uri uri) throws zzsk {
        zzrs zzrsVarZze = zze(uri);
        zzrsVarZze.zza().zzk(zzrsVarZze.zzb());
    }

    public final boolean zzc(Uri uri) throws zzsk {
        zzrs zzrsVarZze = zze(uri);
        return zzrsVarZze.zza().zze(zzrsVarZze.zzb());
    }

    public final void zzd(Uri uri, Uri uri2) throws zzsk {
        zzrs zzrsVarZze = zze(uri);
        zzrs zzrsVarZze2 = zze(uri2);
        if (zzrsVarZze.zza() != zzrsVarZze2.zza()) {
            throw new zzsk("Cannot rename file across backends");
        }
        zzrsVarZze.zza().zzl(zzrsVarZze.zzb(), zzrsVarZze2.zzb());
    }
}
