package c6;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends a implements w {
    u(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.w
    public final void B(String str, Bundle bundle, Bundle bundle2, y yVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        t.c(parcelQ0, bundle);
        t.c(parcelQ0, bundle2);
        parcelQ0.writeStrongBinder(yVar);
        r0(11, parcelQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.w
    public final void L(String str, Bundle bundle, y yVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        t.c(parcelQ0, bundle);
        parcelQ0.writeStrongBinder(yVar);
        r0(10, parcelQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.w
    public final void T(String str, Bundle bundle, y yVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        t.c(parcelQ0, bundle);
        parcelQ0.writeStrongBinder(yVar);
        r0(5, parcelQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.w
    public final void W(String str, Bundle bundle, Bundle bundle2, y yVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        t.c(parcelQ0, bundle);
        t.c(parcelQ0, bundle2);
        parcelQ0.writeStrongBinder(yVar);
        r0(6, parcelQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.w
    public final void c(String str, Bundle bundle, Bundle bundle2, y yVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        t.c(parcelQ0, bundle);
        t.c(parcelQ0, bundle2);
        parcelQ0.writeStrongBinder(yVar);
        r0(9, parcelQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.w
    public final void h0(String str, Bundle bundle, Bundle bundle2, y yVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        t.c(parcelQ0, bundle);
        t.c(parcelQ0, bundle2);
        parcelQ0.writeStrongBinder(yVar);
        r0(7, parcelQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6.w
    public final void s(String str, List list, Bundle bundle, y yVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeTypedList(list);
        t.c(parcelQ0, bundle);
        parcelQ0.writeStrongBinder(yVar);
        r0(14, parcelQ0);
    }
}
