package com.facebook.login;

import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessToken f8594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AuthenticationToken f8595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f8596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f8597d;

    public u(AccessToken accessToken, AuthenticationToken authenticationToken, Set recentlyGrantedPermissions, Set recentlyDeniedPermissions) {
        kotlin.jvm.internal.k.f(accessToken, "accessToken");
        kotlin.jvm.internal.k.f(recentlyGrantedPermissions, "recentlyGrantedPermissions");
        kotlin.jvm.internal.k.f(recentlyDeniedPermissions, "recentlyDeniedPermissions");
        this.f8594a = accessToken;
        this.f8595b = authenticationToken;
        this.f8596c = recentlyGrantedPermissions;
        this.f8597d = recentlyDeniedPermissions;
    }

    public final AccessToken a() {
        return this.f8594a;
    }

    public final Set b() {
        return this.f8596c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.k.a(this.f8594a, uVar.f8594a) && kotlin.jvm.internal.k.a(this.f8595b, uVar.f8595b) && kotlin.jvm.internal.k.a(this.f8596c, uVar.f8596c) && kotlin.jvm.internal.k.a(this.f8597d, uVar.f8597d);
    }

    public int hashCode() {
        int iHashCode = this.f8594a.hashCode() * 31;
        AuthenticationToken authenticationToken = this.f8595b;
        return ((((iHashCode + (authenticationToken == null ? 0 : authenticationToken.hashCode())) * 31) + this.f8596c.hashCode()) * 31) + this.f8597d.hashCode();
    }

    public String toString() {
        return "LoginResult(accessToken=" + this.f8594a + ", authenticationToken=" + this.f8595b + ", recentlyGrantedPermissions=" + this.f8596c + ", recentlyDeniedPermissions=" + this.f8597d + ')';
    }
}
