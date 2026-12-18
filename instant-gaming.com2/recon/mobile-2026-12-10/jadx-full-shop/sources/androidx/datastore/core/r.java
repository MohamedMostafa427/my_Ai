package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f3019b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Throwable readException, int i10) {
        super(i10, null);
        kotlin.jvm.internal.j.f(readException, "readException");
        this.f3019b = readException;
    }

    public final Throwable b() {
        return this.f3019b;
    }
}
