package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class FieldType {
    public static final FieldType A;
    public static final FieldType B;
    public static final FieldType C;
    public static final FieldType D;
    public static final FieldType E;
    public static final FieldType F;
    public static final FieldType G;
    public static final FieldType H;
    public static final FieldType I;
    public static final FieldType J;
    public static final FieldType K;
    public static final FieldType L;
    public static final FieldType M;
    public static final FieldType N;
    public static final FieldType O;
    public static final FieldType P;
    public static final FieldType Q;
    public static final FieldType R;
    public static final FieldType S;
    public static final FieldType T;
    public static final FieldType U;
    public static final FieldType V;
    public static final FieldType W;
    public static final FieldType X;
    public static final FieldType Y;
    public static final FieldType Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FieldType f11591a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final FieldType f11592a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final FieldType f11593b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldType f11594c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final FieldType f11595c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final FieldType[] f11596d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FieldType f11597e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final Type[] f11598e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final /* synthetic */ FieldType[] f11599f0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FieldType f11600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FieldType f11601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FieldType f11602j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final FieldType f11603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final FieldType f11604l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final FieldType f11605m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final FieldType f11606n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final FieldType f11607o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final FieldType f11608p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final FieldType f11609q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final FieldType f11610r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final FieldType f11611s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final FieldType f11612t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final FieldType f11613u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final FieldType f11614v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final FieldType f11615w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final FieldType f11616x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final FieldType f11617y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final FieldType f11618z;
    private final Collection collection;
    private final Class<?> elementType;
    private final int id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    enum Collection {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        Collection(boolean z10) {
            this.isList = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f11625b;

        static {
            int[] iArr = new int[JavaType.values().length];
            f11625b = iArr;
            try {
                iArr[JavaType.f11644l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11625b[JavaType.f11646n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11625b[JavaType.f11643k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Collection.values().length];
            f11624a = iArr2;
            try {
                iArr2[Collection.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11624a[Collection.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11624a[Collection.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        Collection collection = Collection.SCALAR;
        JavaType javaType = JavaType.f11641i;
        FieldType fieldType = new FieldType("DOUBLE", 0, 0, collection, javaType);
        f11591a = fieldType;
        JavaType javaType2 = JavaType.f11640h;
        FieldType fieldType2 = new FieldType("FLOAT", 1, 1, collection, javaType2);
        f11594c = fieldType2;
        JavaType javaType3 = JavaType.f11639e;
        FieldType fieldType3 = new FieldType("INT64", 2, 2, collection, javaType3);
        f11597e = fieldType3;
        FieldType fieldType4 = new FieldType("UINT64", 3, 3, collection, javaType3);
        f11600h = fieldType4;
        JavaType javaType4 = JavaType.f11638c;
        FieldType fieldType5 = new FieldType("INT32", 4, 4, collection, javaType4);
        f11601i = fieldType5;
        FieldType fieldType6 = new FieldType("FIXED64", 5, 5, collection, javaType3);
        f11602j = fieldType6;
        FieldType fieldType7 = new FieldType("FIXED32", 6, 6, collection, javaType4);
        f11603k = fieldType7;
        JavaType javaType5 = JavaType.f11642j;
        FieldType fieldType8 = new FieldType("BOOL", 7, 7, collection, javaType5);
        f11604l = fieldType8;
        JavaType javaType6 = JavaType.f11643k;
        FieldType fieldType9 = new FieldType("STRING", 8, 8, collection, javaType6);
        f11605m = fieldType9;
        JavaType javaType7 = JavaType.f11646n;
        FieldType fieldType10 = new FieldType("MESSAGE", 9, 9, collection, javaType7);
        f11606n = fieldType10;
        JavaType javaType8 = JavaType.f11644l;
        FieldType fieldType11 = new FieldType("BYTES", 10, 10, collection, javaType8);
        f11607o = fieldType11;
        FieldType fieldType12 = new FieldType("UINT32", 11, 11, collection, javaType4);
        f11608p = fieldType12;
        JavaType javaType9 = JavaType.f11645m;
        FieldType fieldType13 = new FieldType("ENUM", 12, 12, collection, javaType9);
        f11609q = fieldType13;
        FieldType fieldType14 = new FieldType("SFIXED32", 13, 13, collection, javaType4);
        f11610r = fieldType14;
        FieldType fieldType15 = new FieldType("SFIXED64", 14, 14, collection, javaType3);
        f11611s = fieldType15;
        FieldType fieldType16 = new FieldType("SINT32", 15, 15, collection, javaType4);
        f11612t = fieldType16;
        FieldType fieldType17 = new FieldType("SINT64", 16, 16, collection, javaType3);
        f11613u = fieldType17;
        FieldType fieldType18 = new FieldType("GROUP", 17, 17, collection, javaType7);
        f11614v = fieldType18;
        Collection collection2 = Collection.VECTOR;
        FieldType fieldType19 = new FieldType("DOUBLE_LIST", 18, 18, collection2, javaType);
        f11615w = fieldType19;
        FieldType fieldType20 = new FieldType("FLOAT_LIST", 19, 19, collection2, javaType2);
        f11616x = fieldType20;
        FieldType fieldType21 = new FieldType("INT64_LIST", 20, 20, collection2, javaType3);
        f11617y = fieldType21;
        FieldType fieldType22 = new FieldType("UINT64_LIST", 21, 21, collection2, javaType3);
        f11618z = fieldType22;
        FieldType fieldType23 = new FieldType("INT32_LIST", 22, 22, collection2, javaType4);
        A = fieldType23;
        FieldType fieldType24 = new FieldType("FIXED64_LIST", 23, 23, collection2, javaType3);
        B = fieldType24;
        FieldType fieldType25 = new FieldType("FIXED32_LIST", 24, 24, collection2, javaType4);
        C = fieldType25;
        FieldType fieldType26 = new FieldType("BOOL_LIST", 25, 25, collection2, javaType5);
        D = fieldType26;
        FieldType fieldType27 = new FieldType("STRING_LIST", 26, 26, collection2, javaType6);
        E = fieldType27;
        FieldType fieldType28 = new FieldType("MESSAGE_LIST", 27, 27, collection2, javaType7);
        F = fieldType28;
        FieldType fieldType29 = new FieldType("BYTES_LIST", 28, 28, collection2, javaType8);
        G = fieldType29;
        FieldType fieldType30 = new FieldType("UINT32_LIST", 29, 29, collection2, javaType4);
        H = fieldType30;
        FieldType fieldType31 = new FieldType("ENUM_LIST", 30, 30, collection2, javaType9);
        I = fieldType31;
        FieldType fieldType32 = new FieldType("SFIXED32_LIST", 31, 31, collection2, javaType4);
        J = fieldType32;
        FieldType fieldType33 = new FieldType("SFIXED64_LIST", 32, 32, collection2, javaType3);
        K = fieldType33;
        FieldType fieldType34 = new FieldType("SINT32_LIST", 33, 33, collection2, javaType4);
        L = fieldType34;
        FieldType fieldType35 = new FieldType("SINT64_LIST", 34, 34, collection2, javaType3);
        M = fieldType35;
        Collection collection3 = Collection.PACKED_VECTOR;
        FieldType fieldType36 = new FieldType("DOUBLE_LIST_PACKED", 35, 35, collection3, javaType);
        N = fieldType36;
        FieldType fieldType37 = new FieldType("FLOAT_LIST_PACKED", 36, 36, collection3, javaType2);
        O = fieldType37;
        FieldType fieldType38 = new FieldType("INT64_LIST_PACKED", 37, 37, collection3, javaType3);
        P = fieldType38;
        FieldType fieldType39 = new FieldType("UINT64_LIST_PACKED", 38, 38, collection3, javaType3);
        Q = fieldType39;
        FieldType fieldType40 = new FieldType("INT32_LIST_PACKED", 39, 39, collection3, javaType4);
        R = fieldType40;
        FieldType fieldType41 = new FieldType("FIXED64_LIST_PACKED", 40, 40, collection3, javaType3);
        S = fieldType41;
        FieldType fieldType42 = new FieldType("FIXED32_LIST_PACKED", 41, 41, collection3, javaType4);
        T = fieldType42;
        FieldType fieldType43 = new FieldType("BOOL_LIST_PACKED", 42, 42, collection3, javaType5);
        U = fieldType43;
        FieldType fieldType44 = new FieldType("UINT32_LIST_PACKED", 43, 43, collection3, javaType4);
        V = fieldType44;
        FieldType fieldType45 = new FieldType("ENUM_LIST_PACKED", 44, 44, collection3, javaType9);
        W = fieldType45;
        FieldType fieldType46 = new FieldType("SFIXED32_LIST_PACKED", 45, 45, collection3, javaType4);
        X = fieldType46;
        FieldType fieldType47 = new FieldType("SFIXED64_LIST_PACKED", 46, 46, collection3, javaType3);
        Y = fieldType47;
        FieldType fieldType48 = new FieldType("SINT32_LIST_PACKED", 47, 47, collection3, javaType4);
        Z = fieldType48;
        FieldType fieldType49 = new FieldType("SINT64_LIST_PACKED", 48, 48, collection3, javaType3);
        f11592a0 = fieldType49;
        FieldType fieldType50 = new FieldType("GROUP_LIST", 49, 49, collection2, javaType7);
        f11593b0 = fieldType50;
        FieldType fieldType51 = new FieldType("MAP", 50, 50, Collection.MAP, JavaType.f11637a);
        f11595c0 = fieldType51;
        f11599f0 = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18, fieldType19, fieldType20, fieldType21, fieldType22, fieldType23, fieldType24, fieldType25, fieldType26, fieldType27, fieldType28, fieldType29, fieldType30, fieldType31, fieldType32, fieldType33, fieldType34, fieldType35, fieldType36, fieldType37, fieldType38, fieldType39, fieldType40, fieldType41, fieldType42, fieldType43, fieldType44, fieldType45, fieldType46, fieldType47, fieldType48, fieldType49, fieldType50, fieldType51};
        f11598e0 = new Type[0];
        FieldType[] fieldTypeArrValues = values();
        f11596d0 = new FieldType[fieldTypeArrValues.length];
        for (FieldType fieldType52 : fieldTypeArrValues) {
            f11596d0[fieldType52.id] = fieldType52;
        }
    }

    private FieldType(String str, int i10, int i11, Collection collection, JavaType javaType) {
        int i12;
        super(str, i10);
        this.id = i11;
        this.collection = collection;
        this.javaType = javaType;
        int i13 = a.f11624a[collection.ordinal()];
        if (i13 == 1 || i13 == 2) {
            this.elementType = javaType.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (collection != Collection.SCALAR || (i12 = a.f11625b[javaType.ordinal()]) == 1 || i12 == 2 || i12 == 3) ? false : true;
    }

    public static FieldType valueOf(String str) {
        return (FieldType) Enum.valueOf(FieldType.class, str);
    }

    public static FieldType[] values() {
        return (FieldType[]) f11599f0.clone();
    }

    public int a() {
        return this.id;
    }
}
