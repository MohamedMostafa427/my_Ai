package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a0 extends d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f10711c;

    a0() {
    }

    @Override // com.google.android.play.core.appupdate.d.a
    public final d a() {
        if (this.f10711c == 3) {
            return new c0(this.f10709a, this.f10710b, null);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f10711c & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.f10711c & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.play.core.appupdate.d.a
    public final d.a b(boolean z10) {
        this.f10710b = z10;
        this.f10711c = (byte) (this.f10711c | 2);
        return this;
    }

    public final d.a c(int i10) {
        this.f10709a = i10;
        this.f10711c = (byte) (this.f10711c | 1);
        return this;
    }
}
