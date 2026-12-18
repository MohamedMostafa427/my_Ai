package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f5998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WorkerParameters f5999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f6000c = new AtomicInteger(-256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6001d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0084a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f6002a;

            public C0084a() {
                this(f.f5526c);
            }

            @Override // androidx.work.s.a
            public f c() {
                return this.f6002a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0084a.class != obj.getClass()) {
                    return false;
                }
                return this.f6002a.equals(((C0084a) obj).f6002a);
            }

            public int hashCode() {
                return (C0084a.class.getName().hashCode() * 31) + this.f6002a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f6002a + '}';
            }

            public C0084a(f fVar) {
                this.f6002a = fVar;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class b extends a {
            @Override // androidx.work.s.a
            public f c() {
                return f.f5526c;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f6003a;

            public c() {
                this(f.f5526c);
            }

            @Override // androidx.work.s.a
            public f c() {
                return this.f6003a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f6003a.equals(((c) obj).f6003a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f6003a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f6003a + '}';
            }

            public c(f fVar) {
                this.f6003a = fVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0084a();
        }

        public static a b(f fVar) {
            return new C0084a(fVar);
        }

        public static a d() {
            return new b();
        }

        public static a e() {
            return new c();
        }

        public static a f(f fVar) {
            return new c(fVar);
        }

        public abstract f c();
    }

    public s(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f5998a = context;
        this.f5999b = workerParameters;
    }

    public final Context a() {
        return this.f5998a;
    }

    public Executor b() {
        return this.f5999b.a();
    }

    public abstract ListenableFuture c();

    public final UUID d() {
        return this.f5999b.d();
    }

    public final f e() {
        return this.f5999b.e();
    }

    public final int f() {
        return this.f6000c.get();
    }

    public final boolean g() {
        return this.f6001d;
    }

    public final void i() {
        this.f6001d = true;
    }

    public abstract ListenableFuture j();

    public final void k(int i10) {
        if (this.f6000c.compareAndSet(-256, i10)) {
            h();
        }
    }

    public void h() {
    }
}
