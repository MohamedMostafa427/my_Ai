package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f3305c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f3306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f3307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f3308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f3309d;

        public a(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f3306a = fieldType;
            this.f3307b = obj;
            this.f3308c = fieldType2;
            this.f3309d = obj2;
        }
    }

    private w(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f3303a = new a(fieldType, obj, fieldType2, obj2);
        this.f3304b = obj;
        this.f3305c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return o.b(aVar.f3306a, 1, obj) + o.b(aVar.f3308c, 2, obj2);
    }

    public static w d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new w(fieldType, obj, fieldType2, obj2);
    }

    static void e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        o.u(codedOutputStream, aVar.f3306a, 1, obj);
        o.u(codedOutputStream, aVar.f3308c, 2, obj2);
    }

    public int a(int i10, Object obj, Object obj2) {
        return CodedOutputStream.O(i10) + CodedOutputStream.y(b(this.f3303a, obj, obj2));
    }

    a c() {
        return this.f3303a;
    }
}
