package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f341a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f342c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CharSequence f343e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CharSequence f344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bitmap f345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Uri f346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Bundle f347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Uri f348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f349m;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(c.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f354e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f355f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f356g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f357h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f350a, this.f351b, this.f352c, this.f353d, this.f354e, this.f355f, this.f356g, this.f357h);
        }

        public b b(CharSequence charSequence) {
            this.f353d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f356g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f354e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f355f = uri;
            return this;
        }

        public b f(String str) {
            this.f350a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f357h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f352c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f351b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f341a = str;
        this.f342c = charSequence;
        this.f343e = charSequence2;
        this.f344h = charSequence3;
        this.f345i = bitmap;
        this.f346j = uri;
        this.f347k = bundle;
        this.f348l = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        b bVar = new b();
        bVar.f(c.f(obj));
        bVar.i(c.h(obj));
        bVar.h(c.g(obj));
        bVar.b(c.b(obj));
        bVar.d(c.d(obj));
        bVar.e(c.e(obj));
        Bundle bundleC = c.c(obj);
        if (bundleC != null) {
            MediaSessionCompat.a(bundleC);
            uri = (Uri) bundleC.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = bundleC;
        } else if (!bundleC.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleC.size() != 2) {
            bundleC.remove("android.support.v4.media.description.MEDIA_URI");
            bundleC.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleC;
        }
        bVar.c(bundle);
        if (uri != null) {
            bVar.g(uri);
        } else {
            bVar.g(d.a(obj));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = bVar.a();
        mediaDescriptionCompatA.f349m = obj;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        Object obj = this.f349m;
        if (obj != null) {
            return obj;
        }
        Object objB = c.a.b();
        c.a.g(objB, this.f341a);
        c.a.i(objB, this.f342c);
        c.a.h(objB, this.f343e);
        c.a.c(objB, this.f344h);
        c.a.e(objB, this.f345i);
        c.a.f(objB, this.f346j);
        c.a.d(objB, this.f347k);
        d.a.a(objB, this.f348l);
        Object objA = c.a.a(objB);
        this.f349m = objA;
        return objA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f342c) + ", " + ((Object) this.f343e) + ", " + ((Object) this.f344h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        c.i(b(), parcel, i10);
    }
}
