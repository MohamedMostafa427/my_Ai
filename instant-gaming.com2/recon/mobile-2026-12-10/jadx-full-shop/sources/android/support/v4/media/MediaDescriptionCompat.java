package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f336a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f337c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CharSequence f338e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CharSequence f339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bitmap f340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Uri f341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Bundle f342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Uri f343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f344m;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f348d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f349e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f350f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f351g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f352h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f345a, this.f346b, this.f347c, this.f348d, this.f349e, this.f350f, this.f351g, this.f352h);
        }

        public b b(CharSequence charSequence) {
            this.f348d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f351g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f349e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f350f = uri;
            return this;
        }

        public b f(String str) {
            this.f345a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f352h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f347c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f346b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f336a = str;
        this.f337c = charSequence;
        this.f338e = charSequence2;
        this.f339h = charSequence3;
        this.f340i = bitmap;
        this.f341j = uri;
        this.f342k = bundle;
        this.f343l = uri2;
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
        mediaDescriptionCompatA.f344m = obj;
        return mediaDescriptionCompatA;
    }

    public Object b() {
        Object obj = this.f344m;
        if (obj != null) {
            return obj;
        }
        Object objB = c.a.b();
        c.a.g(objB, this.f336a);
        c.a.i(objB, this.f337c);
        c.a.h(objB, this.f338e);
        c.a.c(objB, this.f339h);
        c.a.e(objB, this.f340i);
        c.a.f(objB, this.f341j);
        c.a.d(objB, this.f342k);
        d.a.a(objB, this.f343l);
        Object objA = c.a.a(objB);
        this.f344m = objA;
        return objA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f337c) + ", " + ((Object) this.f338e) + ", " + ((Object) this.f339h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        c.i(b(), parcel, i10);
    }
}
