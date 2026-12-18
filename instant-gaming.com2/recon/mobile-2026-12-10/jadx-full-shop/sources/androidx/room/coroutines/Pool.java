package androidx.room.coroutines;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class Pool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.a f4617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReentrantLock f4618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g[] f4621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b9.e f4622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.collection.e f4623h;

    public Pool(int i10, m8.a connectionFactory) {
        j.f(connectionFactory, "connectionFactory");
        this.f4616a = i10;
        this.f4617b = connectionFactory;
        this.f4618c = new ReentrantLock();
        this.f4621f = new g[i10];
        this.f4622g = kotlinx.coroutines.sync.e.b(i10, 0, 2, null);
        this.f4623h = new androidx.collection.e(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        if (this.f4619d >= this.f4616a) {
            return;
        }
        g gVar = new g((z1.b) this.f4617b.invoke(), null, 2, 0 == true ? 1 : 0);
        g[] gVarArr = this.f4621f;
        int i10 = this.f4619d;
        this.f4619d = i10 + 1;
        gVarArr[i10] = gVar;
        this.f4623h.a(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(e8.c cVar) throws Throwable {
        Pool$acquire$1 pool$acquire$1;
        Pool pool;
        if (cVar instanceof Pool$acquire$1) {
            pool$acquire$1 = (Pool$acquire$1) cVar;
            int i10 = pool$acquire$1.label;
            if ((i10 & RecyclerView.UNDEFINED_DURATION) != 0) {
                pool$acquire$1.label = i10 - RecyclerView.UNDEFINED_DURATION;
            } else {
                pool$acquire$1 = new Pool$acquire$1(this, cVar);
            }
        } else {
            pool$acquire$1 = new Pool$acquire$1(this, cVar);
        }
        Object obj = pool$acquire$1.result;
        Object objF = kotlin.coroutines.intrinsics.a.f();
        int i11 = pool$acquire$1.label;
        if (i11 == 0) {
            kotlin.d.b(obj);
            b9.e eVar = this.f4622g;
            pool$acquire$1.L$0 = this;
            pool$acquire$1.label = 1;
            if (eVar.c(pool$acquire$1) == objF) {
                return objF;
            }
            pool = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pool = (Pool) pool$acquire$1.L$0;
            kotlin.d.b(obj);
        }
        try {
            ReentrantLock reentrantLock = pool.f4618c;
            reentrantLock.lock();
            try {
                if (pool.f4620e) {
                    z1.a.b(21, "Connection pool is closed");
                    throw new KotlinNothingValueException();
                }
                if (pool.f4623h.d()) {
                    pool.e();
                }
                g gVar = (g) pool.f4623h.e();
                reentrantLock.unlock();
                return gVar;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            pool.f4622g.release();
            throw th2;
        }
    }

    public final void b() {
        ReentrantLock reentrantLock = this.f4618c;
        reentrantLock.lock();
        try {
            this.f4620e = true;
            for (g gVar : this.f4621f) {
                if (gVar != null) {
                    gVar.close();
                }
            }
            m mVar = m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(StringBuilder builder) {
        j.f(builder, "builder");
        ReentrantLock reentrantLock = this.f4618c;
        reentrantLock.lock();
        try {
            List listC = k.c();
            int iF = this.f4623h.f();
            for (int i10 = 0; i10 < iF; i10++) {
                listC.add(this.f4623h.c(i10));
            }
            List listA = k.a(listC);
            builder.append('\t' + super.toString() + " (");
            builder.append("capacity=" + this.f4616a + ", ");
            builder.append("permits=" + this.f4622g.a() + ", ");
            builder.append("queue=(size=" + listA.size() + ")[" + k.U(listA, null, null, null, 0, null, null, 63, null) + "], ");
            builder.append(")");
            builder.append('\n');
            g[] gVarArr = this.f4621f;
            int length = gVarArr.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                g gVar = gVarArr[i12];
                i11++;
                StringBuilder sb = new StringBuilder();
                sb.append("\t\t[");
                sb.append(i11);
                sb.append("] - ");
                sb.append(gVar != null ? gVar.toString() : null);
                builder.append(sb.toString());
                builder.append('\n');
                if (gVar != null) {
                    gVar.a(builder);
                }
            }
            m mVar = m.f18844a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(g connection) {
        j.f(connection, "connection");
        ReentrantLock reentrantLock = this.f4618c;
        reentrantLock.lock();
        try {
            this.f4623h.a(connection);
            m mVar = m.f18844a;
            reentrantLock.unlock();
            this.f4622g.release();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
