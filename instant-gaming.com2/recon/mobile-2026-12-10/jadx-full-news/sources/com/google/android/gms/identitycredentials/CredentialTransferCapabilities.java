package com.google.android.gms.identitycredentials;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "CredentialTransferCapabilitiesCreator")
public final class CredentialTransferCapabilities extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getResponseBundle", id = 1)
    private final Bundle responseBundle;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<CredentialTransferCapabilities> CREATOR = new CredentialTransferCapabilitiesCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public CredentialTransferCapabilities(@SafeParcelable.Param(id = 1) Bundle responseBundle) {
        k.f(responseBundle, "responseBundle");
        this.responseBundle = responseBundle;
    }

    public final Integer getNumCustomCredentials(String key) {
        k.f(key, "key");
        if (this.responseBundle.containsKey(key)) {
            return Integer.valueOf(this.responseBundle.getInt(key));
        }
        return null;
    }

    public final Integer getNumPasskeys() {
        if (this.responseBundle.containsKey("NUM_PASSKEYS")) {
            return Integer.valueOf(this.responseBundle.getInt("NUM_PASSKEYS"));
        }
        return null;
    }

    public final Integer getNumPasswords() {
        if (this.responseBundle.containsKey("NUM_PASSWORDS")) {
            return Integer.valueOf(this.responseBundle.getInt("NUM_PASSWORDS"));
        }
        return null;
    }

    public final CallingAppInfoParcelable getProviderAppInfo() {
        return (CallingAppInfoParcelable) this.responseBundle.getParcelable("PROVIDER_APP_INFO");
    }

    public final Bundle getResponseBundle() {
        return this.responseBundle;
    }

    public final Integer getTotalNumCredentials() {
        if (this.responseBundle.containsKey("TOTAL_NUM_CREDENTIALS")) {
            return Integer.valueOf(this.responseBundle.getInt("TOTAL_NUM_CREDENTIALS"));
        }
        return null;
    }

    public final Long getTotalSizeBytes() {
        if (this.responseBundle.containsKey("TOTAL_SIZE_BYTES")) {
            return Long.valueOf(this.responseBundle.getLong("TOTAL_SIZE_BYTES"));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        CredentialTransferCapabilitiesCreator.writeToParcel(this, dest, i10);
    }
}
