package com.google.common.util.concurrent;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public interface y extends ExecutorService, AutoCloseable {
    ListenableFuture submit(Runnable runnable);
}
