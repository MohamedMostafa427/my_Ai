package c6;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends a implements IInterface {
    b0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
    }

    public final void Q(Bundle bundle) {
        Parcel parcelQ0 = q0();
        t.c(parcelQ0, bundle);
        r0(3, parcelQ0);
    }

    public final void X(Bundle bundle, Bundle bundle2) {
        Parcel parcelQ0 = q0();
        t.c(parcelQ0, bundle);
        t.c(parcelQ0, bundle2);
        r0(2, parcelQ0);
    }

    public final void a(Bundle bundle) {
        Parcel parcelQ0 = q0();
        t.c(parcelQ0, bundle);
        r0(4, parcelQ0);
    }
}
