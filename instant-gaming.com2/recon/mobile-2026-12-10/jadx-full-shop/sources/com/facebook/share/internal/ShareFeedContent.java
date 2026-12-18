package com.facebook.share.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ShareFeedContent extends ShareContent<ShareFeedContent, Object> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f8723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f8724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f8725m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f8726n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f8727o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f8728p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f8729q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f8722r = new b(null);
    public static final Parcelable.Creator<ShareFeedContent> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareFeedContent createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new ShareFeedContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareFeedContent[] newArray(int i10) {
            return new ShareFeedContent[i10];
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
    public ShareFeedContent(Parcel parcel) {
        super(parcel);
        j.f(parcel, "parcel");
        this.f8723k = parcel.readString();
        this.f8724l = parcel.readString();
        this.f8725m = parcel.readString();
        this.f8726n = parcel.readString();
        this.f8727o = parcel.readString();
        this.f8728p = parcel.readString();
        this.f8729q = parcel.readString();
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String h() {
        return this.f8724l;
    }

    public final String i() {
        return this.f8726n;
    }

    public final String j() {
        return this.f8727o;
    }

    public final String k() {
        return this.f8725m;
    }

    public final String l() {
        return this.f8729q;
    }

    public final String m() {
        return this.f8728p;
    }

    public final String n() {
        return this.f8723k;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f8723k);
        out.writeString(this.f8724l);
        out.writeString(this.f8725m);
        out.writeString(this.f8726n);
        out.writeString(this.f8727o);
        out.writeString(this.f8728p);
        out.writeString(this.f8729q);
    }
}
