package androidx.room.coroutines;

import java.util.Iterator;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class g implements z1.b, b9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z1.b f4648a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b9.a f4649c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private kotlin.coroutines.d f4650e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Throwable f4651h;

    public g(z1.b delegate, b9.a lock) {
        k.f(delegate, "delegate");
        k.f(lock, "lock");
        this.f4648a = delegate;
        this.f4649c = lock;
    }

    @Override // z1.b
    public z1.d E0(String sql) {
        k.f(sql, "sql");
        return this.f4648a.E0(sql);
    }

    public final void a(StringBuilder builder) {
        k.f(builder, "builder");
        if (this.f4650e == null && this.f4651h == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
            return;
        }
        builder.append("\t\tStatus: Acquired connection");
        builder.append('\n');
        kotlin.coroutines.d dVar = this.f4650e;
        if (dVar != null) {
            builder.append("\t\tCoroutine: " + dVar);
            builder.append('\n');
        }
        Throwable th = this.f4651h;
        if (th != null) {
            builder.append("\t\tAcquired:");
            builder.append('\n');
            Iterator it = kotlin.collections.k.H(kotlin.text.f.k0(z7.a.b(th)), 1).iterator();
            while (it.hasNext()) {
                builder.append("\t\t" + ((String) it.next()));
                builder.append('\n');
            }
        }
    }

    @Override // b9.a
    public boolean b(Object obj) {
        return this.f4649c.b(obj);
    }

    @Override // z1.b, java.lang.AutoCloseable
    public void close() {
        this.f4648a.close();
    }

    @Override // b9.a
    public boolean d() {
        return this.f4649c.d();
    }

    @Override // b9.a
    public void e(Object obj) {
        this.f4649c.e(obj);
    }

    @Override // b9.a
    public Object f(Object obj, e8.c cVar) {
        return this.f4649c.f(obj, cVar);
    }

    public final g k(kotlin.coroutines.d context) {
        k.f(context, "context");
        this.f4650e = context;
        this.f4651h = new Throwable();
        return this;
    }

    public final g n() {
        this.f4650e = null;
        this.f4651h = null;
        return this;
    }

    public String toString() {
        return this.f4648a.toString();
    }

    public /* synthetic */ g(z1.b bVar, b9.a aVar, int i10, kotlin.jvm.internal.f fVar) {
        this(bVar, (i10 & 2) != 0 ? b9.d.b(false, 1, null) : aVar);
    }
}
