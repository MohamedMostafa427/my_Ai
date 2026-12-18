package com.google.android.gms.identitycredentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "GetCredentialResponseCreator")
public final class GetCredentialResponse extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getCredential", id = 1)
    private final Credential credential;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<GetCredentialResponse> CREATOR = new GetCredentialResponseCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @SafeParcelable.Constructor
    public GetCredentialResponse(@SafeParcelable.Param(id = 1) Credential credential) {
        k.f(credential, "credential");
        this.credential = credential;
    }

    public final Credential getCredential() {
        return this.credential;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        GetCredentialResponseCreator.writeToParcel(this, dest, i10);
    }
}
