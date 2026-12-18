package com.google.android.gms.identitycredentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "ClearExportRequestCreator")
public final class ClearExportRequest extends AbstractSafeParcelable {
    private final ClearRegistryRequest.ClearTypedRegistryOption clearRegistryOption;

    @SafeParcelable.Field(getter = "getDeleteAll", id = 1)
    private final boolean deleteAll;

    @SafeParcelable.Field(getter = "getRegistryIds", id = 2)
    private final List<String> registryIds;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<ClearExportRequest> CREATOR = new ClearExportRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public ClearExportRequest(@SafeParcelable.Param(id = 1) boolean z10, @SafeParcelable.Param(id = 2) List<String> registryIds) {
        k.f(registryIds, "registryIds");
        this.deleteAll = z10;
        this.registryIds = registryIds;
        this.clearRegistryOption = new ClearRegistryRequest.ClearTypedRegistryOption(z10, "androidx.identitycredentials.TYPE_CREDENTIALS_SYNC", false, registryIds);
    }

    public final ClearRegistryRequest.ClearTypedRegistryOption getClearRegistryOption() {
        return this.clearRegistryOption;
    }

    public final boolean getDeleteAll() {
        return this.deleteAll;
    }

    public final List<String> getRegistryIds() {
        return this.registryIds;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        ClearExportRequestCreator.writeToParcel(this, dest, i10);
    }
}
