package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f377a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f378c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f379e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f381i;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f377a = parcel.readInt();
        this.f379e = parcel.readInt();
        this.f380h = parcel.readInt();
        this.f381i = parcel.readInt();
        this.f378c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f377a);
        parcel.writeInt(this.f379e);
        parcel.writeInt(this.f380h);
        parcel.writeInt(this.f381i);
        parcel.writeInt(this.f378c);
    }
}
