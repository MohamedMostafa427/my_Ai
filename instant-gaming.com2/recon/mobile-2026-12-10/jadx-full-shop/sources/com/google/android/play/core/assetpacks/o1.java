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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class o1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c6.f0 f11028a = new c6.f0("ExtractionForegroundServiceConnection");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11029b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f11030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExtractionForegroundService f11031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Notification f11032e;

    o1(Context context) {
        this.f11030c = context;
    }

    private final void d() {
        ArrayList arrayList;
        synchronized (this.f11029b) {
            arrayList = new ArrayList(this.f11029b);
            this.f11029b.clear();
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((c6.b0) arrayList.get(i10)).X(new Bundle(), new Bundle());
            } catch (RemoteException unused) {
                this.f11028a.b("Could not resolve Play Store service state update callback.", new Object[0]);
            }
        }
    }

    final void a(Notification notification) {
        this.f11032e = notification;
    }

    final void b() {
        this.f11028a.a("Stopping foreground installation service.", new Object[0]);
        this.f11030c.unbindService(this);
        ExtractionForegroundService extractionForegroundService = this.f11031d;
        if (extractionForegroundService != null) {
            extractionForegroundService.a();
        }
        d();
    }

    final void c(c6.b0 b0Var) {
        synchronized (this.f11029b) {
            this.f11029b.add(b0Var);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f11028a.a("Starting foreground installation service.", new Object[0]);
        ExtractionForegroundService extractionForegroundService = ((n1) iBinder).f11013h;
        this.f11031d = extractionForegroundService;
        extractionForegroundService.startForeground(-1883842196, this.f11032e);
        d();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
