package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareContent.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShareContent<M extends ShareContent<M, B>, B extends a> implements ShareModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f8768a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f8769c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8770e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ShareHashtag f8773j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f8774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f8775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f8777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f8778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ShareHashtag f8779f;

        public final Uri a() {
            return this.f8774a;
        }

        public final ShareHashtag b() {
            return this.f8779f;
        }

        public final String c() {
            return this.f8777d;
        }

        public final List d() {
            return this.f8775b;
        }

        public final String e() {
            return this.f8776c;
        }

        public final String f() {
            return this.f8778e;
        }

        public a g(ShareContent shareContent) {
            if (shareContent != null) {
                return h(shareContent.a()).j(shareContent.c()).k(shareContent.d()).i(shareContent.b()).l(shareContent.e()).m(shareContent.f());
            }
            j.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a h(Uri uri) {
            this.f8774a = uri;
            j.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a i(String str) {
            this.f8777d = str;
            j.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a j(List list) {
            this.f8775b = list == null ? null : Collections.unmodifiableList(list);
            j.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a k(String str) {
            this.f8776c = str;
            j.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a l(String str) {
            this.f8778e = str;
            j.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }

        public final a m(ShareHashtag shareHashtag) {
            this.f8779f = shareHashtag;
            j.d(this, "null cannot be cast to non-null type B of com.facebook.share.model.ShareContent.Builder");
            return this;
        }
    }

    protected ShareContent(a builder) {
        j.f(builder, "builder");
        this.f8768a = builder.a();
        this.f8769c = builder.d();
        this.f8770e = builder.e();
        this.f8771h = builder.c();
        this.f8772i = builder.f();
        this.f8773j = builder.b();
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
        return this.f8768a;
    }

    public final String b() {
        return this.f8771h;
    }

    public final List c() {
        return this.f8769c;
    }

    public final String d() {
        return this.f8770e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f8772i;
    }

    public final ShareHashtag f() {
        return this.f8773j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        j.f(out, "out");
        out.writeParcelable(this.f8768a, 0);
        out.writeStringList(this.f8769c);
        out.writeString(this.f8770e);
        out.writeString(this.f8771h);
        out.writeString(this.f8772i);
        out.writeParcelable(this.f8773j, 0);
    }

    protected ShareContent(Parcel parcel) {
        j.f(parcel, "parcel");
        this.f8768a = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8769c = g(parcel);
        this.f8770e = parcel.readString();
        this.f8771h = parcel.readString();
        this.f8772i = parcel.readString();
        this.f8773j = new ShareHashtag.a().d(parcel).a();
    }
}
