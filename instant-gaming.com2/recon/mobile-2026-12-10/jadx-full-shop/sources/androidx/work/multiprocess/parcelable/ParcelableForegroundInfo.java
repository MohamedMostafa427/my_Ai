package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import q2.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class ParcelableForegroundInfo implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f5950a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f5949c = new b(null);
    public static final Parcelable.Creator<ParcelableForegroundInfo> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableForegroundInfo createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new ParcelableForegroundInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableForegroundInfo[] newArray(int i10) {
            return new ParcelableForegroundInfo[i10];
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

    public ParcelableForegroundInfo(i foregroundInfo) {
        j.f(foregroundInfo, "foregroundInfo");
        this.f5950a = foregroundInfo;
    }

    public final i a() {
        return this.f5950a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ParcelableForegroundInfo) && j.a(this.f5950a, ((ParcelableForegroundInfo) obj).f5950a);
    }

    public int hashCode() {
        return this.f5950a.hashCode();
    }

    public String toString() {
        return "ParcelableForegroundInfo(foregroundInfo=" + this.f5950a + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        j.f(parcel, "parcel");
        parcel.writeInt(this.f5950a.c());
        parcel.writeParcelable(this.f5950a.b(), i10);
        parcel.writeInt(this.f5950a.a());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParcelableForegroundInfo(Parcel parcel) {
        this(new i(parcel.readInt(), (Notification) c.b(parcel, Notification.class), parcel.readInt()));
        j.f(parcel, "parcel");
    }
}
