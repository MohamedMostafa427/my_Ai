package x4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class o {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class a {
        public abstract o a();

        abstract a b(v4.c cVar);

        abstract a c(v4.d dVar);

        abstract a d(v4.g gVar);

        public abstract a e(p pVar);

        public abstract a f(String str);
    }

    o() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract v4.c b();

    abstract v4.d c();

    public byte[] d() {
        return (byte[]) e().apply(c().c());
    }

    abstract v4.g e();

    public abstract p f();

    public abstract String g();
}
