package j5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import u4.b;
import u4.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class AbstractBinderC0185a extends b implements a {

        /* JADX INFO: renamed from: j5.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static class C0186a extends u4.a implements a {
            C0186a(IBinder iBinder) {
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
            return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new C0186a(iBinder);
        }
    }

    Bundle a(Bundle bundle);
}
