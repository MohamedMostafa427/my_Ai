package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.NetworkType;
import androidx.work.d;
import androidx.work.impl.utils.d0;
import androidx.work.impl.utils.w;
import java.util.concurrent.TimeUnit;
import n2.z1;
import q2.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableConstraints implements Parcelable {
    public static final Parcelable.Creator<ParcelableConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f5946a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableConstraints createFromParcel(Parcel parcel) {
            return new ParcelableConstraints(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableConstraints[] newArray(int i10) {
            return new ParcelableConstraints[i10];
        }
    }

    public ParcelableConstraints(d dVar) {
        this.f5946a = dVar;
    }

    public d a() {
        return this.f5946a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(z1.h(this.f5946a.f()));
        c.c(parcel, this.f5946a.h());
        c.c(parcel, this.f5946a.i());
        c.c(parcel, this.f5946a.k());
        c.c(parcel, this.f5946a.j());
        int i11 = Build.VERSION.SDK_INT;
        boolean zG = this.f5946a.g();
        c.c(parcel, zG);
        if (zG) {
            parcel.writeByteArray(z1.j(this.f5946a.c()));
        }
        parcel.writeLong(this.f5946a.a());
        parcel.writeLong(this.f5946a.b());
        if (i11 >= 28) {
            NetworkRequest networkRequestD = this.f5946a.d();
            boolean z10 = networkRequestD != null;
            c.c(parcel, z10);
            if (z10) {
                parcel.writeIntArray(d0.b(networkRequestD));
                parcel.writeIntArray(d0.c(networkRequestD));
            }
        }
    }

    public ParcelableConstraints(Parcel parcel) {
        d.a aVar = new d.a();
        aVar.d(z1.e(parcel.readInt()));
        aVar.e(c.a(parcel));
        aVar.f(c.a(parcel));
        aVar.h(c.a(parcel));
        aVar.g(c.a(parcel));
        if (c.a(parcel)) {
            for (d.c cVar : z1.b(parcel.createByteArray())) {
                aVar.a(cVar.a(), cVar.b());
            }
        }
        long j10 = parcel.readLong();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aVar.i(j10, timeUnit);
        aVar.j(parcel.readLong(), timeUnit);
        if (Build.VERSION.SDK_INT >= 28 && c.a(parcel)) {
            aVar.c(w.a(parcel.createIntArray(), parcel.createIntArray()), NetworkType.NOT_REQUIRED);
        }
        this.f5946a = aVar.b();
    }
}
