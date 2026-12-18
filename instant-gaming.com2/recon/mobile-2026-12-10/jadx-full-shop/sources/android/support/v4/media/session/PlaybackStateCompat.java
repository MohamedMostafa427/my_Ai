package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f382a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f383c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f384e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    List f390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final long f391n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Bundle f392o;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f393a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f394c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f395e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Bundle f396h;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            this.f393a = parcel.readString();
            this.f394c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f395e = parcel.readInt();
            this.f396h = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f394c) + ", mIcon=" + this.f395e + ", mExtras=" + this.f396h;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f393a);
            TextUtils.writeToParcel(this.f394c, parcel, i10);
            parcel.writeInt(this.f395e);
            parcel.writeBundle(this.f396h);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f382a = parcel.readInt();
        this.f383c = parcel.readLong();
        this.f385h = parcel.readFloat();
        this.f389l = parcel.readLong();
        this.f384e = parcel.readLong();
        this.f386i = parcel.readLong();
        this.f388k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f390m = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f391n = parcel.readLong();
        this.f392o = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f387j = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f382a + ", position=" + this.f383c + ", buffered position=" + this.f384e + ", speed=" + this.f385h + ", updated=" + this.f389l + ", actions=" + this.f386i + ", error code=" + this.f387j + ", error message=" + this.f388k + ", custom actions=" + this.f390m + ", active item id=" + this.f391n + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f382a);
        parcel.writeLong(this.f383c);
        parcel.writeFloat(this.f385h);
        parcel.writeLong(this.f389l);
        parcel.writeLong(this.f384e);
        parcel.writeLong(this.f386i);
        TextUtils.writeToParcel(this.f388k, parcel, i10);
        parcel.writeTypedList(this.f390m);
        parcel.writeLong(this.f391n);
        parcel.writeBundle(this.f392o);
        parcel.writeInt(this.f387j);
    }
}
