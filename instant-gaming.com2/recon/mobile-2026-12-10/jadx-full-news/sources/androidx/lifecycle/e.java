package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface e extends m {
    void a(n nVar);

    default void b(n owner) {
        kotlin.jvm.internal.k.f(owner, "owner");
    }

    default void e(n owner) {
        kotlin.jvm.internal.k.f(owner, "owner");
    }

    default void onDestroy(n owner) {
        kotlin.jvm.internal.k.f(owner, "owner");
    }

    default void onStart(n owner) {
        kotlin.jvm.internal.k.f(owner, "owner");
    }

    default void onStop(n owner) {
        kotlin.jvm.internal.k.f(owner, "owner");
    }
}
