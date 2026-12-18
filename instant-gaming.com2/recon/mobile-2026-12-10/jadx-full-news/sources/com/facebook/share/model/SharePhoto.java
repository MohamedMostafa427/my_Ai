package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class SharePhoto extends ShareMedia<SharePhoto, a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap f8791c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri f8792e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f8793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ShareMedia.Type f8795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f8790k = new c(null);
    public static final Parcelable.Creator<SharePhoto> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends ShareMedia.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final C0119a f8796g = new C0119a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f8797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Uri f8798d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8799e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f8800f;

        /* JADX INFO: renamed from: com.facebook.share.model.SharePhoto$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0119a {
            public /* synthetic */ C0119a(f fVar) {
                this();
            }

            public final List a(Parcel parcel) {
                k.f(parcel, "parcel");
                List listA = ShareMedia.a.f8775b.a(parcel);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA) {
                    if (obj instanceof SharePhoto) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            public final void b(Parcel out, int i10, List photos) {
                k.f(out, "out");
                k.f(photos, "photos");
                out.writeParcelableArray((SharePhoto[]) photos.toArray(new SharePhoto[0]), i10);
            }

            private C0119a() {
            }
        }

        public SharePhoto d() {
            return new SharePhoto(this, null);
        }

        public final Bitmap e() {
            return this.f8797c;
        }

        public final String f() {
            return this.f8800f;
        }

        public final Uri g() {
            return this.f8798d;
        }

        public final boolean h() {
            return this.f8799e;
        }

        public a i(SharePhoto sharePhoto) {
            return sharePhoto == null ? this : ((a) super.b(sharePhoto)).k(sharePhoto.c()).m(sharePhoto.e()).n(sharePhoto.f()).l(sharePhoto.d());
        }

        public final a j(Parcel parcel) {
            k.f(parcel, "parcel");
            return i((SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader()));
        }

        public final a k(Bitmap bitmap) {
            this.f8797c = bitmap;
            return this;
        }

        public final a l(String str) {
            this.f8800f = str;
            return this;
        }

        public final a m(Uri uri) {
            this.f8798d = uri;
            return this;
        }

        public final a n(boolean z10) {
            this.f8799e = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharePhoto createFromParcel(Parcel source) {
            k.f(source, "source");
            return new SharePhoto(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SharePhoto[] newArray(int i10) {
            return new SharePhoto[i10];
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

    public /* synthetic */ SharePhoto(a aVar, f fVar) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareMedia
    public ShareMedia.Type b() {
        return this.f8795j;
    }

    public final Bitmap c() {
        return this.f8791c;
    }

    public final String d() {
        return this.f8794i;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Uri e() {
        return this.f8792e;
    }

    public final boolean f() {
        return this.f8793h;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f8791c, 0);
        out.writeParcelable(this.f8792e, 0);
        out.writeByte(this.f8793h ? (byte) 1 : (byte) 0);
        out.writeString(this.f8794i);
    }

    private SharePhoto(a aVar) {
        super(aVar);
        this.f8795j = ShareMedia.Type.PHOTO;
        this.f8791c = aVar.e();
        this.f8792e = aVar.g();
        this.f8793h = aVar.h();
        this.f8794i = aVar.f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhoto(Parcel parcel) {
        super(parcel);
        k.f(parcel, "parcel");
        this.f8795j = ShareMedia.Type.PHOTO;
        this.f8791c = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.f8792e = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8793h = parcel.readByte() != 0;
        this.f8794i = parcel.readString();
    }
}
