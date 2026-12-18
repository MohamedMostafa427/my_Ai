package okhttp3;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f16408g = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f16409h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f16410i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final u f16411j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u f16412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f16413l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f16414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f16415n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f16416o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteString f16417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f16418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f16419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f16420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f16421f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteString f16422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u f16423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f16424c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(String name, String value) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(value, "value");
            b(c.f16425c.b(name, value));
            return this;
        }

        public final a b(c part) {
            kotlin.jvm.internal.k.f(part, "part");
            this.f16424c.add(part);
            return this;
        }

        public final v c() {
            if (this.f16424c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new v(this.f16422a, this.f16423b, l9.d.S(this.f16424c));
        }

        public final a d(u type) {
            kotlin.jvm.internal.k.f(type, "type");
            if (kotlin.jvm.internal.k.a(type.g(), "multipart")) {
                this.f16423b = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(String boundary) {
            kotlin.jvm.internal.k.f(boundary, "boundary");
            this.f16422a = ByteString.f16519e.c(boundary);
            this.f16423b = v.f16409h;
            this.f16424c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, kotlin.jvm.internal.f fVar) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.jvm.internal.k.e(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(StringBuilder sb, String key) {
            kotlin.jvm.internal.k.f(sb, "<this>");
            kotlin.jvm.internal.k.f(key, "key");
            sb.append('\"');
            int length = key.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = key.charAt(i10);
                if (cCharAt == '\n') {
                    sb.append("%0A");
                } else if (cCharAt == '\r') {
                    sb.append("%0D");
                } else if (cCharAt == '\"') {
                    sb.append("%22");
                } else {
                    sb.append(cCharAt);
                }
            }
            sb.append('\"');
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f16425c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f16426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f16427b;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final c a(r rVar, y body) {
                kotlin.jvm.internal.k.f(body, "body");
                kotlin.jvm.internal.f fVar = null;
                if ((rVar != null ? rVar.c("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((rVar != null ? rVar.c("Content-Length") : null) == null) {
                    return new c(rVar, body, fVar);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            public final c b(String name, String value) {
                kotlin.jvm.internal.k.f(name, "name");
                kotlin.jvm.internal.k.f(value, "value");
                return c(name, null, y.a.e(y.f16487a, value, null, 1, null));
            }

            public final c c(String name, String str, y body) {
                kotlin.jvm.internal.k.f(name, "name");
                kotlin.jvm.internal.k.f(body, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                b bVar = v.f16408g;
                bVar.a(sb, name);
                if (str != null) {
                    sb.append("; filename=");
                    bVar.a(sb, str);
                }
                String string = sb.toString();
                kotlin.jvm.internal.k.e(string, "StringBuilder().apply(builderAction).toString()");
                return a(new r.a().d("Content-Disposition", string).e(), body);
            }

            private a() {
            }
        }

        public /* synthetic */ c(r rVar, y yVar, kotlin.jvm.internal.f fVar) {
            this(rVar, yVar);
        }

        public final y a() {
            return this.f16427b;
        }

        public final r b() {
            return this.f16426a;
        }

        private c(r rVar, y yVar) {
            this.f16426a = rVar;
            this.f16427b = yVar;
        }
    }

    static {
        u.a aVar = u.f16401e;
        f16409h = aVar.a("multipart/mixed");
        f16410i = aVar.a("multipart/alternative");
        f16411j = aVar.a("multipart/digest");
        f16412k = aVar.a("multipart/parallel");
        f16413l = aVar.a("multipart/form-data");
        f16414m = new byte[]{58, 32};
        f16415n = new byte[]{13, 10};
        f16416o = new byte[]{45, 45};
    }

    public v(ByteString boundaryByteString, u type, List parts) {
        kotlin.jvm.internal.k.f(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.k.f(type, "type");
        kotlin.jvm.internal.k.f(parts, "parts");
        this.f16417b = boundaryByteString;
        this.f16418c = type;
        this.f16419d = parts;
        this.f16420e = u.f16401e.a(type + "; boundary=" + h());
        this.f16421f = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long i(w9.d dVar, boolean z10) throws EOFException {
        w9.c cVar;
        if (z10) {
            dVar = new w9.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f16419d.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar2 = (c) this.f16419d.get(i10);
            r rVarB = cVar2.b();
            y yVarA = cVar2.a();
            kotlin.jvm.internal.k.c(dVar);
            dVar.write(f16416o);
            dVar.t0(this.f16417b);
            dVar.write(f16415n);
            if (rVarB != null) {
                int size2 = rVarB.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    dVar.S(rVarB.f(i11)).write(f16414m).S(rVarB.i(i11)).write(f16415n);
                }
            }
            u uVarB = yVarA.b();
            if (uVarB != null) {
                dVar.S("Content-Type: ").S(uVarB.toString()).write(f16415n);
            }
            long jA = yVarA.a();
            if (jA != -1) {
                dVar.S("Content-Length: ").C0(jA).write(f16415n);
            } else if (z10) {
                kotlin.jvm.internal.k.c(cVar);
                cVar.d();
                return -1L;
            }
            byte[] bArr = f16415n;
            dVar.write(bArr);
            if (z10) {
                j10 += jA;
            } else {
                yVarA.g(dVar);
            }
            dVar.write(bArr);
        }
        kotlin.jvm.internal.k.c(dVar);
        byte[] bArr2 = f16416o;
        dVar.write(bArr2);
        dVar.t0(this.f16417b);
        dVar.write(bArr2);
        dVar.write(f16415n);
        if (!z10) {
            return j10;
        }
        kotlin.jvm.internal.k.c(cVar);
        long size3 = j10 + cVar.size();
        cVar.d();
        return size3;
    }

    @Override // okhttp3.y
    public long a() throws EOFException {
        long j10 = this.f16421f;
        if (j10 != -1) {
            return j10;
        }
        long jI = i(null, true);
        this.f16421f = jI;
        return jI;
    }

    @Override // okhttp3.y
    public u b() {
        return this.f16420e;
    }

    @Override // okhttp3.y
    public void g(w9.d sink) throws EOFException {
        kotlin.jvm.internal.k.f(sink, "sink");
        i(sink, false);
    }

    public final String h() {
        return this.f16417b.w();
    }
}
