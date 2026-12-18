package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class ParcelableData implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f5948a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f5947c = new b(null);
    public static final Parcelable.Creator<ParcelableData> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableData createFromParcel(Parcel inParcel) {
            j.f(inParcel, "inParcel");
            return new ParcelableData(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableData[] newArray(int i10) {
            return new ParcelableData[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public ParcelableData(f data) {
        j.f(data, "data");
        this.f5948a = data;
    }

    public final f a() {
        return this.f5948a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        j.f(parcel, "parcel");
        parcel.writeByteArray(this.f5948a.k());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParcelableData(Parcel inParcel) {
        f fVarA;
        j.f(inParcel, "inParcel");
        byte[] bArrCreateByteArray = inParcel.createByteArray();
        this((bArrCreateByteArray == null || (fVarA = f.f5525b.a(bArrCreateByteArray)) == null) ? f.f5526c : fVarA);
    }
}
