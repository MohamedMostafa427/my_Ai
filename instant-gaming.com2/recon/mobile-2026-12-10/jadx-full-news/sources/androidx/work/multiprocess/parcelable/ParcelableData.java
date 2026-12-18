package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelableData implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f5953a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f5952c = new b(null);
    public static final Parcelable.Creator<ParcelableData> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableData createFromParcel(Parcel inParcel) {
            k.f(inParcel, "inParcel");
            return new ParcelableData(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableData[] newArray(int i10) {
            return new ParcelableData[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private b() {
        }
    }

    public ParcelableData(f data) {
        k.f(data, "data");
        this.f5953a = data;
    }

    public final f a() {
        return this.f5953a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        k.f(parcel, "parcel");
        parcel.writeByteArray(this.f5953a.k());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParcelableData(Parcel inParcel) {
        f fVarA;
        k.f(inParcel, "inParcel");
        byte[] bArrCreateByteArray = inParcel.createByteArray();
        this((bArrCreateByteArray == null || (fVarA = f.f5530b.a(bArrCreateByteArray)) == null) ? f.f5531c : fVarA);
    }
}
