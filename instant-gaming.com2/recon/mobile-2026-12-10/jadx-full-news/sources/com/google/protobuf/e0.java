package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f12638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12640c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f12641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f12642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f12643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f12644d;

        public a(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f12641a = fieldType;
            this.f12642b = obj;
            this.f12643c = fieldType2;
            this.f12644d = obj2;
        }
    }

    private e0(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f12638a = new a(fieldType, obj, fieldType2, obj2);
        this.f12639b = obj;
        this.f12640c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return r.d(aVar.f12641a, 1, obj) + r.d(aVar.f12643c, 2, obj2);
    }

    public static e0 d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new e0(fieldType, obj, fieldType2, obj2);
    }

    static void e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        r.y(codedOutputStream, aVar.f12641a, 1, obj);
        r.y(codedOutputStream, aVar.f12643c, 2, obj2);
    }

    public int a(int i10, Object obj, Object obj2) {
        return CodedOutputStream.S(i10) + CodedOutputStream.A(b(this.f12638a, obj, obj2));
    }

    a c() {
        return this.f12638a;
    }
}
