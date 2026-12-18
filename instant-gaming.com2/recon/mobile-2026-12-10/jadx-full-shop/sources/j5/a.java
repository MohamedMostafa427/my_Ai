package j5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import u4.b;
import u4.c;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class AbstractBinderC0186a extends b implements a {

        /* JADX INFO: renamed from: j5.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static class C0187a extends u4.a implements a {
            C0187a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // j5.a
            public final Bundle a(Bundle bundle) {
                Parcel parcelQ0 = q0();
                c.b(parcelQ0, bundle);
                Parcel parcelR0 = r0(parcelQ0);
                Bundle bundle2 = (Bundle) c.a(parcelR0, Bundle.CREATOR);
                parcelR0.recycle();
                return bundle2;
            }
        }

        public static a q0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0187a(iBinder);
        }
    }

    Bundle a(Bundle bundle);
}
