package com.google.android.play.core.assetpacks;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ExtractionWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    t1 f10760e;

    public ExtractionWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        v1.a(context).c(this);
    }

    @Override // androidx.work.Worker
    public final androidx.work.s.a n() {
        return this.f10760e.b(e());
    }

    @Override // androidx.work.Worker
    public final androidx.work.i o() {
        return this.f10760e.a(e());
    }
}
