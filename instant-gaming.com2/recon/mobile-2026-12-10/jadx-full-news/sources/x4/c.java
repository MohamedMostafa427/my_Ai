package x4;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f18213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v4.d f18215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v4.g f18216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v4.c f18217e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f18218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private v4.d f18220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private v4.g f18221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v4.c f18222e;

        b() {
        }

        @Override // x4.o.a
        public o a() {
            String str = "";
            if (this.f18218a == null) {
                str = " transportContext";
            }
            if (this.f18219b == null) {
                str = str + " transportName";
            }
            if (this.f18220c == null) {
                str = str + " event";
            }
            if (this.f18221d == null) {
                str = str + " transformer";
            }
            if (this.f18222e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f18218a, this.f18219b, this.f18220c, this.f18221d, this.f18222e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // x4.o.a
        o.a b(v4.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f18222e = cVar;
            return this;
        }

        @Override // x4.o.a
        o.a c(v4.d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f18220c = dVar;
            return this;
        }

        @Override // x4.o.a
        o.a d(v4.g gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f18221d = gVar;
            return this;
        }

        @Override // x4.o.a
        public o.a e(p pVar) {
            if (pVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f18218a = pVar;
            return this;
        }

        @Override // x4.o.a
        public o.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f18219b = str;
            return this;
        }
    }

    @Override // x4.o
    public v4.c b() {
        return this.f18217e;
    }

    @Override // x4.o
    v4.d c() {
        return this.f18215c;
    }

    @Override // x4.o
    v4.g e() {
        return this.f18216d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f18213a.equals(oVar.f()) && this.f18214b.equals(oVar.g()) && this.f18215c.equals(oVar.c()) && this.f18216d.equals(oVar.e()) && this.f18217e.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // x4.o
    public p f() {
        return this.f18213a;
    }

    @Override // x4.o
    public String g() {
        return this.f18214b;
    }

    public int hashCode() {
        return ((((((((this.f18213a.hashCode() ^ 1000003) * 1000003) ^ this.f18214b.hashCode()) * 1000003) ^ this.f18215c.hashCode()) * 1000003) ^ this.f18216d.hashCode()) * 1000003) ^ this.f18217e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f18213a + ", transportName=" + this.f18214b + ", event=" + this.f18215c + ", transformer=" + this.f18216d + ", encoding=" + this.f18217e + "}";
    }

    private c(p pVar, String str, v4.d dVar, v4.g gVar, v4.c cVar) {
        this.f18213a = pVar;
        this.f18214b = str;
        this.f18215c = dVar;
        this.f18216d = gVar;
        this.f18217e = cVar;
    }
}
