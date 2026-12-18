package i6;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i6.f
    public final void d(String str, Bundle bundle, h hVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        int i10 = c.f13776a;
        parcelQ0.writeInt(1);
        bundle.writeToParcel(parcelQ0, 0);
        parcelQ0.writeStrongBinder(hVar);
        r0(2, parcelQ0);
    }
}
