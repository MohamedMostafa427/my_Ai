package okhttp3;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16503a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0221a extends y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u f16504b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f16505c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ byte[] f16506d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f16507e;

            C0221a(u uVar, int i10, byte[] bArr, int i11) {
                this.f16504b = uVar;
                this.f16505c = i10;
                this.f16506d = bArr;
                this.f16507e = i11;
            }

            @Override // okhttp3.y
            public long a() {
                return this.f16505c;
            }

            @Override // okhttp3.y
            public u b() {
                return this.f16504b;
            }

            @Override // okhttp3.y
            public void h(w9.d sink) {
                kotlin.jvm.internal.j.f(sink, "sink");
                sink.write(this.f16506d, this.f16507e, this.f16505c);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ y f(a aVar, String str, u uVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uVar = null;
            }
            return aVar.a(str, uVar);
        }

        public static /* synthetic */ y g(a aVar, u uVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return aVar.d(uVar, bArr, i10, i11);
        }

        public static /* synthetic */ y h(a aVar, byte[] bArr, u uVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                uVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return aVar.e(bArr, uVar, i10, i11);
        }

        public final y a(String str, u uVar) {
            kotlin.jvm.internal.j.f(str, "<this>");
            Charset charset = u8.a.f17677b;
            if (uVar != null) {
                Charset charsetD = u.d(uVar, null, 1, null);
                if (charsetD == null) {
                    uVar = u.f16417e.b(uVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.j.e(bytes, "this as java.lang.String).getBytes(charset)");
            return e(bytes, uVar, 0, bytes.length);
        }

        public final y b(u uVar, String content) {
            kotlin.jvm.internal.j.f(content, "content");
            return a(content, uVar);
        }

        public final y c(u uVar, byte[] content) {
            kotlin.jvm.internal.j.f(content, "content");
            return g(this, uVar, content, 0, 0, 12, null);
        }

        public final y d(u uVar, byte[] content, int i10, int i11) {
            kotlin.jvm.internal.j.f(content, "content");
            return e(content, uVar, i10, i11);
        }

        public final y e(byte[] bArr, u uVar, int i10, int i11) {
            kotlin.jvm.internal.j.f(bArr, "<this>");
            l9.d.l(bArr.length, i10, i11);
            return new C0221a(uVar, i11, bArr, i10);
        }

        private a() {
        }
    }

    public static final y c(String str, u uVar) {
        return f16503a.a(str, uVar);
    }

    public static final y d(u uVar, String str) {
        return f16503a.b(uVar, str);
    }

    public static final y e(u uVar, byte[] bArr) {
        return f16503a.c(uVar, bArr);
    }

    public abstract long a();

    public abstract u b();

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public abstract void h(w9.d dVar);
}
