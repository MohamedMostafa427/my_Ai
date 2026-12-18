package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareContent.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShareContent<M extends ShareContent<M, B>, B extends a> implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f8754a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f8755c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8756e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ShareHashtag f8759j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f8760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f8761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f8763d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f8764e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ShareHashtag f8765f;

        public final Uri a() {
            return this.f8760a;
        }

        public final ShareHashtag b() {
            return this.f8765f;
        }

        public final String c() {
            return this.f8763d;
        }

        public final List d() {
            return this.f8761b;
        }

        public final String e() {
            return this.f8762c;
        }

        public final String f() {
            return this.f8764e;
        }

        public a g(ShareContent shareContent) {
            if (shareContent != null) {
                return h(shareContent.a()).j(shareContent.c()).k(shareContent.d()).i(shareContent.b()).l(shareContent.e()).m(shareContent.f());
            }
            k.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a h(Uri uri) {
            this.f8760a = uri;
            k.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a i(String str) {
            this.f8763d = str;
            k.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a j(List list) {
            this.f8761b = list == null ? null : Collections.unmodifiableList(list);
            k.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a k(String str) {
            this.f8762c = str;
            k.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a l(String str) {
            this.f8764e = str;
            k.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a m(ShareHashtag shareHashtag) {
            this.f8765f = shareHashtag;
            k.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }
    }

    protected ShareContent(a builder) {
        k.f(builder, "builder");
        this.f8754a = builder.a();
        this.f8755c = builder.d();
        this.f8756e = builder.e();
        this.f8757h = builder.c();
        this.f8758i = builder.f();
        this.f8759j = builder.b();
    }

    private final List g(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final Uri a() {
        return this.f8754a;
    }

    public final String b() {
        return this.f8757h;
    }

    public final List c() {
        return this.f8755c;
    }

    public final String d() {
        return this.f8756e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f8758i;
    }

    public final ShareHashtag f() {
        return this.f8759j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        k.f(out, "out");
        out.writeParcelable(this.f8754a, 0);
        out.writeStringList(this.f8755c);
        out.writeString(this.f8756e);
        out.writeString(this.f8757h);
        out.writeString(this.f8758i);
        out.writeParcelable(this.f8759j, 0);
    }

    protected ShareContent(Parcel parcel) {
        k.f(parcel, "parcel");
        this.f8754a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8755c = g(parcel);
        this.f8756e = parcel.readString();
        this.f8757h = parcel.readString();
        this.f8758i = parcel.readString();
        this.f8759j = new ShareHashtag.a().d(parcel).a();
    }
}
