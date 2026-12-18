package com.bumptech.glide.request;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface RequestCoordinator {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
