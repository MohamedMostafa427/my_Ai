package z4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f18819b = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18820a;

    private c(Object obj) {
        this.f18820a = obj;
    }

    public static b a(Object obj) {
        return new c(d.c(obj, "instance cannot be null"));
    }

    @Override // y7.a
    public Object get() {
        return this.f18820a;
    }
}
