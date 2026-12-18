package okhttp3;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f16424g = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f16425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f16426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final u f16427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u f16428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f16429l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f16430m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f16431n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f16432o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteString f16433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f16434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f16435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f16436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f16437f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteString f16438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u f16439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f16440c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            b(c.f16441c.b(name, value));
            return this;
        }

        public final a b(c part) {
            kotlin.jvm.internal.j.f(part, "part");
            this.f16440c.add(part);
            return this;
        }

        public final v c() {
            if (this.f16440c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new v(this.f16438a, this.f16439b, l9.d.S(this.f16440c));
        }

        public final a d(u type) {
            kotlin.jvm.internal.j.f(type, "type");
            if (kotlin.jvm.internal.j.a(type.g(), "multipart")) {
                this.f16439b = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(String boundary) {
            kotlin.jvm.internal.j.f(boundary, "boundary");
            this.f16438a = ByteString.f16535e.c(boundary);
            this.f16439b = v.f16425h;
            this.f16440c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, kotlin.jvm.internal.f fVar) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.jvm.internal.j.e(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(StringBuilder sb, String key) {
            kotlin.jvm.internal.j.f(sb, "<this>");
            kotlin.jvm.internal.j.f(key, "key");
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f16441c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f16442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f16443b;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final c a(r rVar, y body) {
                kotlin.jvm.internal.j.f(body, "body");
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
                kotlin.jvm.internal.j.f(name, "name");
                kotlin.jvm.internal.j.f(value, "value");
                return c(name, null, y.a.f(y.f16503a, value, null, 1, null));
            }

            public final c c(String name, String str, y body) {
                kotlin.jvm.internal.j.f(name, "name");
                kotlin.jvm.internal.j.f(body, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                b bVar = v.f16424g;
                bVar.a(sb, name);
                if (str != null) {
                    sb.append("; filename=");
                    bVar.a(sb, str);
                }
                String string = sb.toString();
                kotlin.jvm.internal.j.e(string, "StringBuilder().apply(builderAction).toString()");
                return a(new r.a().d("Content-Disposition", string).e(), body);
            }

            private a() {
            }
        }

        public /* synthetic */ c(r rVar, y yVar, kotlin.jvm.internal.f fVar) {
            this(rVar, yVar);
        }

        public final y a() {
            return this.f16443b;
        }

        public final r b() {
            return this.f16442a;
        }

        private c(r rVar, y yVar) {
            this.f16442a = rVar;
            this.f16443b = yVar;
        }
    }

    static {
        u.a aVar = u.f16417e;
        f16425h = aVar.a("multipart/mixed");
        f16426i = aVar.a("multipart/alternative");
        f16427j = aVar.a("multipart/digest");
        f16428k = aVar.a("multipart/parallel");
        f16429l = aVar.a("multipart/form-data");
        f16430m = new byte[]{58, 32};
        f16431n = new byte[]{13, 10};
        f16432o = new byte[]{45, 45};
    }

    public v(ByteString boundaryByteString, u type, List parts) {
        kotlin.jvm.internal.j.f(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.j.f(type, "type");
        kotlin.jvm.internal.j.f(parts, "parts");
        this.f16433b = boundaryByteString;
        this.f16434c = type;
        this.f16435d = parts;
        this.f16436e = u.f16417e.a(type + "; boundary=" + i());
        this.f16437f = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long j(w9.d dVar, boolean z10) throws EOFException {
        w9.c cVar;
        if (z10) {
            dVar = new w9.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f16435d.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar2 = (c) this.f16435d.get(i10);
            r rVarB = cVar2.b();
            y yVarA = cVar2.a();
            kotlin.jvm.internal.j.c(dVar);
            dVar.write(f16432o);
            dVar.t0(this.f16433b);
            dVar.write(f16431n);
            if (rVarB != null) {
                int size2 = rVarB.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    dVar.S(rVarB.f(i11)).write(f16430m).S(rVarB.i(i11)).write(f16431n);
                }
            }
            u uVarB = yVarA.b();
            if (uVarB != null) {
                dVar.S("Content-Type: ").S(uVarB.toString()).write(f16431n);
            }
            long jA = yVarA.a();
            if (jA != -1) {
                dVar.S("Content-Length: ").C0(jA).write(f16431n);
            } else if (z10) {
                kotlin.jvm.internal.j.c(cVar);
                cVar.d();
                return -1L;
            }
            byte[] bArr = f16431n;
            dVar.write(bArr);
            if (z10) {
                j10 += jA;
            } else {
                yVarA.h(dVar);
            }
            dVar.write(bArr);
        }
        kotlin.jvm.internal.j.c(dVar);
        byte[] bArr2 = f16432o;
        dVar.write(bArr2);
        dVar.t0(this.f16433b);
        dVar.write(bArr2);
        dVar.write(f16431n);
        if (!z10) {
            return j10;
        }
        kotlin.jvm.internal.j.c(cVar);
        long size3 = j10 + cVar.size();
        cVar.d();
        return size3;
    }

    @Override // okhttp3.y
    public long a() throws EOFException {
        long j10 = this.f16437f;
        if (j10 != -1) {
            return j10;
        }
        long j11 = j(null, true);
        this.f16437f = j11;
        return j11;
    }

    @Override // okhttp3.y
    public u b() {
        return this.f16436e;
    }

    @Override // okhttp3.y
    public void h(w9.d sink) throws EOFException {
        kotlin.jvm.internal.j.f(sink, "sink");
        j(sink, false);
    }

    public final String i() {
        return this.f16433b.w();
    }
}
