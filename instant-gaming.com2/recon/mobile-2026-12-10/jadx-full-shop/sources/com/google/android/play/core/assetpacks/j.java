package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class j extends c6.g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f10939c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10940e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f10941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f10942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ u f10944k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(u uVar, TaskCompletionSource taskCompletionSource, int i10, String str, String str2, int i11, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f10939c = i10;
        this.f10940e = str;
        this.f10941h = str2;
        this.f10942i = i11;
        this.f10943j = taskCompletionSource2;
        this.f10944k = uVar;
    }

    @Override // c6.g0
    protected final void a() {
        try {
            ((c6.w) this.f10944k.f11133d.e()).B(this.f10944k.f11130a, u.k(this.f10939c, this.f10940e, this.f10941h, this.f10942i), u.g(), new o(this.f10944k, this.f10943j));
        } catch (RemoteException e10) {
            u.f11128g.b("getChunkFileDescriptor(%s, %s, %d, session=%d)", this.f10940e, this.f10941h, Integer.valueOf(this.f10942i), Integer.valueOf(this.f10939c));
            this.f10943j.trySetException(new RuntimeException(e10));
        }
    }
}
