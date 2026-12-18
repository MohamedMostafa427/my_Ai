package com.google.android.gms.internal.base;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface zal {
    ExecutorService zaa(int i10, int i11);

    ExecutorService zab(int i10, ThreadFactory threadFactory, int i11);

    ExecutorService zac(ThreadFactory threadFactory, int i10);
}
