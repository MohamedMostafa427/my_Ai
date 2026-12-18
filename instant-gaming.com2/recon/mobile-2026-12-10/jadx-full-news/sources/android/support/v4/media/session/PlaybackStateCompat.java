package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f387a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f388c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f389e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    List f395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final long f396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Bundle f397o;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f398a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f399c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f400e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Bundle f401h;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        CustomAction(Parcel parcel) {
            this.f398a = parcel.readString();
            this.f399c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f400e = parcel.readInt();
            this.f401h = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f399c) + ", mIcon=" + this.f400e + ", mExtras=" + this.f401h;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f398a);
            TextUtils.writeToParcel(this.f399c, parcel, i10);
            parcel.writeInt(this.f400e);
            parcel.writeBundle(this.f401h);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f387a = parcel.readInt();
        this.f388c = parcel.readLong();
        this.f390h = parcel.readFloat();
        this.f394l = parcel.readLong();
        this.f389e = parcel.readLong();
        this.f391i = parcel.readLong();
        this.f393k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f395m = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f396n = parcel.readLong();
        this.f397o = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f392j = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f387a + ", position=" + this.f388c + ", buffered position=" + this.f389e + ", speed=" + this.f390h + ", updated=" + this.f394l + ", actions=" + this.f391i + ", error code=" + this.f392j + ", error message=" + this.f393k + ", custom actions=" + this.f395m + ", active item id=" + this.f396n + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f387a);
        parcel.writeLong(this.f388c);
        parcel.writeFloat(this.f390h);
        parcel.writeLong(this.f394l);
        parcel.writeLong(this.f389e);
        parcel.writeLong(this.f391i);
        TextUtils.writeToParcel(this.f393k, parcel, i10);
        parcel.writeTypedList(this.f395m);
        parcel.writeLong(this.f396n);
        parcel.writeBundle(this.f397o);
        parcel.writeInt(this.f392j);
    }
}
