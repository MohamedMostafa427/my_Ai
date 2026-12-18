package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class t0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f11810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f11812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11813d;

    t0(h0 h0Var, String str, Object[] objArr) {
        this.f11810a = h0Var;
        this.f11811b = str;
        this.f11812c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f11813d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f11813d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public boolean a() {
        return (this.f11813d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public h0 b() {
        return this.f11810a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f0
    public ProtoSyntax c() {
        return (this.f11813d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    Object[] d() {
        return this.f11812c;
    }

    String e() {
        return this.f11811b;
    }
}
