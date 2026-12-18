package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends p implements ListenableFuture {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListenableFuture f11477a;

        protected a(ListenableFuture listenableFuture) {
            this.f11477a = (ListenableFuture) com.google.common.base.j.j(listenableFuture);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final ListenableFuture b() {
            return this.f11477a;
        }
    }

    protected q() {
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        a().addListener(runnable, executor);
    }

    /* JADX INFO: renamed from: c */
    protected abstract ListenableFuture a();
}
