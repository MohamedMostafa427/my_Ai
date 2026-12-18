package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelableInterruptRequest implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5959a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5960c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f5958e = new b(null);
    public static final Parcelable.Creator<ParcelableInterruptRequest> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableInterruptRequest createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ParcelableInterruptRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableInterruptRequest[] newArray(int i10) {
            return new ParcelableInterruptRequest[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    public ParcelableInterruptRequest(String id, int i10) {
        k.f(id, "id");
        this.f5959a = id;
        this.f5960c = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParcelableInterruptRequest)) {
            return false;
        }
        ParcelableInterruptRequest parcelableInterruptRequest = (ParcelableInterruptRequest) obj;
        return k.a(this.f5959a, parcelableInterruptRequest.f5959a) && this.f5960c == parcelableInterruptRequest.f5960c;
    }

    public int hashCode() {
        return (this.f5959a.hashCode() * 31) + Integer.hashCode(this.f5960c);
    }

    public String toString() {
        return "ParcelableInterruptRequest(id=" + this.f5959a + ", stopReason=" + this.f5960c + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        k.f(parcel, "parcel");
        parcel.writeString(this.f5959a);
        parcel.writeInt(this.f5960c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParcelableInterruptRequest(Parcel parcel) {
        k.f(parcel, "parcel");
        String string = parcel.readString();
        k.c(string);
        this(string, parcel.readInt());
    }
}
