package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class r extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f3024b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Throwable readException, int i10) {
        super(i10, null);
        kotlin.jvm.internal.k.f(readException, "readException");
        this.f3024b = readException;
    }

    public final Throwable b() {
        return this.f3024b;
    }
}
