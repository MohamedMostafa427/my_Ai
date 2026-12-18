package androidx.room.coroutines;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.k;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class Pool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m8.a f4622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReentrantLock f4623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g[] f4626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b9.e f4627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.collection.e f4628h;

    public Pool(int i10, m8.a connectionFactory) {
        k.f(connectionFactory, "connectionFactory");
        this.f4621a = i10;
        this.f4622b = connectionFactory;
        this.f4623c = new ReentrantLock();
        this.f4626f = new g[i10];
        this.f4627g = kotlinx.coroutines.sync.e.b(i10, 0, 2, null);
        this.f4628h = new androidx.collection.e(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        if (this.f4624d >= this.f4621a) {
            return;
        }
        g gVar = new g((z1.b) this.f4622b.invoke(), null, 2, 0 == true ? 1 : 0);
        g[] gVarArr = this.f4626f;
        int i10 = this.f4624d;
        this.f4624d = i10 + 1;
        gVarArr[i10] = gVar;
        this.f4628h.a(gVar);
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
            b9.e eVar = this.f4627g;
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
            ReentrantLock reentrantLock = pool.f4623c;
            reentrantLock.lock();
            try {
                if (pool.f4625e) {
                    z1.a.b(21, "Connection pool is closed");
                    throw new KotlinNothingValueException();
                }
                if (pool.f4628h.d()) {
                    pool.e();
                }
                g gVar = (g) pool.f4628h.e();
                reentrantLock.unlock();
                return gVar;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            pool.f4627g.release();
            throw th2;
        }
    }

    public final void b() {
        ReentrantLock reentrantLock = this.f4623c;
        reentrantLock.lock();
        try {
            this.f4625e = true;
            for (g gVar : this.f4626f) {
                if (gVar != null) {
                    gVar.close();
                }
            }
            m mVar = m.f18828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(StringBuilder builder) {
        k.f(builder, "builder");
        ReentrantLock reentrantLock = this.f4623c;
        reentrantLock.lock();
        try {
            List listC = kotlin.collections.k.c();
            int iF = this.f4628h.f();
            for (int i10 = 0; i10 < iF; i10++) {
                listC.add(this.f4628h.c(i10));
            }
            List listA = kotlin.collections.k.a(listC);
            builder.append('\t' + super.toString() + " (");
            builder.append("capacity=" + this.f4621a + ", ");
            builder.append("permits=" + this.f4627g.a() + ", ");
            builder.append("queue=(size=" + listA.size() + ")[" + kotlin.collections.k.U(listA, null, null, null, 0, null, null, 63, null) + "], ");
            builder.append(")");
            builder.append('\n');
            g[] gVarArr = this.f4626f;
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
            m mVar = m.f18828a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(g connection) {
        k.f(connection, "connection");
        ReentrantLock reentrantLock = this.f4623c;
        reentrantLock.lock();
        try {
            this.f4628h.a(connection);
            m mVar = m.f18828a;
            reentrantLock.unlock();
            this.f4627g.release();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
