package okhttp3;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16487a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0220a extends y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u f16488b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f16489c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ byte[] f16490d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f16491e;

            C0220a(u uVar, int i10, byte[] bArr, int i11) {
                this.f16488b = uVar;
                this.f16489c = i10;
                this.f16490d = bArr;
                this.f16491e = i11;
            }

            @Override // okhttp3.y
            public long a() {
                return this.f16489c;
            }

            @Override // okhttp3.y
            public u b() {
                return this.f16488b;
            }

            @Override // okhttp3.y
            public void g(w9.d sink) {
                kotlin.jvm.internal.k.f(sink, "sink");
                sink.write(this.f16490d, this.f16491e, this.f16489c);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ y e(a aVar, String str, u uVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uVar = null;
            }
            return aVar.a(str, uVar);
        }

        public static /* synthetic */ y f(a aVar, u uVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return aVar.c(uVar, bArr, i10, i11);
        }

        public static /* synthetic */ y g(a aVar, byte[] bArr, u uVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                uVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return aVar.d(bArr, uVar, i10, i11);
        }

        public final y a(String str, u uVar) {
            kotlin.jvm.internal.k.f(str, "<this>");
            Charset charset = u8.a.f17662b;
            if (uVar != null) {
                Charset charsetD = u.d(uVar, null, 1, null);
                if (charsetD == null) {
                    uVar = u.f16401e.b(uVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            return d(bytes, uVar, 0, bytes.length);
        }

        public final y b(u uVar, byte[] content) {
            kotlin.jvm.internal.k.f(content, "content");
            return f(this, uVar, content, 0, 0, 12, null);
        }

        public final y c(u uVar, byte[] content, int i10, int i11) {
            kotlin.jvm.internal.k.f(content, "content");
            return d(content, uVar, i10, i11);
        }

        public final y d(byte[] bArr, u uVar, int i10, int i11) {
            kotlin.jvm.internal.k.f(bArr, "<this>");
            l9.d.l(bArr.length, i10, i11);
            return new C0220a(uVar, i11, bArr, i10);
        }

        private a() {
        }
    }

    public static final y c(String str, u uVar) {
        return f16487a.a(str, uVar);
    }

    public static final y d(u uVar, byte[] bArr) {
        return f16487a.b(uVar, bArr);
    }

    public abstract long a();

    public abstract u b();

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public abstract void g(w9.d dVar);
}
