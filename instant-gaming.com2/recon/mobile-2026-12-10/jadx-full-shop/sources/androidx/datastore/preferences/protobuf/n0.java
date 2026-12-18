package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class n0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f3256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f3258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3259d;

    n0(c0 c0Var, String str, Object[] objArr) {
        this.f3256a = c0Var;
        this.f3257b = str;
        this.f3258c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3259d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f3259d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public boolean a() {
        return (this.f3259d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public c0 b() {
        return this.f3256a;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public ProtoSyntax c() {
        int i10 = this.f3259d;
        if ((i10 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i10 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    Object[] d() {
        return this.f3258c;
    }

    String e() {
        return this.f3257b;
    }
}
