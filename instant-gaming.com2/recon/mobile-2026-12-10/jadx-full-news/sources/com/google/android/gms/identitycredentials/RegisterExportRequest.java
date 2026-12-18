package com.google.android.gms.identitycredentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "RegisterExportRequestCreator")
public final class RegisterExportRequest extends AbstractSafeParcelable {
    public static final String REQUEST_TYPE = "androidx.identitycredentials.TYPE_CREDENTIALS_SYNC";

    @SafeParcelable.Field(getter = "getData", id = 2)
    private final byte[] data;

    @SafeParcelable.Field(getter = "getId", id = 3)
    private final String id;

    @SafeParcelable.Field(getter = "getMatcher", id = 1)
    private final byte[] matcher;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<RegisterExportRequest> CREATOR = new RegisterExportRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public RegisterExportRequest(@SafeParcelable.Param(id = 1) byte[] matcher, @SafeParcelable.Param(id = 2) byte[] data, @SafeParcelable.Param(id = 3) String id) {
        k.f(matcher, "matcher");
        k.f(data, "data");
        k.f(id, "id");
        this.matcher = matcher;
        this.data = data;
        this.id = id;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final String getId() {
        return this.id;
    }

    public final byte[] getMatcher() {
        return this.matcher;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        RegisterExportRequestCreator.writeToParcel(this, dest, i10);
    }
}
