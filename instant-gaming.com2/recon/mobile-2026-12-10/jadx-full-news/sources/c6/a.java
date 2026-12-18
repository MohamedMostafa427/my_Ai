package c6;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final IBinder f6381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f6382i;

    protected a(IBinder iBinder, String str) {
        this.f6381h = iBinder;
        this.f6382i = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f6381h;
    }

    protected final Parcel q0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f6382i);
        return parcelObtain;
    }

    protected final void r0(int i10, Parcel parcel) {
        try {
            this.f6381h.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
