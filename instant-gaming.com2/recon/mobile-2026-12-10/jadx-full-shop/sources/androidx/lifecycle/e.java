package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface e extends m {
    void a(n nVar);

    default void b(n owner) {
        kotlin.jvm.internal.j.f(owner, "owner");
    }

    default void e(n owner) {
        kotlin.jvm.internal.j.f(owner, "owner");
    }

    default void onDestroy(n owner) {
        kotlin.jvm.internal.j.f(owner, "owner");
    }

    default void onStart(n owner) {
        kotlin.jvm.internal.j.f(owner, "owner");
    }

    default void onStop(n owner) {
        kotlin.jvm.internal.j.f(owner, "owner");
    }
}
