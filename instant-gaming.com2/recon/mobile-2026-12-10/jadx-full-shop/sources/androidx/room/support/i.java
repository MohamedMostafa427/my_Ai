package androidx.room.support;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements a2.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.d.c f4771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AutoCloser f4772b;

    public i(a2.d.c delegate, AutoCloser autoCloser) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        kotlin.jvm.internal.j.f(autoCloser, "autoCloser");
        this.f4771a = delegate;
        this.f4772b = autoCloser;
    }

    @Override // a2.d.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AutoClosingRoomOpenHelper a(a2.d.b configuration) {
        kotlin.jvm.internal.j.f(configuration, "configuration");
        return new AutoClosingRoomOpenHelper(this.f4771a.a(configuration), this.f4772b);
    }
}
