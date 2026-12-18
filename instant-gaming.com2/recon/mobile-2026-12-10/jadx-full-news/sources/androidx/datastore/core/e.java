package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3014c;

    public e(Object obj, int i10, int i11) {
        super(i11, null);
        this.f3013b = obj;
        this.f3014c = i10;
    }

    public final void b() {
        Object obj = this.f3013b;
        if ((obj != null ? obj.hashCode() : 0) != this.f3014c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.f3013b;
    }
}
