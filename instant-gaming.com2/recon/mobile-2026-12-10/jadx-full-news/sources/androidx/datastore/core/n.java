package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final m a(String filePath) {
        kotlin.jvm.internal.k.f(filePath, "filePath");
        return new SingleProcessCoordinator(filePath);
    }
}
