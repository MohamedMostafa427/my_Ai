package com.google.android.play.core.assetpacks;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class o1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.f0 f11014a = new c6.f0("ExtractionForegroundServiceConnection");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11015b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f11016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExtractionForegroundService f11017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Notification f11018e;

    o1(Context context) {
        this.f11016c = context;
    }

    private final void d() {
        ArrayList arrayList;
        synchronized (this.f11015b) {
            arrayList = new ArrayList(this.f11015b);
            this.f11015b.clear();
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((c6.b0) arrayList.get(i10)).X(new Bundle(), new Bundle());
            } catch (RemoteException unused) {
                this.f11014a.b("Could not resolve Play Store service state update callback.", new Object[0]);
            }
        }
    }

    final void a(Notification notification) {
        this.f11018e = notification;
    }

    final void b() {
        this.f11014a.a("Stopping foreground installation service.", new Object[0]);
        this.f11016c.unbindService(this);
        ExtractionForegroundService extractionForegroundService = this.f11017d;
        if (extractionForegroundService != null) {
            extractionForegroundService.a();
        }
        d();
    }

    final void c(c6.b0 b0Var) {
        synchronized (this.f11015b) {
            this.f11015b.add(b0Var);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f11014a.a("Starting foreground installation service.", new Object[0]);
        ExtractionForegroundService extractionForegroundService = ((n1) iBinder).f10999h;
        this.f11017d = extractionForegroundService;
        extractionForegroundService.startForeground(-1883842196, this.f11018e);
        d();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
