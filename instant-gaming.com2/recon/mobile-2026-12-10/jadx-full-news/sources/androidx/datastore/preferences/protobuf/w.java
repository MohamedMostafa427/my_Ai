package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f3310c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f3311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f3312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f3313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f3314d;

        public a(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f3311a = fieldType;
            this.f3312b = obj;
            this.f3313c = fieldType2;
            this.f3314d = obj2;
        }
    }

    private w(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f3308a = new a(fieldType, obj, fieldType2, obj2);
        this.f3309b = obj;
        this.f3310c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return o.b(aVar.f3311a, 1, obj) + o.b(aVar.f3313c, 2, obj2);
    }

    public static w d(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        return new w(fieldType, obj, fieldType2, obj2);
    }

    static void e(CodedOutputStream codedOutputStream, a aVar, Object obj, Object obj2) {
        o.u(codedOutputStream, aVar.f3311a, 1, obj);
        o.u(codedOutputStream, aVar.f3313c, 2, obj2);
    }

    public int a(int i10, Object obj, Object obj2) {
        return CodedOutputStream.O(i10) + CodedOutputStream.y(b(this.f3308a, obj, obj2));
    }

    a c() {
        return this.f3308a;
    }
}
