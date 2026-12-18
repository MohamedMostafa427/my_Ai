package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkerParameters;
import androidx.work.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkerParameters implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkerParameters> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f5974a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f5975c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f5976e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WorkerParameters.a f5977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f5979j;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        this.f5974a = workerParameters.d();
        this.f5975c = workerParameters.e();
        this.f5976e = workerParameters.h();
        this.f5977h = workerParameters.g();
        this.f5978i = workerParameters.f();
        this.f5979j = workerParameters.c();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f5974a.toString());
        new ParcelableData(this.f5975c).writeToParcel(parcel, i10);
        parcel.writeStringList(new ArrayList(this.f5976e));
        new ParcelableRuntimeExtras(this.f5977h).writeToParcel(parcel, i10);
        parcel.writeInt(this.f5978i);
        parcel.writeInt(this.f5979j);
    }

    public ParcelableWorkerParameters(Parcel parcel) {
        this.f5974a = UUID.fromString(parcel.readString());
        this.f5975c = new ParcelableData(parcel).a();
        this.f5976e = new HashSet(parcel.createStringArrayList());
        this.f5977h = new ParcelableRuntimeExtras(parcel).a();
        this.f5978i = parcel.readInt();
        this.f5979j = parcel.readInt();
    }
}
