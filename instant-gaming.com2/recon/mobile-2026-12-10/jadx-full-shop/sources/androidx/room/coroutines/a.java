package androidx.room.coroutines;

import kotlin.jvm.internal.j;
import m8.p;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a implements kotlin.coroutines.d.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0057a f4635c = new C0057a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PooledConnectionImpl f4636a;

    /* JADX INFO: renamed from: androidx.room.coroutines.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0057a implements kotlin.coroutines.d.c {
        public /* synthetic */ C0057a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0057a() {
        }
    }

    public a(PooledConnectionImpl connectionWrapper) {
        j.f(connectionWrapper, "connectionWrapper");
        this.f4636a = connectionWrapper;
    }

    @Override // kotlin.coroutines.d.b, kotlin.coroutines.d
    public kotlin.coroutines.d.b a(kotlin.coroutines.d.c cVar) {
        return kotlin.coroutines.d.b.a.b(this, cVar);
    }

    public final PooledConnectionImpl c() {
        return this.f4636a;
    }

    @Override // kotlin.coroutines.d
    public kotlin.coroutines.d f(kotlin.coroutines.d dVar) {
        return kotlin.coroutines.d.b.a.d(this, dVar);
    }

    @Override // kotlin.coroutines.d.b
    public kotlin.coroutines.d.c getKey() {
        return f4635c;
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
