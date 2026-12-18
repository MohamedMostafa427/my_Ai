package com.google.android.gms.identitycredentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "RegisterCreationOptionsRequestCreator")
public final class RegisterCreationOptionsRequest extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getCreateOptions", id = 1)
    private final byte[] createOptions;

    @SafeParcelable.Field(defaultValue = "", getter = "getFulfillmentActionName", id = 5)
    private final String fulfillmentActionName;

    @SafeParcelable.Field(getter = "getId", id = 4)
    private final String id;

    @SafeParcelable.Field(getter = "getMatcher", id = 2)
    private final byte[] matcher;

    @SafeParcelable.Field(getter = "getType", id = 3)
    private final String type;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<RegisterCreationOptionsRequest> CREATOR = new RegisterCreationOptionsRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public RegisterCreationOptionsRequest(@SafeParcelable.Param(id = 1) byte[] createOptions, @SafeParcelable.Param(id = 2) byte[] matcher, @SafeParcelable.Param(id = 3) String type, @SafeParcelable.Param(id = 4) String id, @SafeParcelable.Param(id = 5) String fulfillmentActionName) {
        j.f(createOptions, "createOptions");
        j.f(matcher, "matcher");
        j.f(type, "type");
        j.f(id, "id");
        j.f(fulfillmentActionName, "fulfillmentActionName");
        this.createOptions = createOptions;
        this.matcher = matcher;
        this.type = type;
        this.id = id;
        this.fulfillmentActionName = fulfillmentActionName;
    }

    public final byte[] getCreateOptions() {
        return this.createOptions;
    }

    public final String getFulfillmentActionName() {
        return this.fulfillmentActionName;
    }

    public final String getId() {
        return this.id;
    }

    public final byte[] getMatcher() {
        return this.matcher;
    }

    public final String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        j.f(dest, "dest");
        RegisterCreationOptionsRequestCreator.writeToParcel(this, dest, i10);
    }
}
