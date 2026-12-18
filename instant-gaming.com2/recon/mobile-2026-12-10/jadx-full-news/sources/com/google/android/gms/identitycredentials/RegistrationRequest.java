package com.google.android.gms.identitycredentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "RegistrationRequestCreator")
public final class RegistrationRequest extends AbstractSafeParcelable {
    public static final String TAG = "RegistrationRequest";

    @SafeParcelable.Field(getter = "getCredentials", id = 1)
    private final byte[] credentials;

    @SafeParcelable.Field(defaultValue = "", getter = "getFulfillmentActionName", id = 7)
    private final String fulfillmentActionName;

    @SafeParcelable.Field(defaultValue = "", getter = "getId", id = 6)
    private final String id;

    @SafeParcelable.Field(getter = "getMatcher", id = 2)
    private final byte[] matcher;

    @SafeParcelable.Field(defaultValueUnchecked = "java.util.Collections.emptyList()", getter = "getProtocolTypes", id = 5)
    private final List<String> protocolTypes;

    @SafeParcelable.Field(defaultValue = "", getter = "getRequestType", id = 4)
    private final String requestType;

    @SafeParcelable.Field(defaultValue = "", getter = "getType", id = 3)
    private final String type;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<RegistrationRequest> CREATOR = new RegistrationRequestCreator();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegistrationRequest(byte[] credentials, byte[] matcher, String type, String requestType, List<String> protocolTypes) {
        this(credentials, matcher, type, requestType, protocolTypes, "", null, 64, null);
        k.f(credentials, "credentials");
        k.f(matcher, "matcher");
        k.f(type, "type");
        k.f(requestType, "requestType");
        k.f(protocolTypes, "protocolTypes");
    }

    public final byte[] getCredentials() {
        return this.credentials;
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

    public final List<String> getProtocolTypes() {
        return this.protocolTypes;
    }

    public final String getRequestType() {
        return this.requestType;
    }

    public final String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.f(dest, "dest");
        RegistrationRequestCreator.writeToParcel(this, dest, i10);
    }

    @SafeParcelable.Constructor
    public RegistrationRequest(@SafeParcelable.Param(id = 1) byte[] credentials, @SafeParcelable.Param(id = 2) byte[] matcher, @SafeParcelable.Param(id = 3) String type, @SafeParcelable.Param(id = 4) String requestType, @SafeParcelable.Param(id = 5) List<String> protocolTypes, @SafeParcelable.Param(id = 6) String id, @SafeParcelable.Param(id = 7) String fulfillmentActionName) {
        boolean z10;
        k.f(credentials, "credentials");
        k.f(matcher, "matcher");
        k.f(type, "type");
        k.f(requestType, "requestType");
        k.f(protocolTypes, "protocolTypes");
        k.f(id, "id");
        k.f(fulfillmentActionName, "fulfillmentActionName");
        this.credentials = credentials;
        this.matcher = matcher;
        this.type = type;
        this.requestType = requestType;
        this.protocolTypes = protocolTypes;
        this.id = id;
        this.fulfillmentActionName = fulfillmentActionName;
        if (!kotlin.text.f.d0(requestType) && !protocolTypes.isEmpty() && (protocolTypes == null || !protocolTypes.isEmpty())) {
            Iterator<T> it = protocolTypes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                } else if (!kotlin.text.f.d0((String) it.next())) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        boolean z11 = !kotlin.text.f.d0(this.type) && this.requestType.length() == 0 && this.protocolTypes.isEmpty();
        if (z10 || z11) {
            return;
        }
        String str = this.type;
        String str2 = this.requestType;
        List<String> list = this.protocolTypes;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31 + String.valueOf(str2).length() + 20 + String.valueOf(list).length() + 94);
        sb.append("Either type: ");
        sb.append(str);
        sb.append(", or requestType: ");
        sb.append(str2);
        sb.append(" and protocolTypes: ");
        sb.append(list);
        sb.append(" must be specified, but all were blank, or for protocolTypes, empty or full of blank elements.");
        throw new IllegalArgumentException(sb.toString());
    }

    public /* synthetic */ RegistrationRequest(byte[] bArr, byte[] bArr2, String str, String str2, List list, String str3, String str4, int i10, f fVar) {
        this(bArr, bArr2, str, str2, list, "", "");
    }
}
