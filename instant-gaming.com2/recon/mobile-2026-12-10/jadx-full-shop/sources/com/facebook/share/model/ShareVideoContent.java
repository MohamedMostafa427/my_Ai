package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ShareVideoContent extends ShareContent<ShareVideoContent, Object> implements ShareModel {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f8829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SharePhoto f8830m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ShareVideo f8831n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f8827o = new b(null);
    public static final Parcelable.Creator<ShareVideoContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new ShareVideoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent[] newArray(int i10) {
            return new ShareVideoContent[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideoContent(Parcel parcel) {
        super(parcel);
        j.f(parcel, "parcel");
        this.f8828k = parcel.readString();
        this.f8829l = parcel.readString();
        SharePhoto.a aVarJ = new SharePhoto.a().j(parcel);
        this.f8830m = (aVarJ.g() == null && aVarJ.e() == null) ? null : aVarJ.d();
        this.f8831n = new ShareVideo.a().g(parcel).d();
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String h() {
        return this.f8828k;
    }

    public final String i() {
        return this.f8829l;
    }

    public final SharePhoto j() {
        return this.f8830m;
    }

    public final ShareVideo k() {
        return this.f8831n;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f8828k);
        out.writeString(this.f8829l);
        out.writeParcelable(this.f8830m, 0);
        out.writeParcelable(this.f8831n, 0);
    }
}
