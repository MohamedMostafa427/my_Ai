package com.facebook.login;

import com.google.android.gms.common.Scopes;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f8571d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f8572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8574c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m(Collection collection, String str, int i10, kotlin.jvm.internal.f fVar) {
        if ((i10 & 2) != 0) {
            str = UUID.randomUUID().toString();
            kotlin.jvm.internal.j.e(str, "randomUUID().toString()");
        }
        this(collection, str);
    }

    public final String a() {
        return this.f8574c;
    }

    public final String b() {
        return this.f8573b;
    }

    public final Set c() {
        return this.f8572a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(Collection collection, String nonce) {
        this(collection, nonce, x.c());
        kotlin.jvm.internal.j.f(nonce, "nonce");
    }

    public m(Collection collection, String nonce, String codeVerifier) {
        kotlin.jvm.internal.j.f(nonce, "nonce");
        kotlin.jvm.internal.j.f(codeVerifier, "codeVerifier");
        if (w.a(nonce) && x.d(codeVerifier)) {
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add(Scopes.OPEN_ID);
            Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            kotlin.jvm.internal.j.e(setUnmodifiableSet, "unmodifiableSet(permissionSet)");
            this.f8572a = setUnmodifiableSet;
            this.f8573b = nonce;
            this.f8574c = codeVerifier;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
