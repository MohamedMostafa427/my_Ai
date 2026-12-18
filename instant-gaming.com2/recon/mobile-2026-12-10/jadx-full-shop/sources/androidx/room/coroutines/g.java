package androidx.room.coroutines;

import java.util.Iterator;
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class g implements z1.b, b9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z1.b f4643a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b9.a f4644c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private kotlin.coroutines.d f4645e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Throwable f4646h;

    public g(z1.b delegate, b9.a lock) {
        j.f(delegate, "delegate");
        j.f(lock, "lock");
        this.f4643a = delegate;
        this.f4644c = lock;
    }

    @Override // z1.b
    public z1.d E0(String sql) {
        j.f(sql, "sql");
        return this.f4643a.E0(sql);
    }

    public final void a(StringBuilder builder) {
        j.f(builder, "builder");
        if (this.f4645e == null && this.f4646h == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
            return;
        }
        builder.append("\t\tStatus: Acquired connection");
        builder.append('\n');
        kotlin.coroutines.d dVar = this.f4645e;
        if (dVar != null) {
            builder.append("\t\tCoroutine: " + dVar);
            builder.append('\n');
        }
        Throwable th = this.f4646h;
        if (th != null) {
            builder.append("\t\tAcquired:");
            builder.append('\n');
            Iterator it = k.H(kotlin.text.f.k0(z7.a.b(th)), 1).iterator();
            while (it.hasNext()) {
                builder.append("\t\t" + ((String) it.next()));
                builder.append('\n');
            }
        }
    }

    @Override // b9.a
    public boolean b(Object obj) {
        return this.f4644c.b(obj);
    }

    @Override // z1.b, java.lang.AutoCloseable
    public void close() {
        this.f4643a.close();
    }

    @Override // b9.a
    public boolean d() {
        return this.f4644c.d();
    }

    @Override // b9.a
    public void e(Object obj) {
        this.f4644c.e(obj);
    }

    @Override // b9.a
    public Object f(Object obj, e8.c cVar) {
        return this.f4644c.f(obj, cVar);
    }

    public final g k(kotlin.coroutines.d context) {
        j.f(context, "context");
        this.f4645e = context;
        this.f4646h = new Throwable();
        return this;
    }

    public final g n() {
        this.f4645e = null;
        this.f4646h = null;
        return this;
    }

    public String toString() {
        return this.f4643a.toString();
    }

    public /* synthetic */ g(z1.b bVar, b9.a aVar, int i10, kotlin.jvm.internal.f fVar) {
        this(bVar, (i10 & 2) != 0 ? b9.d.b(false, 1, null) : aVar);
    }
}
