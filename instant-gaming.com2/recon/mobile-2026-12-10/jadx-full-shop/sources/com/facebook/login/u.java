package com.facebook.login;

import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessToken f8608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AuthenticationToken f8609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f8610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f8611d;

    public u(AccessToken accessToken, AuthenticationToken authenticationToken, Set recentlyGrantedPermissions, Set recentlyDeniedPermissions) {
        kotlin.jvm.internal.j.f(accessToken, "accessToken");
        kotlin.jvm.internal.j.f(recentlyGrantedPermissions, "recentlyGrantedPermissions");
        kotlin.jvm.internal.j.f(recentlyDeniedPermissions, "recentlyDeniedPermissions");
        this.f8608a = accessToken;
        this.f8609b = authenticationToken;
        this.f8610c = recentlyGrantedPermissions;
        this.f8611d = recentlyDeniedPermissions;
    }

    public final AccessToken a() {
        return this.f8608a;
    }

    public final Set b() {
        return this.f8610c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.j.a(this.f8608a, uVar.f8608a) && kotlin.jvm.internal.j.a(this.f8609b, uVar.f8609b) && kotlin.jvm.internal.j.a(this.f8610c, uVar.f8610c) && kotlin.jvm.internal.j.a(this.f8611d, uVar.f8611d);
    }

    public int hashCode() {
        int iHashCode = this.f8608a.hashCode() * 31;
        AuthenticationToken authenticationToken = this.f8609b;
        return ((((iHashCode + (authenticationToken == null ? 0 : authenticationToken.hashCode())) * 31) + this.f8610c.hashCode()) * 31) + this.f8611d.hashCode();
    }

    public String toString() {
        return "LoginResult(accessToken=" + this.f8608a + ", authenticationToken=" + this.f8609b + ", recentlyGrantedPermissions=" + this.f8610c + ", recentlyDeniedPermissions=" + this.f8611d + ')';
    }
}
