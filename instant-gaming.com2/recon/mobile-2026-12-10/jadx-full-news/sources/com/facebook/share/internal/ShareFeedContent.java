package com.facebook.share.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ShareFeedContent extends ShareContent<ShareFeedContent, Object> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f8710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f8711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f8712n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f8713o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f8714p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f8715q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f8708r = new b(null);
    public static final Parcelable.Creator<ShareFeedContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareFeedContent createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ShareFeedContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareFeedContent[] newArray(int i10) {
            return new ShareFeedContent[i10];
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
    public ShareFeedContent(Parcel parcel) {
        super(parcel);
        k.f(parcel, "parcel");
        this.f8709k = parcel.readString();
        this.f8710l = parcel.readString();
        this.f8711m = parcel.readString();
        this.f8712n = parcel.readString();
        this.f8713o = parcel.readString();
        this.f8714p = parcel.readString();
        this.f8715q = parcel.readString();
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String h() {
        return this.f8710l;
    }

    public final String i() {
        return this.f8712n;
    }

    public final String j() {
        return this.f8713o;
    }

    public final String k() {
        return this.f8711m;
    }

    public final String l() {
        return this.f8715q;
    }

    public final String m() {
        return this.f8714p;
    }

    public final String n() {
        return this.f8709k;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f8709k);
        out.writeString(this.f8710l);
        out.writeString(this.f8711m);
        out.writeString(this.f8712n);
        out.writeString(this.f8713o);
        out.writeString(this.f8714p);
        out.writeString(this.f8715q);
    }
}
