package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class n2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c6.f0 f11014g = new c6.f0("ExtractorSessionStoreView");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z1 f11016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f11017c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReentrantLock f11018d = new ReentrantLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c6.m f11019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c6.m f11020f;

    n2(k0 k0Var, c6.m mVar, z1 z1Var, c6.m mVar2) {
        this.f11015a = k0Var;
        this.f11019e = mVar;
        this.f11016b = z1Var;
        this.f11020f = mVar2;
    }

    public static /* synthetic */ Boolean a(n2 n2Var, Bundle bundle) {
        int i10 = bundle.getInt("session_id");
        if (i10 == 0) {
            return Boolean.FALSE;
        }
        Map map = n2Var.f11017c;
        Integer numValueOf = Integer.valueOf(i10);
        if (map.containsKey(numValueOf)) {
            k2 k2VarO = n2Var.o(i10);
            int i11 = bundle.getInt(d6.b.a("status", k2VarO.f10972c.f10945a));
            j2 j2Var = k2VarO.f10972c;
            int i12 = j2Var.f10948d;
            if (j0.c(i12, i11)) {
                f11014g.a("Found stale update for session %s with status %d.", numValueOf, Integer.valueOf(i12));
                j2 j2Var2 = k2VarO.f10972c;
                int i13 = j2Var2.f10948d;
                String str = j2Var2.f10945a;
                if (i13 == 4) {
                    ((t4) n2Var.f11019e.a()).b(i10, str);
                } else if (i13 == 5) {
                    ((t4) n2Var.f11019e.a()).a(i10);
                } else if (i13 == 6) {
                    ((t4) n2Var.f11019e.a()).c(Arrays.asList(str));
                }
            } else {
                j2Var.f10948d = i11;
                if (j0.d(i11)) {
                    n2Var.l(i10);
                    n2Var.f11016b.c(k2VarO.f10972c.f10945a);
                } else {
                    for (l2 l2Var : j2Var.f10950f) {
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList(d6.b.b("chunk_intents", k2VarO.f10972c.f10945a, l2Var.f10988a));
                        if (parcelableArrayList != null) {
                            for (int i14 = 0; i14 < parcelableArrayList.size(); i14++) {
                                if (parcelableArrayList.get(i14) != null && ((Intent) parcelableArrayList.get(i14)).getData() != null) {
                                    ((i2) l2Var.f10991d.get(i14)).f10936a = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            String strQ = q(bundle);
            long j10 = bundle.getLong(d6.b.a("pack_version", strQ));
            String string = bundle.getString(d6.b.a("pack_version_tag", strQ), "");
            int i15 = bundle.getInt(d6.b.a("status", strQ));
            long j11 = bundle.getLong(d6.b.a("total_bytes_to_download", strQ));
            ArrayList<String> stringArrayList = bundle.getStringArrayList(d6.b.a("slice_ids", strQ));
            ArrayList arrayList = new ArrayList();
            Iterator it = r(stringArrayList).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(d6.b.b("chunk_intents", strQ, str2));
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = r(parcelableArrayList2).iterator();
                while (it2.hasNext()) {
                    Iterator it3 = it;
                    arrayList2.add(new i2(((Intent) it2.next()) != null));
                    it = it3;
                }
                Iterator it4 = it;
                String string2 = bundle.getString(d6.b.b("uncompressed_hash_sha256", strQ, str2));
                long j12 = bundle.getLong(d6.b.b("uncompressed_size", strQ, str2));
                int i16 = bundle.getInt(d6.b.b("patch_format", strQ, str2), 0);
                arrayList.add(i16 != 0 ? new l2(str2, string2, j12, arrayList2, 0, i16) : new l2(str2, string2, j12, arrayList2, bundle.getInt(d6.b.b("compression_format", strQ, str2), 0), 0));
                it = it4;
            }
            n2Var.f11017c.put(Integer.valueOf(i10), new k2(i10, bundle.getInt("app_version_code"), new j2(strQ, j10, i15, j11, arrayList, string)));
        }
        return Boolean.TRUE;
    }

    public static /* synthetic */ Boolean b(n2 n2Var, Bundle bundle) {
        int i10 = bundle.getInt("session_id");
        if (i10 == 0) {
            return Boolean.TRUE;
        }
        Map map = n2Var.f11017c;
        Integer numValueOf = Integer.valueOf(i10);
        if (!map.containsKey(numValueOf)) {
            return Boolean.TRUE;
        }
        k2 k2Var = (k2) n2Var.f11017c.get(numValueOf);
        if (k2Var.f10972c.f10948d == 6) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!j0.c(k2Var.f10972c.f10948d, bundle.getInt(d6.b.a("status", q(bundle)))));
    }

    public static /* synthetic */ Object c(n2 n2Var, String str, int i10, long j10) {
        k2 k2Var = (k2) n2Var.s(Arrays.asList(str)).get(str);
        if (k2Var == null || j0.d(k2Var.f10972c.f10948d)) {
            f11014g.b(String.format("Could not find pack %s while trying to complete it", str), new Object[0]);
        }
        n2Var.f11015a.d(str, i10, j10);
        k2Var.f10972c.f10948d = 4;
        return null;
    }

    public static /* synthetic */ Object d(n2 n2Var, int i10) {
        k2 k2VarO = n2Var.o(i10);
        j2 j2Var = k2VarO.f10972c;
        if (!j0.d(j2Var.f10948d)) {
            throw new cz(String.format("Could not safely delete session %d because it is not in a terminal state.", Integer.valueOf(i10)), i10);
        }
        n2Var.f11015a.d(j2Var.f10945a, k2VarO.f10971b, j2Var.f10946b);
        j2 j2Var2 = k2VarO.f10972c;
        int i11 = j2Var2.f10948d;
        if (i11 != 5 && i11 != 6) {
            return null;
        }
        n2Var.f11015a.e(j2Var2.f10945a, k2VarO.f10971b, j2Var2.f10946b);
        return null;
    }

    public static /* synthetic */ Object e(n2 n2Var, int i10, int i11) {
        n2Var.o(i10).f10972c.f10948d = 5;
        return null;
    }

    public static /* synthetic */ Map f(n2 n2Var, List list) {
        HashMap map = new HashMap();
        for (k2 k2Var : n2Var.f11017c.values()) {
            String str = k2Var.f10972c.f10945a;
            if (list.contains(str)) {
                k2 k2Var2 = (k2) map.get(str);
                if ((k2Var2 == null ? -1 : k2Var2.f10970a) < k2Var.f10970a) {
                    map.put(str, k2Var);
                }
            }
        }
        return map;
    }

    private final k2 o(int i10) {
        Map map = this.f11017c;
        Integer numValueOf = Integer.valueOf(i10);
        k2 k2Var = (k2) map.get(numValueOf);
        if (k2Var != null) {
            return k2Var;
        }
        throw new cz(String.format("Could not find session %d while trying to get it", numValueOf), i10);
    }

    private final Object p(m2 m2Var) {
        try {
            this.f11018d.lock();
            return m2Var.a();
        } finally {
            this.f11018d.unlock();
        }
    }

    private static String q(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            throw new cz("Session without pack received.");
        }
        return stringArrayList.get(0);
    }

    private static List r(List list) {
        return list == null ? Collections.EMPTY_LIST : list;
    }

    private final Map s(final List list) {
        return (Map) p(new m2() { // from class: com.google.android.play.core.assetpacks.f2
            @Override // com.google.android.play.core.assetpacks.m2
            public final Object a() {
                return n2.f(this.f10852a, list);
            }
        });
    }

    final Map g() {
        return this.f11017c;
    }

    final void h() {
        this.f11018d.lock();
    }

    final void i(final String str, final int i10, final long j10) {
        p(new m2() { // from class: com.google.android.play.core.assetpacks.d2
            @Override // com.google.android.play.core.assetpacks.m2
            public final Object a() {
                n2.c(this.f10828a, str, i10, j10);
                return null;
            }
        });
    }

    final void j() {
        this.f11018d.unlock();
    }

    final void k(final int i10, int i11) {
        final int i12 = 5;
        p(new m2(i10, i12) { // from class: com.google.android.play.core.assetpacks.e2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f10840b;

            @Override // com.google.android.play.core.assetpacks.m2
            public final Object a() {
                n2.e(this.f10839a, this.f10840b, 5);
                return null;
            }
        });
    }

    final void l(final int i10) {
        p(new m2() { // from class: com.google.android.play.core.assetpacks.c2
            @Override // com.google.android.play.core.assetpacks.m2
            public final Object a() {
                n2.d(this.f10817a, i10);
                return null;
            }
        });
    }

    final boolean m(final Bundle bundle) {
        return ((Boolean) p(new m2() { // from class: com.google.android.play.core.assetpacks.h2
            @Override // com.google.android.play.core.assetpacks.m2
            public final Object a() {
                return n2.b(this.f10924a, bundle);
            }
        })).booleanValue();
    }

    final boolean n(final Bundle bundle) {
        return ((Boolean) p(new m2() { // from class: com.google.android.play.core.assetpacks.g2
            @Override // com.google.android.play.core.assetpacks.m2
            public final Object a() {
                return n2.a(this.f10875a, bundle);
            }
        })).booleanValue();
    }
}
