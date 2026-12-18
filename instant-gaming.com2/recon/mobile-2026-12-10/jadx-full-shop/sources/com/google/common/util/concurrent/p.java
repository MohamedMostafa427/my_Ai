package com.google.common.util.concurrent;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends com.google.common.collect.d implements Future {
    protected p() {
    }

    protected abstract Future b();

    public boolean cancel(boolean z10) {
        return b().cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return b().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return b().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return b().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return b().get(j10, timeUnit);
    }
}
