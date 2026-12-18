package Model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class DownloadDataFile implements Parcelable {
    public static final Parcelable.Creator<DownloadDataFile> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadDataFile createFromParcel(Parcel parcel) {
            return new DownloadDataFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownloadDataFile[] newArray(int i10) {
            return new DownloadDataFile[i10];
        }
    }

    public DownloadDataFile(String str, String str2, String str3) {
        this.f1a = str;
        this.f2c = str2;
        this.f3e = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f1a);
        parcel.writeString(this.f2c);
        parcel.writeString(this.f3e);
    }

    protected DownloadDataFile(Parcel parcel) {
        this.f1a = parcel.readString();
        this.f2c = parcel.readString();
        this.f3e = parcel.readString();
    }
}
