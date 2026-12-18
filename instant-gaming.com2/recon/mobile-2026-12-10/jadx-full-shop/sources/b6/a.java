package b6;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final IBinder f6131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f6132i = "com.google.android.play.core.appupdate.protocol.IAppUpdateService";

    protected a(IBinder iBinder, String str) {
        this.f6131h = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f6131h;
    }

    protected final Parcel q0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f6132i);
        return parcelObtain;
    }

    protected final void r0(int i10, Parcel parcel) {
        try {
            this.f6131h.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
