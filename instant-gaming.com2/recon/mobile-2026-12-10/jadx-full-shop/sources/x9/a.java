package x9;

import java.io.EOFException;
import kotlin.jvm.internal.j;
import w9.o;
import w9.s;
import w9.z;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f18606a = z.a("0123456789abcdef");

    public static final byte[] a() {
        return f18606a;
    }

    public static final String b(w9.c cVar, long j10) throws EOFException {
        j.f(cVar, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (cVar.o(j11) == 13) {
                String strC0 = cVar.c0(j11);
                cVar.skip(2L);
                return strC0;
            }
        }
        String strC1 = cVar.c0(j10);
        cVar.skip(1L);
        return strC1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    public static final int c(w9.c cVar, o options, boolean z10) {
        int i10;
        int i11;
        s sVar;
        int i12;
        int i13;
        j.f(cVar, "<this>");
        j.f(options, "options");
        s sVar2 = cVar.f18055a;
        if (sVar2 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = sVar2.f18092a;
        int i14 = sVar2.f18093b;
        int i15 = sVar2.f18094c;
        int[] iArrL = options.l();
        s sVar3 = sVar2;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrL[i17];
            int i20 = i17 + 2;
            int i21 = iArrL[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (sVar3 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrL[i20]) {
                        i11 = iArrL[i20 + i19];
                        if (i10 == i15) {
                            sVar3 = sVar3.f18097f;
                            j.c(sVar3);
                            i10 = sVar3.f18093b;
                            bArr = sVar3.f18092a;
                            i15 = sVar3.f18094c;
                            if (sVar3 == sVar2) {
                                sVar3 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) == iArrL[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        j.c(sVar3);
                        s sVar4 = sVar3.f18097f;
                        j.c(sVar4);
                        i13 = sVar4.f18093b;
                        byte[] bArr2 = sVar4.f18092a;
                        i12 = sVar4.f18094c;
                        if (sVar4 != sVar2) {
                            sVar = sVar4;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            sVar = null;
                        }
                    } else {
                        sVar = sVar3;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrL[i26];
                        i10 = i13;
                        i15 = i12;
                        sVar3 = sVar;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    sVar3 = sVar;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    public static /* synthetic */ int d(w9.c cVar, o oVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c(cVar, oVar, z10);
    }
}
