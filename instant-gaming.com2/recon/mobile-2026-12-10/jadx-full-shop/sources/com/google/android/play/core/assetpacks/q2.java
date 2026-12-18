package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class q2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c6.f0 f11069d = new c6.f0("ExtractorTaskFinder");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f11070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f11071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b1 f11072c;

    q2(n2 n2Var, k0 k0Var, b1 b1Var) {
        this.f11070a = n2Var;
        this.f11071b = k0Var;
        this.f11072c = b1Var;
    }

    private final boolean b(k2 k2Var, l2 l2Var) {
        j2 j2Var = k2Var.f10972c;
        String str = j2Var.f10945a;
        long j10 = j2Var.f10946b;
        return new x3(this.f11071b, str, k2Var.f10971b, j10, l2Var.f10988a).m();
    }

    private static boolean c(l2 l2Var) {
        int i10 = l2Var.f10993f;
        return i10 == 1 || i10 == 2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x036c A[PHI: r9
      0x036c: PHI (r9v2 com.google.android.play.core.assetpacks.p2) = (r9v1 com.google.android.play.core.assetpacks.p2), (r9v4 com.google.android.play.core.assetpacks.p2) binds: [B:45:0x017a, B:59:0x01f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x036e A[PHI: r8
      0x036e: PHI (r8v2 com.google.android.play.core.assetpacks.p2) = (r8v1 com.google.android.play.core.assetpacks.p2), (r8v4 com.google.android.play.core.assetpacks.p2) binds: [B:22:0x009c, B:33:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    final p2 a() {
        p2 e3Var;
        p2 p2Var;
        p2 a4Var;
        k1 k1Var;
        o3 o3Var;
        int iA;
        try {
            this.f11070a.h();
            ArrayList arrayList = new ArrayList();
            for (k2 k2Var : this.f11070a.g().values()) {
                if (j0.b(k2Var.f10972c.f10948d)) {
                    arrayList.add(k2Var);
                }
            }
            if (arrayList.isEmpty()) {
                p2Var = null;
            } else {
                Map mapE = this.f11071b.E();
                int size = arrayList.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        e3Var = null;
                        break;
                    }
                    Object obj = arrayList.get(i10);
                    i10++;
                    k2 k2Var2 = (k2) obj;
                    Long l10 = (Long) mapE.get(k2Var2.f10972c.f10945a);
                    if (l10 != null && k2Var2.f10972c.f10946b == l10.longValue()) {
                        f11069d.a("Found promote pack task for session %s with pack %s.", Integer.valueOf(k2Var2.f10970a), k2Var2.f10972c.f10945a);
                        int i11 = k2Var2.f10970a;
                        String str = k2Var2.f10972c.f10945a;
                        e3Var = new r3(i11, str, this.f11071b.o(str), k2Var2.f10971b, k2Var2.f10972c.f10946b);
                        break;
                    }
                }
                if (e3Var == null) {
                    int size2 = arrayList.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            e3Var = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        k2 k2Var3 = (k2) obj2;
                        try {
                            k0 k0Var = this.f11071b;
                            j2 j2Var = k2Var3.f10972c;
                            if (k0Var.p(j2Var.f10945a, k2Var3.f10971b, j2Var.f10946b) == k2Var3.f10972c.f10950f.size()) {
                                f11069d.a("Found final move task for session %s with pack %s.", Integer.valueOf(k2Var3.f10970a), k2Var3.f10972c.f10945a);
                                int i13 = k2Var3.f10970a;
                                j2 j2Var2 = k2Var3.f10972c;
                                e3Var = new e3(i13, j2Var2.f10945a, k2Var3.f10971b, j2Var2.f10946b, j2Var2.f10947c);
                                break;
                            }
                        } catch (IOException e10) {
                            throw new cz(String.format("Failed to check number of completed merges for session %s, pack %s", Integer.valueOf(k2Var3.f10970a), k2Var3.f10972c.f10945a), e10, k2Var3.f10970a);
                        }
                    }
                    if (e3Var == null) {
                        int size3 = arrayList.size();
                        int i14 = 0;
                        loop3: while (true) {
                            if (i14 >= size3) {
                                a4Var = null;
                                break;
                            }
                            Object obj3 = arrayList.get(i14);
                            i14++;
                            k2 k2Var4 = (k2) obj3;
                            j2 j2Var3 = k2Var4.f10972c;
                            if (j0.b(j2Var3.f10948d)) {
                                for (l2 l2Var : j2Var3.f10950f) {
                                    k0 k0Var2 = this.f11071b;
                                    j2 j2Var4 = k2Var4.f10972c;
                                    if (k0Var2.C(j2Var4.f10945a, k2Var4.f10971b, j2Var4.f10946b, l2Var.f10988a).exists()) {
                                        f11069d.a("Found merge task for session %s with pack %s and slice %s.", Integer.valueOf(k2Var4.f10970a), k2Var4.f10972c.f10945a, l2Var.f10988a);
                                        int i15 = k2Var4.f10970a;
                                        j2 j2Var5 = k2Var4.f10972c;
                                        a4Var = new b3(i15, j2Var5.f10945a, k2Var4.f10971b, j2Var5.f10946b, l2Var.f10988a);
                                        break loop3;
                                    }
                                }
                            }
                        }
                        if (a4Var == null) {
                            int size4 = arrayList.size();
                            int i16 = 0;
                            loop5: while (true) {
                                if (i16 >= size4) {
                                    a4Var = null;
                                    break;
                                }
                                Object obj4 = arrayList.get(i16);
                                i16++;
                                k2 k2Var5 = (k2) obj4;
                                j2 j2Var6 = k2Var5.f10972c;
                                if (j0.b(j2Var6.f10948d)) {
                                    for (l2 l2Var2 : j2Var6.f10950f) {
                                        if (b(k2Var5, l2Var2)) {
                                            k0 k0Var3 = this.f11071b;
                                            j2 j2Var7 = k2Var5.f10972c;
                                            if (k0Var3.B(j2Var7.f10945a, k2Var5.f10971b, j2Var7.f10946b, l2Var2.f10988a).exists()) {
                                                f11069d.a("Found verify task for session %s with pack %s and slice %s.", Integer.valueOf(k2Var5.f10970a), k2Var5.f10972c.f10945a, l2Var2.f10988a);
                                                int i17 = k2Var5.f10970a;
                                                j2 j2Var8 = k2Var5.f10972c;
                                                a4Var = new a4(i17, j2Var8.f10945a, k2Var5.f10971b, j2Var8.f10946b, l2Var2.f10988a, l2Var2.f10989b, l2Var2.f10990c);
                                                break loop5;
                                            }
                                        }
                                    }
                                }
                            }
                            if (a4Var == null) {
                                int size5 = arrayList.size();
                                int i18 = 0;
                                loop7: while (true) {
                                    if (i18 >= size5) {
                                        k1Var = null;
                                        break;
                                    }
                                    int i19 = i18 + 1;
                                    k2 k2Var6 = (k2) arrayList.get(i18);
                                    j2 j2Var9 = k2Var6.f10972c;
                                    if (j0.b(j2Var9.f10948d)) {
                                        for (l2 l2Var3 : j2Var9.f10950f) {
                                            if (!c(l2Var3)) {
                                                k0 k0Var4 = this.f11071b;
                                                j2 j2Var10 = k2Var6.f10972c;
                                                try {
                                                    iA = new x3(k0Var4, j2Var10.f10945a, k2Var6.f10971b, j2Var10.f10946b, l2Var3.f10988a).a();
                                                } catch (IOException e11) {
                                                    f11069d.b("Slice checkpoint corrupt, restarting extraction. %s", e11);
                                                    iA = 0;
                                                }
                                                if (iA != -1 && ((i2) l2Var3.f10991d.get(iA)).f10936a) {
                                                    f11069d.a("Found extraction task using compression format %s for session %s, pack %s, slice %s, chunk %s.", Integer.valueOf(l2Var3.f10992e), Integer.valueOf(k2Var6.f10970a), k2Var6.f10972c.f10945a, l2Var3.f10988a, Integer.valueOf(iA));
                                                    InputStream inputStreamA = this.f11072c.a(k2Var6.f10970a, k2Var6.f10972c.f10945a, l2Var3.f10988a, iA);
                                                    int i20 = k2Var6.f10970a;
                                                    j2 j2Var11 = k2Var6.f10972c;
                                                    String str2 = j2Var11.f10945a;
                                                    int i21 = k2Var6.f10971b;
                                                    long j10 = j2Var11.f10946b;
                                                    String str3 = j2Var11.f10947c;
                                                    String str4 = l2Var3.f10988a;
                                                    int i22 = l2Var3.f10992e;
                                                    int size6 = l2Var3.f10991d.size();
                                                    j2 j2Var12 = k2Var6.f10972c;
                                                    k1Var = new k1(i20, str2, i21, j10, str3, str4, i22, iA, size6, j2Var12.f10949e, j2Var12.f10948d, inputStreamA);
                                                    break loop7;
                                                }
                                            }
                                        }
                                    }
                                    i18 = i19;
                                }
                                if (k1Var == null) {
                                    int size7 = arrayList.size();
                                    int i23 = 0;
                                    loop9: while (true) {
                                        if (i23 >= size7) {
                                            o3Var = null;
                                            break;
                                        }
                                        Object obj5 = arrayList.get(i23);
                                        i23++;
                                        k2 k2Var7 = (k2) obj5;
                                        j2 j2Var13 = k2Var7.f10972c;
                                        if (j0.b(j2Var13.f10948d)) {
                                            for (l2 l2Var4 : j2Var13.f10950f) {
                                                if (c(l2Var4) && ((i2) l2Var4.f10991d.get(0)).f10936a && !b(k2Var7, l2Var4)) {
                                                    f11069d.a("Found patch slice task using patch format %s for session %s, pack %s, slice %s.", Integer.valueOf(l2Var4.f10993f), Integer.valueOf(k2Var7.f10970a), k2Var7.f10972c.f10945a, l2Var4.f10988a);
                                                    InputStream inputStreamA2 = this.f11072c.a(k2Var7.f10970a, k2Var7.f10972c.f10945a, l2Var4.f10988a, 0);
                                                    int i24 = k2Var7.f10970a;
                                                    String str5 = k2Var7.f10972c.f10945a;
                                                    o3Var = new o3(i24, str5, this.f11071b.o(str5), this.f11071b.q(k2Var7.f10972c.f10945a), k2Var7.f10971b, k2Var7.f10972c.f10946b, l2Var4.f10993f, l2Var4.f10988a, l2Var4.f10990c, inputStreamA2);
                                                    break loop9;
                                                }
                                            }
                                        }
                                    }
                                    if (o3Var != null) {
                                        this.f11070a.j();
                                        return o3Var;
                                    }
                                    p2Var = null;
                                } else {
                                    p2Var = k1Var;
                                }
                            } else {
                                p2Var = a4Var;
                            }
                        } else {
                            p2Var = a4Var;
                        }
                    } else {
                        p2Var = e3Var;
                    }
                } else {
                    p2Var = e3Var;
                }
            }
            this.f11070a.j();
            return p2Var;
        } catch (Throwable th) {
            this.f11070a.j();
            throw th;
        }
    }
}
