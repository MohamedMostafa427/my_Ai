package w9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends kotlin.collections.b implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f18063h = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString[] f18064c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f18065e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final void a(long j10, c cVar, int i10, List list, int i11, int i12, List list2) {
            int i13;
            int i14;
            int i15;
            long j11;
            int i16 = i10;
            if (i11 >= i12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (((ByteString) list.get(i17)).t() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ByteString byteString = (ByteString) list.get(i11);
            ByteString byteString2 = (ByteString) list.get(i12 - 1);
            if (i16 == byteString.t()) {
                int iIntValue = ((Number) list2.get(i11)).intValue();
                int i18 = i11 + 1;
                ByteString byteString3 = (ByteString) list.get(i18);
                i13 = i18;
                i14 = iIntValue;
                byteString = byteString3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (byteString.d(i16) == byteString2.d(i16)) {
                int iMin = Math.min(byteString.t(), byteString2.t());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && byteString.d(i20) == byteString2.d(i20); i20++) {
                    i19++;
                }
                long jC = j10 + c(cVar) + ((long) 2) + ((long) i19) + 1;
                cVar.writeInt(-i19);
                cVar.writeInt(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    cVar.writeInt(byteString.d(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != ((ByteString) list.get(i13)).t()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    cVar.writeInt(((Number) list2.get(i13)).intValue());
                    return;
                } else {
                    c cVar2 = new c();
                    cVar.writeInt(((int) (c(cVar2) + jC)) * (-1));
                    a(jC, cVar2, i21, list, i13, i12, list2);
                    cVar.w0(cVar2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (((ByteString) list.get(i23 - 1)).d(i16) != ((ByteString) list.get(i23)).d(i16)) {
                    i22++;
                }
            }
            long jC2 = j10 + c(cVar) + ((long) 2) + ((long) (i22 * 2));
            cVar.writeInt(i22);
            cVar.writeInt(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                byte bD = ((ByteString) list.get(i24)).d(i16);
                if (i24 == i13 || bD != ((ByteString) list.get(i24 - 1)).d(i16)) {
                    cVar.writeInt(bD & 255);
                }
            }
            c cVar3 = new c();
            while (i13 < i12) {
                byte bD2 = ((ByteString) list.get(i13)).d(i16);
                int i25 = i13 + 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (bD2 != ((ByteString) list.get(i26)).d(i16)) {
                            i15 = i26;
                            break;
                        }
                        i26++;
                    }
                }
                if (i25 == i15 && i16 + 1 == ((ByteString) list.get(i13)).t()) {
                    cVar.writeInt(((Number) list2.get(i13)).intValue());
                    j11 = jC2;
                } else {
                    cVar.writeInt(((int) (c(cVar3) + jC2)) * (-1));
                    j11 = jC2;
                    a(j11, cVar3, i16 + 1, list, i13, i15, list2);
                }
                jC2 = j11;
                i13 = i15;
            }
            cVar.w0(cVar3);
        }

        static /* synthetic */ void b(a aVar, long j10, c cVar, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            aVar.a(j10, cVar, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        private final long c(c cVar) {
            return cVar.size() / ((long) 4);
        }

        public final o d(ByteString... byteStrings) {
            kotlin.jvm.internal.k.f(byteStrings, "byteStrings");
            kotlin.jvm.internal.f fVar = null;
            int i10 = 0;
            if (byteStrings.length == 0) {
                return new o(new ByteString[0], new int[]{0, -1}, fVar);
            }
            List listT = kotlin.collections.e.T(byteStrings);
            kotlin.collections.k.x(listT);
            ArrayList arrayList = new ArrayList(byteStrings.length);
            for (ByteString byteString : byteStrings) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listR = kotlin.collections.k.r(Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                listR.set(kotlin.collections.k.k(listT, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((ByteString) listT.get(0)).t() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < listT.size()) {
                ByteString byteString2 = (ByteString) listT.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listT.size()) {
                    ByteString byteString3 = (ByteString) listT.get(i15);
                    if (!byteString3.u(byteString2)) {
                        break;
                    }
                    if (byteString3.t() == byteString2.t()) {
                        throw new IllegalArgumentException(("duplicate option: " + byteString3).toString());
                    }
                    if (((Number) listR.get(i15)).intValue() > ((Number) listR.get(i13)).intValue()) {
                        listT.remove(i15);
                        listR.remove(i15);
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            c cVar = new c();
            b(this, 0L, cVar, 0, listT, 0, 0, listR, 53, null);
            int[] iArr = new int[(int) c(cVar)];
            while (!cVar.H()) {
                iArr[i10] = cVar.readInt();
                i10++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            kotlin.jvm.internal.k.e(objArrCopyOf, "copyOf(this, size)");
            return new o((ByteString[]) objArrCopyOf, iArr, fVar);
        }

        private a() {
        }
    }

    public /* synthetic */ o(ByteString[] byteStringArr, int[] iArr, kotlin.jvm.internal.f fVar) {
        this(byteStringArr, iArr);
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return h((ByteString) obj);
        }
        return false;
    }

    @Override // kotlin.collections.a
    public int f() {
        return this.f18064c.length;
    }

    public /* bridge */ boolean h(ByteString byteString) {
        return super.contains(byteString);
    }

    @Override // kotlin.collections.b, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i10) {
        return this.f18064c[i10];
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m((ByteString) obj);
        }
        return -1;
    }

    public final ByteString[] j() {
        return this.f18064c;
    }

    public final int[] l() {
        return this.f18065e;
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return p((ByteString) obj);
        }
        return -1;
    }

    public /* bridge */ int m(ByteString byteString) {
        return super.indexOf(byteString);
    }

    public /* bridge */ int p(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    private o(ByteString[] byteStringArr, int[] iArr) {
        this.f18064c = byteStringArr;
        this.f18065e = iArr;
    }
}
