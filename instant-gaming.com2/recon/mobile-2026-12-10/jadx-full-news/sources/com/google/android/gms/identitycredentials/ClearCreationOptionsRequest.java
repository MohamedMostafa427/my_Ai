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
@SafeParcelable.Class(creator = "ClearCreationOptionsRequestCreator")
public final class ClearCreationOptionsRequest extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getClearTypedRegistryOption", id = 2)
    private final ClearTypedCreationOption clearTypedRegistryOption;

    @SafeParcelable.Field(defaultValue = "true", getter = "getDeleteAll", id = 1)
    private final boolean deleteAll;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<ClearCreationOptionsRequest> CREATOR = new ClearCreationOptionsRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    @SafeParcelable.Class(creator = "ClearTypedCreationOptionCreator")
    public static final class ClearTypedCreationOption extends AbstractSafeParcelable {

        @SafeParcelable.Field(getter = "getDeleteAllForType", id = 1)
        private final boolean deleteAllForType;

        @SafeParcelable.Field(getter = "getRegistryIds", id = 3)
        private final List<String> registryIds;

        @SafeParcelable.Field(getter = "getType", id = 2)
        private final String type;
        public static final Companion Companion = new Companion(null);
        public static final Parcelable.Creator<ClearTypedCreationOption> CREATOR = new ClearTypedCreationOptionCreator();

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(f fVar) {
                this();
            }
        }

        @SafeParcelable.Constructor
        public ClearTypedCreationOption(@SafeParcelable.Param(id = 1) boolean z10, @SafeParcelable.Param(id = 2) String type, @SafeParcelable.Param(id = 3) List<String> registryIds) {
            k.f(type, "type");
            k.f(registryIds, "registryIds");
            this.deleteAllForType = z10;
            this.type = type;
            this.registryIds = registryIds;
        }

        public final boolean getDeleteAllForType() {
            return this.deleteAllForType;
        }

        public final List<String> getRegistryIds() {
            return this.registryIds;
        }

        public final String getType() {
            return this.type;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            k.f(dest, "dest");
            ClearTypedCreationOptionCreator.writeToParcel(this, dest, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    public ClearCreationOptionsRequest() {
        this(true, null);
    }

    public final ClearTypedCreationOption getClearTypedRegistryOption() {
        return this.clearTypedRegistryOption;
    }

    public final boolean getDeleteAll() {
        return this.deleteAll;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        ClearCreationOptionsRequestCreator.writeToParcel(this, dest, i10);
    }

    @SafeParcelable.Constructor
    public ClearCreationOptionsRequest(@SafeParcelable.Param(id = 1) boolean z10, @SafeParcelable.Param(id = 2) ClearTypedCreationOption clearTypedCreationOption) {
        this.deleteAll = z10;
        this.clearTypedRegistryOption = clearTypedCreationOption;
    }
}
