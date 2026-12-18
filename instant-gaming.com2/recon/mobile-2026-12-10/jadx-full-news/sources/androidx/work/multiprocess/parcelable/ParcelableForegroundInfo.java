package androidx.work.multiprocess.parcelable;

import android.app.Notification;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import q2.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelableForegroundInfo implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f5955a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f5954c = new b(null);
    public static final Parcelable.Creator<ParcelableForegroundInfo> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableForegroundInfo createFromParcel(Parcel parcel) {
            k.f(parcel, "parcel");
            return new ParcelableForegroundInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableForegroundInfo[] newArray(int i10) {
            return new ParcelableForegroundInfo[i10];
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

    public ParcelableForegroundInfo(i foregroundInfo) {
        k.f(foregroundInfo, "foregroundInfo");
        this.f5955a = foregroundInfo;
    }

    public final i a() {
        return this.f5955a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ParcelableForegroundInfo) && k.a(this.f5955a, ((ParcelableForegroundInfo) obj).f5955a);
    }

    public int hashCode() {
        return this.f5955a.hashCode();
    }

    public String toString() {
        return "ParcelableForegroundInfo(foregroundInfo=" + this.f5955a + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        k.f(parcel, "parcel");
        parcel.writeInt(this.f5955a.c());
        parcel.writeParcelable(this.f5955a.b(), i10);
        parcel.writeInt(this.f5955a.a());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParcelableForegroundInfo(Parcel parcel) {
        this(new i(parcel.readInt(), (Notification) c.b(parcel, Notification.class), parcel.readInt()));
        k.f(parcel, "parcel");
    }
}
