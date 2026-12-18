package okhttp3;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15995a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0209a extends a0 {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u f15996c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ long f15997e;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ w9.e f15998h;

            C0209a(u uVar, long j10, w9.e eVar) {
                this.f15996c = uVar;
                this.f15997e = j10;
                this.f15998h = eVar;
            }

            @Override // okhttp3.a0
            public long d() {
                return this.f15997e;
            }

            @Override // okhttp3.a0
            public u e() {
                return this.f15996c;
            }

            @Override // okhttp3.a0
            public w9.e f() {
                return this.f15998h;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ a0 c(a aVar, byte[] bArr, u uVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uVar = null;
            }
            return aVar.b(bArr, uVar);
        }

        public final a0 a(w9.e eVar, u uVar, long j10) {
            kotlin.jvm.internal.k.f(eVar, "<this>");
            return new C0209a(uVar, j10, eVar);
        }

        public final a0 b(byte[] bArr, u uVar) {
            kotlin.jvm.internal.k.f(bArr, "<this>");
            return a(new w9.c().write(bArr), uVar, bArr.length);
        }

        private a() {
        }
    }

    private final Charset b() {
        Charset charsetC;
        u uVarE = e();
        return (uVarE == null || (charsetC = uVarE.c(u8.a.f17662b)) == null) ? u8.a.f17662b : charsetC;
    }

    public final InputStream a() {
        return f().F0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        l9.d.m(f());
    }

    public abstract long d();

    public abstract u e();

    public abstract w9.e f();

    public final String k() {
        w9.e eVarF = f();
        try {
            String strX = eVarF.X(l9.d.I(eVarF, b()));
            j8.b.a(eVarF, null);
            return strX;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j8.b.a(eVarF, th);
                throw th2;
            }
        }
    }
}
