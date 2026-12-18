package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WorkerParameters f6004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f6005c = new AtomicInteger(-256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6006d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0084a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f6007a;

            public C0084a() {
                this(f.f5531c);
            }

            @Override // androidx.work.s.a
            public f c() {
                return this.f6007a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0084a.class != obj.getClass()) {
                    return false;
                }
                return this.f6007a.equals(((C0084a) obj).f6007a);
            }

            public int hashCode() {
                return (C0084a.class.getName().hashCode() * 31) + this.f6007a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f6007a + '}';
            }

            public C0084a(f fVar) {
                this.f6007a = fVar;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class b extends a {
            @Override // androidx.work.s.a
            public f c() {
                return f.f5531c;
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

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f6008a;

            public c() {
                this(f.f5531c);
            }

            @Override // androidx.work.s.a
            public f c() {
                return this.f6008a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f6008a.equals(((c) obj).f6008a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f6008a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f6008a + '}';
            }

            public c(f fVar) {
                this.f6008a = fVar;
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
        this.f6003a = context;
        this.f6004b = workerParameters;
    }

    public final Context a() {
        return this.f6003a;
    }

    public Executor b() {
        return this.f6004b.a();
    }

    public abstract ListenableFuture c();

    public final UUID d() {
        return this.f6004b.d();
    }

    public final f e() {
        return this.f6004b.e();
    }

    public final int f() {
        return this.f6005c.get();
    }

    public final boolean g() {
        return this.f6006d;
    }

    public final void i() {
        this.f6006d = true;
    }

    public abstract ListenableFuture j();

    public final void k(int i10) {
        if (this.f6005c.compareAndSet(-256, i10)) {
            h();
        }
    }

    public void h() {
    }
}
