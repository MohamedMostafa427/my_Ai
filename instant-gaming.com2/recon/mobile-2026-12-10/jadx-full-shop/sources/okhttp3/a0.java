package okhttp3;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16011a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0210a extends a0 {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u f16012c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ long f16013e;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ w9.e f16014h;

            C0210a(u uVar, long j10, w9.e eVar) {
                this.f16012c = uVar;
                this.f16013e = j10;
                this.f16014h = eVar;
            }

            @Override // okhttp3.a0
            public long d() {
                return this.f16013e;
            }

            @Override // okhttp3.a0
            public u e() {
                return this.f16012c;
            }

            @Override // okhttp3.a0
            public w9.e f() {
                return this.f16014h;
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
            kotlin.jvm.internal.j.f(eVar, "<this>");
            return new C0210a(uVar, j10, eVar);
        }

        public final a0 b(byte[] bArr, u uVar) {
            kotlin.jvm.internal.j.f(bArr, "<this>");
            return a(new w9.c().write(bArr), uVar, bArr.length);
        }

        private a() {
        }
    }

    private final Charset b() {
        Charset charsetC;
        u uVarE = e();
        return (uVarE == null || (charsetC = uVarE.c(u8.a.f17677b)) == null) ? u8.a.f17677b : charsetC;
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
