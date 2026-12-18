package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class WireFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f3149a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f3150b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f3151c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f3152d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class FieldType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final FieldType f3153a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final FieldType f3154c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final FieldType f3155e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final FieldType f3156h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final FieldType f3157i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final FieldType f3158j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final FieldType f3159k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final FieldType f3160l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final FieldType f3161m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final FieldType f3162n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final FieldType f3163o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final FieldType f3164p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final FieldType f3165q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final FieldType f3166r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final FieldType f3167s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final FieldType f3168t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final FieldType f3169u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final FieldType f3170v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ FieldType[] f3171w;
        private final JavaType javaType;
        private final int wireType;

        static {
            FieldType fieldType = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            f3153a = fieldType;
            FieldType fieldType2 = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            f3154c = fieldType2;
            JavaType javaType = JavaType.LONG;
            FieldType fieldType3 = new FieldType("INT64", 2, javaType, 0);
            f3155e = fieldType3;
            FieldType fieldType4 = new FieldType("UINT64", 3, javaType, 0);
            f3156h = fieldType4;
            JavaType javaType2 = JavaType.INT;
            FieldType fieldType5 = new FieldType("INT32", 4, javaType2, 0);
            f3157i = fieldType5;
            FieldType fieldType6 = new FieldType("FIXED64", 5, javaType, 1);
            f3158j = fieldType6;
            FieldType fieldType7 = new FieldType("FIXED32", 6, javaType2, 5);
            f3159k = fieldType7;
            FieldType fieldType8 = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            f3160l = fieldType8;
            FieldType fieldType9 = new FieldType("STRING", 8, JavaType.STRING, 2) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.1
            };
            f3161m = fieldType9;
            JavaType javaType3 = JavaType.MESSAGE;
            FieldType fieldType10 = new FieldType("GROUP", 9, javaType3, 3) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.2
            };
            f3162n = fieldType10;
            int i10 = 2;
            FieldType fieldType11 = new FieldType("MESSAGE", 10, javaType3, i10) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.3
            };
            f3163o = fieldType11;
            FieldType fieldType12 = new FieldType("BYTES", 11, JavaType.BYTE_STRING, i10) { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.4
            };
            f3164p = fieldType12;
            FieldType fieldType13 = new FieldType("UINT32", 12, javaType2, 0);
            f3165q = fieldType13;
            FieldType fieldType14 = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            f3166r = fieldType14;
            FieldType fieldType15 = new FieldType("SFIXED32", 14, javaType2, 5);
            f3167s = fieldType15;
            FieldType fieldType16 = new FieldType("SFIXED64", 15, javaType, 1);
            f3168t = fieldType16;
            FieldType fieldType17 = new FieldType("SINT32", 16, javaType2, 0);
            f3169u = fieldType17;
            FieldType fieldType18 = new FieldType("SINT64", 17, javaType, 0);
            f3170v = fieldType18;
            f3171w = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18};
        }

        public static FieldType valueOf(String str) {
            return (FieldType) Enum.valueOf(FieldType.class, str);
        }

        public static FieldType[] values() {
            return (FieldType[]) f3171w.clone();
        }

        public JavaType a() {
            return this.javaType;
        }

        public int b() {
            return this.wireType;
        }

        private FieldType(String str, int i10, JavaType javaType, int i11) {
            super(str, i10);
            this.javaType = javaType;
            this.wireType = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ByteString.f3071a),
        ENUM(null),
        MESSAGE(null);

        private final Object defaultDefault;

        JavaType(Object obj) {
            this.defaultDefault = obj;
        }
    }

    public static int a(int i10) {
        return i10 >>> 3;
    }

    public static int b(int i10) {
        return i10 & 7;
    }

    static int c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
