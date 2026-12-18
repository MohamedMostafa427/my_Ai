package androidx.work.multiprocess.parcelable;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.UUID;
import n2.z1;
import q2.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ParcelableWorkInfo implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkInfo f5974a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f5973c = new String[0];
    public static final Parcelable.Creator<ParcelableWorkInfo> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkInfo createFromParcel(Parcel parcel) {
            return new ParcelableWorkInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkInfo[] newArray(int i10) {
            return new ParcelableWorkInfo[i10];
        }
    }

    public ParcelableWorkInfo(WorkInfo workInfo) {
        this.f5974a = workInfo;
    }

    public WorkInfo a() {
        return this.f5974a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5974a.c().toString());
        parcel.writeInt(z1.k(this.f5974a.j()));
        new ParcelableData(this.f5974a.f()).writeToParcel(parcel, i10);
        parcel.writeStringArray((String[]) new ArrayList(this.f5974a.l()).toArray(f5973c));
        new ParcelableData(this.f5974a.h()).writeToParcel(parcel, i10);
        parcel.writeInt(this.f5974a.i());
        parcel.writeInt(this.f5974a.b());
        new ParcelableConstraints(this.f5974a.a()).writeToParcel(parcel, i10);
        parcel.writeLong(this.f5974a.d());
        WorkInfo.b bVarG = this.f5974a.g();
        boolean z10 = bVarG != null;
        c.c(parcel, z10);
        if (z10) {
            parcel.writeLong(bVarG.b());
            parcel.writeLong(bVarG.a());
        }
        parcel.writeLong(this.f5974a.e());
        if (Build.VERSION.SDK_INT >= 31) {
            parcel.writeInt(this.f5974a.k());
        }
    }

    protected ParcelableWorkInfo(Parcel parcel) {
        this.f5974a = new WorkInfo(UUID.fromString(parcel.readString()), z1.g(parcel.readInt()), new HashSet(Arrays.asList(parcel.createStringArray())), new ParcelableData(parcel).a(), new ParcelableData(parcel).a(), parcel.readInt(), parcel.readInt(), new ParcelableConstraints(parcel).a(), parcel.readLong(), c.a(parcel) ? new WorkInfo.b(parcel.readLong(), parcel.readLong()) : null, parcel.readLong(), Build.VERSION.SDK_INT >= 31 ? parcel.readInt() : -256);
    }
}
