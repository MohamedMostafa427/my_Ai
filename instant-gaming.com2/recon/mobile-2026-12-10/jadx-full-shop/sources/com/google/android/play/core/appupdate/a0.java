package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a0 extends d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f10725c;

    a0() {
    }

    @Override // com.google.android.play.core.appupdate.d.a
    public final d a() {
        if (this.f10725c == 3) {
            return new c0(this.f10723a, this.f10724b, null);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f10725c & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.f10725c & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.play.core.appupdate.d.a
    public final d.a b(boolean z10) {
        this.f10724b = z10;
        this.f10725c = (byte) (this.f10725c | 2);
        return this;
    }

    public final d.a c(int i10) {
        this.f10723a = i10;
        this.f10725c = (byte) (this.f10725c | 1);
        return this;
    }
}
