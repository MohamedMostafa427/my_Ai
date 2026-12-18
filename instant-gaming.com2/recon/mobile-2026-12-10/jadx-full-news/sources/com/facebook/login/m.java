package com.facebook.login;

import com.google.android.gms.common.Scopes;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f8557d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f8558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8560c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
            kotlin.jvm.internal.k.e(str, "randomUUID().toString()");
        }
        this(collection, str);
    }

    public final String a() {
        return this.f8560c;
    }

    public final String b() {
        return this.f8559b;
    }

    public final Set c() {
        return this.f8558a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(Collection collection, String nonce) {
        this(collection, nonce, x.c());
        kotlin.jvm.internal.k.f(nonce, "nonce");
    }

    public m(Collection collection, String nonce, String codeVerifier) {
        kotlin.jvm.internal.k.f(nonce, "nonce");
        kotlin.jvm.internal.k.f(codeVerifier, "codeVerifier");
        if (w.a(nonce) && x.d(codeVerifier)) {
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add(Scopes.OPEN_ID);
            Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            kotlin.jvm.internal.k.e(setUnmodifiableSet, "unmodifiableSet(permissions)");
            this.f8558a = setUnmodifiableSet;
            this.f8559b = nonce;
            this.f8560c = codeVerifier;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
