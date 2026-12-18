package com.facebook.internal;

import android.content.Intent;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0114a f8030d = new C0114a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f8031e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f8033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f8034c;

    /* JADX INFO: renamed from: com.facebook.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0114a {
        public /* synthetic */ C0114a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized boolean d(a aVar) {
            a aVarC;
            aVarC = c();
            a.b(aVar);
            return aVarC != null;
        }

        public final synchronized a b(UUID callId, int i10) {
            kotlin.jvm.internal.j.f(callId, "callId");
            a aVarC = c();
            if (aVarC != null && kotlin.jvm.internal.j.a(aVarC.c(), callId) && aVarC.d() == i10) {
                d(null);
                return aVarC;
            }
            return null;
        }

        public final a c() {
            return a.a();
        }

        private C0114a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(int i10) {
        this(i10, null, 2, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ a a() {
        if (m4.a.c(a.class)) {
            return null;
        }
        try {
            return f8031e;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(a aVar) {
        if (m4.a.c(a.class)) {
            return;
        }
        try {
            f8031e = aVar;
        } catch (Throwable th) {
            m4.a.b(th, a.class);
        }
    }

    public final UUID c() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f8033b;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final int d() {
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            return this.f8032a;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return 0;
        }
    }

    public final Intent e() {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return this.f8034c;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public final boolean f() {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return f8030d.d(this);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public final void g(Intent intent) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            this.f8034c = intent;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public a(int i10, UUID callId) {
        kotlin.jvm.internal.j.f(callId, "callId");
        this.f8032a = i10;
        this.f8033b = callId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(int i10, UUID uuid, int i11, kotlin.jvm.internal.f fVar) {
        if ((i11 & 2) != 0) {
            uuid = UUID.randomUUID();
            kotlin.jvm.internal.j.e(uuid, "randomUUID()");
        }
        this(i10, uuid);
    }
}
