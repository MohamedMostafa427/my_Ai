package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.firebase.messaging.Constants;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class zzp implements ServiceConnection {
    int zza;
    final Messenger zzb;
    zzq zzc;
    final Queue zzd;
    final SparseArray zze;
    final /* synthetic */ zzv zzf;

    /* synthetic */ zzp(zzv zzvVar, byte[] bArr) {
        Objects.requireNonNull(zzvVar);
        this.zzf = zzvVar;
        this.zza = 0;
        this.zzb = new Messenger(new com.google.android.gms.internal.cloudmessaging.zzv(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.zzo
            @Override // android.os.Handler.Callback
            public final /* synthetic */ boolean handleMessage(Message message) {
                int i10 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    new StringBuilder(String.valueOf(i10).length() + 30);
                }
                zzp zzpVar = this.zza;
                synchronized (zzpVar) {
                    try {
                        SparseArray sparseArray = zzpVar.zze;
                        zzs zzsVar = (zzs) sparseArray.get(i10);
                        if (zzsVar == null) {
                            new StringBuilder(String.valueOf(i10).length() + 39);
                            return true;
                        }
                        sparseArray.remove(i10);
                        zzpVar.zze();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            zzsVar.zzd(new zzt(4, "Not supported by GmsCore", null));
                            return true;
                        }
                        zzsVar.zzb(data);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }));
        this.zzd = new ArrayDeque();
        this.zze = new SparseArray();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        zzv zzvVar = this.zzf;
        zzvVar.zze().execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzk
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                IBinder iBinder2 = iBinder;
                zzp zzpVar = this.zza;
                synchronized (zzpVar) {
                    if (iBinder2 == null) {
                        zzpVar.zzc(0, "Null service connection");
                        return;
                    }
                    try {
                        zzpVar.zzc = new zzq(iBinder2);
                        zzpVar.zza = 2;
                        zzpVar.zzb();
                    } catch (RemoteException e10) {
                        zzpVar.zzc(0, e10.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzv zzvVar = this.zzf;
        zzvVar.zze().execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzc(2, "Service disconnected");
            }
        });
    }

    final synchronized boolean zza(zzs zzsVar) {
        try {
            int i10 = this.zza;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.zzd.add(zzsVar);
                    return true;
                }
                if (i10 != 2) {
                    return false;
                }
                this.zzd.add(zzsVar);
                zzb();
                return true;
            }
            this.zzd.add(zzsVar);
            Preconditions.checkState(this.zza == 0);
            this.zza = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            try {
                ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
                zzv zzvVar = this.zzf;
                if (connectionTracker.bindService(zzvVar.zzd(), intent, this, 1)) {
                    zzvVar.zze().schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzj
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzf();
                        }
                    }, 30L, TimeUnit.SECONDS);
                } else {
                    zzc(0, "Unable to bind to service");
                }
            } catch (SecurityException e10) {
                zzd(0, "Unable to bind to service", e10);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    final void zzb() {
        this.zzf.zze().execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                final zzs zzsVar;
                int i10;
                while (true) {
                    final zzp zzpVar = this.zza;
                    synchronized (zzpVar) {
                        try {
                            if (zzpVar.zza != 2) {
                                return;
                            }
                            Queue queue = zzpVar.zzd;
                            if (queue.isEmpty()) {
                                zzpVar.zze();
                                return;
                            }
                            zzsVar = (zzs) queue.poll();
                            SparseArray sparseArray = zzpVar.zze;
                            i10 = zzsVar.zza;
                            sparseArray.put(i10, zzsVar);
                            zzpVar.zzf.zze().schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzn
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzpVar.zzg(zzsVar.zza);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(zzsVar));
                    }
                    zzv zzvVar = zzpVar.zzf;
                    Messenger messenger = zzpVar.zzb;
                    int i11 = zzsVar.zzc;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i11;
                    messageObtain.arg1 = i10;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", zzsVar.zza());
                    bundle.putString("pkg", zzvVar.zzd().getPackageName());
                    bundle.putBundle(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, zzsVar.zzd);
                    messageObtain.setData(bundle);
                    try {
                        zzpVar.zzc.zza(messageObtain);
                    } catch (RemoteException e10) {
                        zzpVar.zzc(2, e10.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void zzc(int i10, String str) {
        zzd(i10, str, null);
    }

    final synchronized void zzd(int i10, String str, Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i11 = this.zza;
            if (i11 == 0) {
                throw new IllegalStateException();
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.zza = 4;
                return;
            }
            this.zza = 4;
            ConnectionTracker.getInstance().unbindService(this.zzf.zzd(), this);
            zzt zztVar = new zzt(i10, str, th);
            Queue queue = this.zzd;
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                ((zzs) it.next()).zzd(zztVar);
            }
            queue.clear();
            int i12 = 0;
            while (true) {
                SparseArray sparseArray = this.zze;
                if (i12 >= sparseArray.size()) {
                    sparseArray.clear();
                    return;
                } else {
                    ((zzs) sparseArray.valueAt(i12)).zzd(zztVar);
                    i12++;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final synchronized void zze() {
        if (this.zza == 2 && this.zzd.isEmpty() && this.zze.size() == 0) {
            this.zza = 3;
            ConnectionTracker.getInstance().unbindService(this.zzf.zzd(), this);
        }
    }

    final synchronized void zzf() {
        if (this.zza == 1) {
            zzc(1, "Timed out while binding");
        }
    }

    final synchronized void zzg(int i10) {
        SparseArray sparseArray = this.zze;
        zzs zzsVar = (zzs) sparseArray.get(i10);
        if (zzsVar != null) {
            new StringBuilder(String.valueOf(i10).length() + 20);
            sparseArray.remove(i10);
            zzsVar.zzd(new zzt(3, "Timed out waiting for response", null));
            zze();
        }
    }
}
