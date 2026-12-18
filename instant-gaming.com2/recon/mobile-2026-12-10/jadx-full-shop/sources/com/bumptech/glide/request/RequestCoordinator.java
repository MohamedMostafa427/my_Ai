package com.bumptech.glide.request;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface RequestCoordinator {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z10) {
            this.isComplete = z10;
        }

        boolean b() {
            return this.isComplete;
        }
    }

    boolean b();

    void c(l3.b bVar);

    boolean d(l3.b bVar);

    boolean e(l3.b bVar);

    boolean f(l3.b bVar);

    RequestCoordinator getRoot();

    void i(l3.b bVar);
}
