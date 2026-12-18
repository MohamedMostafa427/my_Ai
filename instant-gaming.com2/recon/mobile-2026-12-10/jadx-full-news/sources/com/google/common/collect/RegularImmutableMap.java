package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final ImmutableMap f11325l = new RegularImmutableMap(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient Object f11326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final transient Object[] f11327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final transient int f11328k;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient ImmutableMap f11329e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final transient Object[] f11330h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final transient int f11331i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final transient int f11332j;

        EntrySet(ImmutableMap immutableMap, Object[] objArr, int i10, int i11) {
            this.f11329e = immutableMap;
            this.f11330h = objArr;
            this.f11331i = i10;
            this.f11332j = i11;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f11329e.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int e(Object[] objArr, int i10) {
            return c().e(objArr, i10);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean i() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: j */
        public q iterator() {
            return c().iterator();
        }

        @Override // com.google.common.collect.ImmutableSet
        ImmutableList r() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // java.util.List
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public Map.Entry get(int i10) {
                    com.google.common.base.j.h(i10, EntrySet.this.f11332j);
                    int i11 = i10 * 2;
                    Object obj = EntrySet.this.f11330h[EntrySet.this.f11331i + i11];
                    Objects.requireNonNull(obj);
                    Object obj2 = EntrySet.this.f11330h[i11 + (EntrySet.this.f11331i ^ 1)];
                    Objects.requireNonNull(obj2);
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }

                @Override // com.google.common.collect.ImmutableCollection
                public boolean i() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.f11332j;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f11332j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class KeySet<K> extends ImmutableSet<K> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient ImmutableMap f11333e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final transient ImmutableList f11334h;

        KeySet(ImmutableMap immutableMap, ImmutableList immutableList) {
            this.f11333e = immutableMap;
            this.f11334h = immutableList;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public ImmutableList c() {
            return this.f11334h;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f11333e.get(obj) != null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int e(Object[] objArr, int i10) {
            return c().e(objArr, i10);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean i() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: j */
        public q iterator() {
            return c().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f11333e.size();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class KeysOrValuesAsList extends ImmutableList<Object> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient Object[] f11335e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final transient int f11336h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final transient int f11337i;

        KeysOrValuesAsList(Object[] objArr, int i10, int i11) {
            this.f11335e = objArr;
            this.f11336h = i10;
            this.f11337i = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.j.h(i10, this.f11337i);
            Object obj = this.f11335e[(i10 * 2) + this.f11336h];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean i() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f11337i;
        }
    }

    private RegularImmutableMap(Object obj, Object[] objArr, int i10) {
        this.f11326i = obj;
        this.f11327j = objArr;
        this.f11328k = i10;
    }

    static RegularImmutableMap n(int i10, Object[] objArr) {
        return o(i10, objArr, null);
    }

    static RegularImmutableMap o(int i10, Object[] objArr, ImmutableMap.a aVar) {
        if (i10 == 0) {
            return (RegularImmutableMap) f11325l;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            b.a(obj, obj2);
            return new RegularImmutableMap(null, objArr, 1);
        }
        com.google.common.base.j.m(i10, objArr.length >> 1);
        Object objP = p(objArr, i10, ImmutableSet.l(i10), 0);
        if (objP instanceof Object[]) {
            Object[] objArr2 = (Object[]) objP;
            ImmutableMap.a.C0137a c0137a = (ImmutableMap.a.C0137a) objArr2[2];
            if (aVar == null) {
                throw c0137a.a();
            }
            aVar.f11308e = c0137a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objP = obj3;
            i10 = iIntValue;
        }
        return new RegularImmutableMap(objP, objArr, i10);
    }

    private static Object p(Object[] objArr, int i10, int i11, int i12) {
        int i13;
        ImmutableMap.a.C0137a c0137a = null;
        int i14 = 1;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            b.a(obj, obj2);
            return null;
        }
        int i15 = i11 - 1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i10; i17++) {
                int i18 = (i17 * 2) + i12;
                int i19 = (i16 * 2) + i12;
                Object obj3 = objArr[i18];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj4);
                b.a(obj3, obj4);
                int iA = e.a(obj3.hashCode());
                while (true) {
                    int i20 = iA & i15;
                    int i21 = bArr[i20] & 255;
                    if (i21 == 255) {
                        bArr[i20] = (byte) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj3;
                            objArr[i19 ^ 1] = obj4;
                        }
                        i16++;
                        break;
                    }
                    if (obj3.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj5 = objArr[i22];
                        Objects.requireNonNull(obj5);
                        c0137a = new ImmutableMap.a.C0137a(obj3, obj4, obj5);
                        objArr[i22] = obj4;
                        break;
                    }
                    iA = i20 + 1;
                }
            }
            return i16 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i16), c0137a};
        }
        if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i23 = 0;
            for (int i24 = 0; i24 < i10; i24++) {
                int i25 = (i24 * 2) + i12;
                int i26 = (i23 * 2) + i12;
                Object obj6 = objArr[i25];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i25 ^ 1];
                Objects.requireNonNull(obj7);
                b.a(obj6, obj7);
                int iA2 = e.a(obj6.hashCode());
                while (true) {
                    int i27 = iA2 & i15;
                    int i28 = sArr[i27] & 65535;
                    if (i28 == 65535) {
                        sArr[i27] = (short) i26;
                        if (i23 < i24) {
                            objArr[i26] = obj6;
                            objArr[i26 ^ 1] = obj7;
                        }
                        i23++;
                        break;
                    }
                    if (obj6.equals(objArr[i28])) {
                        int i29 = i28 ^ 1;
                        Object obj8 = objArr[i29];
                        Objects.requireNonNull(obj8);
                        c0137a = new ImmutableMap.a.C0137a(obj6, obj7, obj8);
                        objArr[i29] = obj7;
                        break;
                    }
                    iA2 = i27 + 1;
                }
            }
            return i23 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i23), c0137a};
        }
        int[] iArr = new int[i11];
        Arrays.fill(iArr, -1);
        int i30 = 0;
        int i31 = 0;
        while (i30 < i10) {
            int i32 = (i30 * 2) + i12;
            int i33 = (i31 * 2) + i12;
            Object obj9 = objArr[i32];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i32 ^ i14];
            Objects.requireNonNull(obj10);
            b.a(obj9, obj10);
            int iA3 = e.a(obj9.hashCode());
            while (true) {
                int i34 = iA3 & i15;
                int i35 = iArr[i34];
                if (i35 == -1) {
                    iArr[i34] = i33;
                    if (i31 < i30) {
                        objArr[i33] = obj9;
                        objArr[i33 ^ 1] = obj10;
                    }
                    i31++;
                    i13 = i14;
                    break;
                }
                i13 = i14;
                if (obj9.equals(objArr[i35])) {
                    int i36 = i35 ^ 1;
                    Object obj11 = objArr[i36];
                    Objects.requireNonNull(obj11);
                    c0137a = new ImmutableMap.a.C0137a(obj9, obj10, obj11);
                    objArr[i36] = obj10;
                    break;
                }
                iA3 = i34 + 1;
                i14 = i13;
            }
            i30++;
            i14 = i13;
        }
        int i37 = i14;
        if (i31 == i10) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i37] = Integer.valueOf(i31);
        objArr2[2] = c0137a;
        return objArr2;
    }

    static Object q(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iA = e.a(obj2.hashCode());
            while (true) {
                int i12 = iA & length;
                int i13 = bArr[i12] & 255;
                if (i13 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iA = i12 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iA2 = e.a(obj2.hashCode());
            while (true) {
                int i14 = iA2 & length2;
                int i15 = sArr[i14] & 65535;
                if (i15 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i15])) {
                    return objArr[i15 ^ 1];
                }
                iA2 = i14 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iA3 = e.a(obj2.hashCode());
            while (true) {
                int i16 = iA3 & length3;
                int i17 = iArr[i16];
                if (i17 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i17])) {
                    return objArr[i17 ^ 1];
                }
                iA3 = i16 + 1;
            }
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet c() {
        return new EntrySet(this, this.f11327j, 0, this.f11328k);
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet d() {
        return new KeySet(this, new KeysOrValuesAsList(this.f11327j, 0, this.f11328k));
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableCollection f() {
        return new KeysOrValuesAsList(this.f11327j, 1, this.f11328k);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        Object objQ = q(this.f11326i, this.f11327j, this.f11328k, 0, obj);
        if (objQ == null) {
            return null;
        }
        return objQ;
    }

    @Override // java.util.Map
    public int size() {
        return this.f11328k;
    }
}
