package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ShareStoryContent extends ShareContent<ShareStoryContent, Object> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ShareMedia f8805k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SharePhoto f8806l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f8807m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f8808n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f8804o = new b(null);
    public static final Parcelable.Creator<ShareStoryContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareStoryContent createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ShareStoryContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareStoryContent[] newArray(int i10) {
            return new ShareStoryContent[i10];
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
    public ShareStoryContent(Parcel parcel) {
        super(parcel);
        k.f(parcel, "parcel");
        this.f8805k = (ShareMedia) parcel.readParcelable(ShareMedia.class.getClassLoader());
        this.f8806l = (SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader());
        this.f8807m = g(parcel);
        this.f8808n = parcel.readString();
    }

    private final List g(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return kotlin.collections.k.k0(arrayList);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String h() {
        return this.f8808n;
    }

    public final ShareMedia i() {
        return this.f8805k;
    }

    public final List j() {
        List list = this.f8807m;
        if (list != null) {
            return kotlin.collections.k.k0(list);
        }
        return null;
    }

    public final SharePhoto k() {
        return this.f8806l;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f8805k, 0);
        out.writeParcelable(this.f8806l, 0);
        out.writeStringList(j());
        out.writeString(this.f8808n);
    }
}
