package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Asserts;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class zab implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final zag zab;

    public zab(ImageManager imageManager, zag zagVar) {
        Objects.requireNonNull(imageManager);
        this.zaa = imageManager;
        this.zab = zagVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
        ImageManager imageManager = this.zaa;
        Map mapZah = imageManager.zah();
        zag zagVar = this.zab;
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) mapZah.get(zagVar);
        if (imageReceiver != null) {
            imageManager.zah().remove(zagVar);
            imageReceiver.zab(zagVar);
        }
        Uri uri = zagVar.zaa.zaa;
        if (uri == null) {
            zagVar.zac(imageManager.zad(), imageManager.zag(), true);
            return;
        }
        Long l10 = (Long) imageManager.zaj().get(uri);
        if (l10 != null) {
            if (SystemClock.elapsedRealtime() - l10.longValue() < 3600000) {
                zagVar.zac(imageManager.zad(), imageManager.zag(), true);
                return;
            }
            imageManager.zaj().remove(uri);
        }
        zagVar.zaa(null, false, true, false);
        ImageManager.ImageReceiver imageReceiver2 = (ImageManager.ImageReceiver) imageManager.zai().get(uri);
        if (imageReceiver2 == null) {
            imageReceiver2 = new ImageManager.ImageReceiver(imageManager, uri);
            imageManager.zai().put(uri, imageReceiver2);
        }
        imageReceiver2.zaa(zagVar);
        if (!(zagVar instanceof zaf)) {
            imageManager.zah().put(zagVar, imageReceiver2);
        }
        synchronized (ImageManager.zaa) {
            try {
                if (!ImageManager.zab.contains(uri)) {
                    ImageManager.zab.add(uri);
                    imageReceiver2.zac();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
