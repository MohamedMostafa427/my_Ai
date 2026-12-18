package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zza extends ReviewInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingIntent f11251a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11252c;

    zza(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f11251a = pendingIntent;
        this.f11252c = z10;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final PendingIntent a() {
        return this.f11251a;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final boolean b() {
        return this.f11252c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.f11251a.equals(reviewInfo.a()) && this.f11252c == reviewInfo.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f11251a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f11252c ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f11251a.toString() + ", isNoOp=" + this.f11252c + "}";
    }
}
