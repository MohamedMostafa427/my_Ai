package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkerParameters;
import androidx.work.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ParcelableWorkerParameters implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkerParameters> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f5979a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f5980c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f5981e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WorkerParameters.a f5982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f5984j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkerParameters createFromParcel(Parcel parcel) {
            return new ParcelableWorkerParameters(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableWorkerParameters[] newArray(int i10) {
            return new ParcelableWorkerParameters[i10];
        }
    }

    public ParcelableWorkerParameters(WorkerParameters workerParameters) {
        this.f5979a = workerParameters.d();
        this.f5980c = workerParameters.e();
        this.f5981e = workerParameters.h();
        this.f5982h = workerParameters.g();
        this.f5983i = workerParameters.f();
        this.f5984j = workerParameters.c();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5979a.toString());
        new ParcelableData(this.f5980c).writeToParcel(parcel, i10);
        parcel.writeStringList(new ArrayList(this.f5981e));
        new ParcelableRuntimeExtras(this.f5982h).writeToParcel(parcel, i10);
        parcel.writeInt(this.f5983i);
        parcel.writeInt(this.f5984j);
    }

    public ParcelableWorkerParameters(Parcel parcel) {
        this.f5979a = UUID.fromString(parcel.readString());
        this.f5980c = new ParcelableData(parcel).a();
        this.f5981e = new HashSet(parcel.createStringArrayList());
        this.f5982h = new ParcelableRuntimeExtras(parcel).a();
        this.f5983i = parcel.readInt();
        this.f5984j = parcel.readInt();
    }
}
