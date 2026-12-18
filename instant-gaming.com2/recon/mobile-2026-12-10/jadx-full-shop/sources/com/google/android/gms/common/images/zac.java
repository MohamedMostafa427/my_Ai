package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Asserts;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zac implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final Uri zab;
    private final Bitmap zac;
    private final CountDownLatch zad;

    public zac(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z10, CountDownLatch countDownLatch) {
        Objects.requireNonNull(imageManager);
        this.zaa = imageManager;
        this.zab = uri;
        this.zac = bitmap;
        this.zad = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("OnBitmapLoadedRunnable must be executed in the main thread");
        ImageManager imageManager = this.zaa;
        Map mapZai = imageManager.zai();
        Uri uri = this.zab;
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) mapZai.remove(uri);
        if (imageReceiver != null) {
            ArrayList arrayListZad = imageReceiver.zad();
            int size = arrayListZad.size();
            for (int i10 = 0; i10 < size; i10++) {
                zag zagVar = (zag) arrayListZad.get(i10);
                Bitmap bitmap = this.zac;
                if (bitmap != null) {
                    zagVar.zab(imageManager.zad(), bitmap, false);
                } else {
                    imageManager.zaj().put(uri, Long.valueOf(SystemClock.elapsedRealtime()));
                    zagVar.zac(imageManager.zad(), imageManager.zag(), false);
                }
                if (!(zagVar instanceof zaf)) {
                    imageManager.zah().remove(zagVar);
                }
            }
        }
        this.zad.countDown();
        synchronized (ImageManager.zaa) {
            ImageManager.zab.remove(uri);
        }
    }
}
