package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class SharePhoto extends ShareMedia<SharePhoto, a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap f8805c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri f8806e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f8807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ShareMedia.Type f8809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f8804k = new c(null);
    public static final Parcelable.Creator<SharePhoto> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends ShareMedia.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final C0119a f8810g = new C0119a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f8811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Uri f8812d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8813e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f8814f;

        /* JADX INFO: renamed from: com.facebook.share.model.SharePhoto$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0119a {
            public /* synthetic */ C0119a(f fVar) {
                this();
            }

            public final List a(Parcel parcel) {
                j.f(parcel, "parcel");
                List listA = ShareMedia.a.f8789b.a(parcel);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA) {
                    if (obj instanceof SharePhoto) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            public final void b(Parcel out, int i10, List photos) {
                j.f(out, "out");
                j.f(photos, "photos");
                out.writeParcelableArray((SharePhoto[]) photos.toArray(new SharePhoto[0]), i10);
            }

            private C0119a() {
            }
        }

        public SharePhoto d() {
            return new SharePhoto(this, null);
        }

        public final Bitmap e() {
            return this.f8811c;
        }

        public final String f() {
            return this.f8814f;
        }

        public final Uri g() {
            return this.f8812d;
        }

        public final boolean h() {
            return this.f8813e;
        }

        public a i(SharePhoto sharePhoto) {
            return sharePhoto == null ? this : ((a) super.b(sharePhoto)).k(sharePhoto.c()).m(sharePhoto.e()).n(sharePhoto.f()).l(sharePhoto.d());
        }

        public final a j(Parcel parcel) {
            j.f(parcel, "parcel");
            return i((SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader()));
        }

        public final a k(Bitmap bitmap) {
            this.f8811c = bitmap;
            return this;
        }

        public final a l(String str) {
            this.f8814f = str;
            return this;
        }

        public final a m(Uri uri) {
            this.f8812d = uri;
            return this;
        }

        public final a n(boolean z10) {
            this.f8813e = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharePhoto createFromParcel(Parcel source) {
            j.f(source, "source");
            return new SharePhoto(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SharePhoto[] newArray(int i10) {
            return new SharePhoto[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        return this.f8809j;
    }

    public final Bitmap c() {
        return this.f8805c;
    }

    public final String d() {
        return this.f8808i;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Uri e() {
        return this.f8806e;
    }

    public final boolean f() {
        return this.f8807h;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        j.f(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeParcelable(this.f8805c, 0);
        dest.writeParcelable(this.f8806e, 0);
        dest.writeByte(this.f8807h ? (byte) 1 : (byte) 0);
        dest.writeString(this.f8808i);
    }

    private SharePhoto(a aVar) {
        super(aVar);
        this.f8809j = ShareMedia.Type.PHOTO;
        this.f8805c = aVar.e();
        this.f8806e = aVar.g();
        this.f8807h = aVar.h();
        this.f8808i = aVar.f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhoto(Parcel parcel) {
        super(parcel);
        j.f(parcel, "parcel");
        this.f8809j = ShareMedia.Type.PHOTO;
        this.f8805c = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.f8806e = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8807h = parcel.readByte() != 0;
        this.f8808i = parcel.readString();
    }
}
