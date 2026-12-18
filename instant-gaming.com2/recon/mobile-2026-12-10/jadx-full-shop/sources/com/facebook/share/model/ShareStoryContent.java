package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.k;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ShareStoryContent extends ShareContent<ShareStoryContent, Object> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ShareMedia f8819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SharePhoto f8820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f8821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f8822n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f8818o = new b(null);
    public static final Parcelable.Creator<ShareStoryContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareStoryContent createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new ShareStoryContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareStoryContent[] newArray(int i10) {
            return new ShareStoryContent[i10];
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
    public ShareStoryContent(Parcel parcel) {
        super(parcel);
        j.f(parcel, "parcel");
        this.f8819k = (ShareMedia) parcel.readParcelable(ShareMedia.class.getClassLoader());
        this.f8820l = (SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader());
        this.f8821m = g(parcel);
        this.f8822n = parcel.readString();
    }

    private final List g(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return k.k0(arrayList);
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String h() {
        return this.f8822n;
    }

    public final ShareMedia i() {
        return this.f8819k;
    }

    public final List j() {
        List list = this.f8821m;
        if (list != null) {
            return k.k0(list);
        }
        return null;
    }

    public final SharePhoto k() {
        return this.f8820l;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f8819k, 0);
        out.writeParcelable(this.f8820l, 0);
        out.writeStringList(j());
        out.writeString(this.f8822n);
    }
}
