package androidx.work.multiprocess;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f5918e = "androidx$work$multiprocess$IWorkManagerImpl".replace('$', '.');

    void A(byte[] bArr, c cVar);

    void N(String str, c cVar);

    void U(byte[] bArr, c cVar);

    void Z(String str, byte[] bArr, c cVar);

    void c0(String str, c cVar);

    void f(String str, c cVar);

    void i(byte[] bArr, c cVar);

    void l(c cVar);

    void l0(byte[] bArr, c cVar);

    void p0(byte[] bArr, c cVar);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class a extends Binder implements b {
        public a() {
            attachInterface(this, b.f5918e);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = b.f5918e;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 1:
                    i(parcel.createByteArray(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 2:
                    Z(parcel.readString(), parcel.createByteArray(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 3:
                    p0(parcel.createByteArray(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 4:
                    N(parcel.readString(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 5:
                    c0(parcel.readString(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 6:
                    f(parcel.readString(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 7:
                    l(c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 8:
                    A(parcel.createByteArray(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 9:
                    l0(parcel.createByteArray(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                case 10:
                    U(parcel.createByteArray(), c.a.q0(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
