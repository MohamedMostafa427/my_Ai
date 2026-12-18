package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.f;
import androidx.work.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableResult implements Parcelable {
    public static final Parcelable.Creator<ParcelableResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.a f5958a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableResult createFromParcel(Parcel parcel) {
            return new ParcelableResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableResult[] newArray(int i10) {
            return new ParcelableResult[i10];
        }
    }

    public ParcelableResult(Parcel parcel) {
        this.f5958a = b(parcel.readInt(), new ParcelableData(parcel).a());
    }

    private static s.a b(int i10, f fVar) {
        if (i10 == 1) {
            return s.a.d();
        }
        if (i10 == 2) {
            return s.a.f(fVar);
        }
        if (i10 == 3) {
            return s.a.b(fVar);
        }
        throw new IllegalStateException("Unknown result type " + i10);
    }

    private static int c(s.a aVar) {
        if (aVar instanceof s.a.b) {
            return 1;
        }
        if (aVar instanceof s.a.c) {
            return 2;
        }
        if (aVar instanceof s.a.C0084a) {
            return 3;
        }
        throw new IllegalStateException("Unknown Result " + aVar);
    }

    public s.a a() {
        return this.f5958a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(c(this.f5958a));
        new ParcelableData(this.f5958a.c()).writeToParcel(parcel, i10);
    }
}
