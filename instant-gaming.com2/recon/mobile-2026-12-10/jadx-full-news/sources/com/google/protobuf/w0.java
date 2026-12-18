package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class w0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f12794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f12796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12797d;

    w0(k0 k0Var, String str, Object[] objArr) {
        this.f12794a = k0Var;
        this.f12795b = str;
        this.f12796c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f12797d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f12797d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.protobuf.i0
    public boolean a() {
        return (this.f12797d & 2) == 2;
    }

    @Override // com.google.protobuf.i0
    public k0 b() {
        return this.f12794a;
    }

    @Override // com.google.protobuf.i0
    public ProtoSyntax c() {
        int i10 = this.f12797d;
        if ((i10 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i10 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    Object[] d() {
        return this.f12796c;
    }

    String e() {
        return this.f12795b;
    }
}
