package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class ParcelableInterruptRequest implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5954a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5955c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f5953e = new b(null);
    public static final Parcelable.Creator<ParcelableInterruptRequest> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableInterruptRequest createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new ParcelableInterruptRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableInterruptRequest[] newArray(int i10) {
            return new ParcelableInterruptRequest[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    public ParcelableInterruptRequest(String id, int i10) {
        j.f(id, "id");
        this.f5954a = id;
        this.f5955c = i10;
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
        return j.a(this.f5954a, parcelableInterruptRequest.f5954a) && this.f5955c == parcelableInterruptRequest.f5955c;
    }

    public int hashCode() {
        return (this.f5954a.hashCode() * 31) + Integer.hashCode(this.f5955c);
    }

    public String toString() {
        return "ParcelableInterruptRequest(id=" + this.f5954a + ", stopReason=" + this.f5955c + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        j.f(parcel, "parcel");
        parcel.writeString(this.f5954a);
        parcel.writeInt(this.f5955c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParcelableInterruptRequest(Parcel parcel) {
        j.f(parcel, "parcel");
        String string = parcel.readString();
        j.c(string);
        this(string, parcel.readInt());
    }
}
