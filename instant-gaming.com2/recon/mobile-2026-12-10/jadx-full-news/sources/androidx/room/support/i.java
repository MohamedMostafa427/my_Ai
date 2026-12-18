package androidx.room.support;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements a2.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.d.c f4776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AutoCloser f4777b;

    public i(a2.d.c delegate, AutoCloser autoCloser) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        kotlin.jvm.internal.k.f(autoCloser, "autoCloser");
        this.f4776a = delegate;
        this.f4777b = autoCloser;
    }

    @Override // a2.d.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AutoClosingRoomOpenHelper a(a2.d.b configuration) {
        kotlin.jvm.internal.k.f(configuration, "configuration");
        return new AutoClosingRoomOpenHelper(this.f4776a.a(configuration), this.f4777b);
    }
}
