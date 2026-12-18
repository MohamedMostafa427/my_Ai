package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3009c;

    public e(Object obj, int i10, int i11) {
        super(i11, null);
        this.f3008b = obj;
        this.f3009c = i10;
    }

    public final void b() {
        Object obj = this.f3008b;
        if ((obj != null ? obj.hashCode() : 0) != this.f3009c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.f3008b;
    }
}
