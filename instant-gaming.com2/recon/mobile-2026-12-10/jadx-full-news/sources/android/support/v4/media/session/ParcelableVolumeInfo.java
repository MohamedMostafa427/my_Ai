package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f382a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f383c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f384e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f386i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f382a = parcel.readInt();
        this.f384e = parcel.readInt();
        this.f385h = parcel.readInt();
        this.f386i = parcel.readInt();
        this.f383c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f382a);
        parcel.writeInt(this.f384e);
        parcel.writeInt(this.f385h);
        parcel.writeInt(this.f386i);
        parcel.writeInt(this.f383c);
    }
}
