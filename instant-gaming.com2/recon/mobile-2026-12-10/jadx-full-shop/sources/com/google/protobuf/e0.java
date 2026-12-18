package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f12652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12654c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f12655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f12656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f12657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f12658d;

        public a(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f12655a = fieldType;
            this.f12656b = obj;
            this.f12657c = fieldType2;
            this.f12658d = obj2;
        }
    }

    private e0(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f12652a = new a(fieldType, obj, fieldType2, obj2);
        this.f12653b = obj;
        this.f12654c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return r.d(aVar.f12655a, 1, obj) + r.d(aVar.f12657c, 2, obj2);
    }

    public static e0 d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new e0(fieldType, obj, fieldType2, obj2);
    }

    static void e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        r.y(codedOutputStream, aVar.f12655a, 1, obj);
        r.y(codedOutputStream, aVar.f12657c, 2, obj2);
    }

    public int a(int i10, Object obj, Object obj2) {
        return CodedOutputStream.S(i10) + CodedOutputStream.A(b(this.f12652a, obj, obj2));
    }

    a c() {
        return this.f12652a;
    }
}
