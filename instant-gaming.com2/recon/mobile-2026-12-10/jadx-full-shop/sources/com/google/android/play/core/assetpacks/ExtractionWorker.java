package com.google.android.play.core.assetpacks;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtractionWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    t1 f10774e;

    public ExtractionWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        v1.a(context).c(this);
    }

    @Override // androidx.work.Worker
    public final androidx.work.s.a n() {
        return this.f10774e.b(e());
    }

    @Override // androidx.work.Worker
    public final androidx.work.i o() {
        return this.f10774e.a(e());
    }
}
