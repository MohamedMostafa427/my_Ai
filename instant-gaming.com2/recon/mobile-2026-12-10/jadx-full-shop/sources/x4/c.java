package x4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f18229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v4.d f18231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v4.g f18232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v4.c f18233e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f18234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private v4.d f18236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private v4.g f18237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v4.c f18238e;

        b() {
        }

        @Override // x4.o.a
        public o a() {
            String str = "";
            if (this.f18234a == null) {
                str = " transportContext";
            }
            if (this.f18235b == null) {
                str = str + " transportName";
            }
            if (this.f18236c == null) {
                str = str + " event";
            }
            if (this.f18237d == null) {
                str = str + " transformer";
            }
            if (this.f18238e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f18234a, this.f18235b, this.f18236c, this.f18237d, this.f18238e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // x4.o.a
        o.a b(v4.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f18238e = cVar;
            return this;
        }

        @Override // x4.o.a
        o.a c(v4.d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f18236c = dVar;
            return this;
        }

        @Override // x4.o.a
        o.a d(v4.g gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f18237d = gVar;
            return this;
        }

        @Override // x4.o.a
        public o.a e(p pVar) {
            if (pVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f18234a = pVar;
            return this;
        }

        @Override // x4.o.a
        public o.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f18235b = str;
            return this;
        }
    }

    @Override // x4.o
    public v4.c b() {
        return this.f18233e;
    }

    @Override // x4.o
    v4.d c() {
        return this.f18231c;
    }

    @Override // x4.o
    v4.g e() {
        return this.f18232d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f18229a.equals(oVar.f()) && this.f18230b.equals(oVar.g()) && this.f18231c.equals(oVar.c()) && this.f18232d.equals(oVar.e()) && this.f18233e.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // x4.o
    public p f() {
        return this.f18229a;
    }

    @Override // x4.o
    public String g() {
        return this.f18230b;
    }

    public int hashCode() {
        return ((((((((this.f18229a.hashCode() ^ 1000003) * 1000003) ^ this.f18230b.hashCode()) * 1000003) ^ this.f18231c.hashCode()) * 1000003) ^ this.f18232d.hashCode()) * 1000003) ^ this.f18233e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f18229a + ", transportName=" + this.f18230b + ", event=" + this.f18231c + ", transformer=" + this.f18232d + ", encoding=" + this.f18233e + "}";
    }

    private c(p pVar, String str, v4.d dVar, v4.g gVar, v4.c cVar) {
        this.f18229a = pVar;
        this.f18230b = str;
        this.f18231c = dVar;
        this.f18232d = gVar;
        this.f18233e = cVar;
    }
}
