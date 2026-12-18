package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ShareVideoContent extends ShareContent<ShareVideoContent, Object> implements ShareModel {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f8815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SharePhoto f8816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ShareVideo f8817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f8813o = new b(null);
    public static final Parcelable.Creator<ShareVideoContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ShareVideoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareVideoContent[] newArray(int i10) {
            return new ShareVideoContent[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        k.f(parcel, "parcel");
        this.f8814k = parcel.readString();
        this.f8815l = parcel.readString();
        SharePhoto.a aVarJ = new SharePhoto.a().j(parcel);
        this.f8816m = (aVarJ.g() == null && aVarJ.e() == null) ? null : aVarJ.d();
        this.f8817n = new ShareVideo.a().g(parcel).d();
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String h() {
        return this.f8814k;
    }

    public final String i() {
        return this.f8815l;
    }

    public final SharePhoto j() {
        return this.f8816m;
    }

    public final ShareVideo k() {
        return this.f8817n;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f8814k);
        out.writeString(this.f8815l);
        out.writeParcelable(this.f8816m, 0);
        out.writeParcelable(this.f8817n, 0);
    }
}
