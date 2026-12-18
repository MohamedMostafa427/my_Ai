package b6;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a implements l {
    j(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b6.l
    public final void h(String str, Bundle bundle, n nVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        i.c(parcelQ0, bundle);
        parcelQ0.writeStrongBinder(nVar);
        r0(2, parcelQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b6.l
    public final void n0(String str, Bundle bundle, n nVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        i.c(parcelQ0, bundle);
        parcelQ0.writeStrongBinder(nVar);
        r0(3, parcelQ0);
    }
}
