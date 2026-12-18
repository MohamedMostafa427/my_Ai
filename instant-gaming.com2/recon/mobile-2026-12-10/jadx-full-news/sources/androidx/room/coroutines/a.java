package androidx.room.coroutines;

import kotlin.jvm.internal.k;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a implements kotlin.coroutines.d.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0057a f4640c = new C0057a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PooledConnectionImpl f4641a;

    /* JADX INFO: renamed from: androidx.room.coroutines.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0057a implements kotlin.coroutines.d.c {
        public /* synthetic */ C0057a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0057a() {
        }
    }

    public a(PooledConnectionImpl connectionWrapper) {
        k.f(connectionWrapper, "connectionWrapper");
        this.f4641a = connectionWrapper;
    }

    @Override // kotlin.coroutines.d.b, kotlin.coroutines.d
    public kotlin.coroutines.d.b a(kotlin.coroutines.d.c cVar) {
        return kotlin.coroutines.d.b.a.b(this, cVar);
    }

    public final PooledConnectionImpl c() {
        return this.f4641a;
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d f(kotlin.coroutines.d dVar) {
        return kotlin.coroutines.d.b.a.d(this, dVar);
    }

    @Override // kotlin.coroutines.d.b
    public kotlin.coroutines.d.c getKey() {
        return f4640c;
    }

    @Override // kotlin.coroutines.d
    public Object j0(Object obj, p pVar) {
        return kotlin.coroutines.d.b.a.a(this, obj, pVar);
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d y(kotlin.coroutines.d.c cVar) {
        return kotlin.coroutines.d.b.a.c(this, cVar);
    }
}
