package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ShareVideo extends ShareMedia<ShareVideo, a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f8810c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ShareMedia.Type f8811e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f8809h = new c(null);
    public static final Parcelable.Creator<ShareVideo> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends ShareMedia.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Uri f8812c;

        public ShareVideo d() {
            return new ShareVideo(this, null);
        }

        public final Uri e() {
            return this.f8812c;
        }

        public a f(ShareVideo shareVideo) {
            return shareVideo == null ? this : h(shareVideo.c());
        }

        public final a g(Parcel parcel) {
            k.f(parcel, "parcel");
            return f((ShareVideo) parcel.readParcelable(ShareVideo.class.getClassLoader()));
        }

        public final a h(Uri uri) {
            this.f8812c = uri;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareVideo createFromParcel(Parcel source) {
            k.f(source, "source");
            return new ShareVideo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareVideo[] newArray(int i10) {
            return new ShareVideo[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {
        public /* synthetic */ c(f fVar) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ ShareVideo(a aVar, f fVar) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareMedia
    public ShareMedia.Type b() {
        return this.f8811e;
    }

    public final Uri c() {
        return this.f8810c;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f8810c, 0);
    }

    private ShareVideo(a aVar) {
        super(aVar);
        this.f8811e = ShareMedia.Type.VIDEO;
        this.f8810c = aVar.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideo(Parcel parcel) {
        super(parcel);
        k.f(parcel, "parcel");
        this.f8811e = ShareMedia.Type.VIDEO;
        this.f8810c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
