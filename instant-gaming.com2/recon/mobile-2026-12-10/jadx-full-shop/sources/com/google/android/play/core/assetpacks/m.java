package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
abstract class m extends c6.x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final TaskCompletionSource f10996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ u f10997i;

    m(u uVar, TaskCompletionSource taskCompletionSource) {
        this.f10997i = uVar;
        this.f10996h = taskCompletionSource;
    }

    @Override // c6.y
    public final void C(Bundle bundle, Bundle bundle2) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onNotifySessionFailed(%d)", Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // c6.y
    public final void G(int i10, Bundle bundle) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onCancelDownload(%d)", Integer.valueOf(i10));
    }

    @Override // c6.y
    public final void M(Bundle bundle, Bundle bundle2) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onRemoveModule()", new Object[0]);
    }

    @Override // c6.y
    public void Q(Bundle bundle) {
        this.f10997i.f11133d.u(this.f10996h);
        int i10 = bundle.getInt("error_code");
        u.f11128g.b("onError(%d)", Integer.valueOf(i10));
        this.f10996h.trySetException(new AssetPackException(i10));
    }

    @Override // c6.y
    public void S(Bundle bundle, Bundle bundle2) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onRequestDownloadInfo()", new Object[0]);
    }

    @Override // c6.y
    public void X(Bundle bundle, Bundle bundle2) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onGetChunkFileDescriptor", new Object[0]);
    }

    @Override // c6.y
    public final void a(Bundle bundle) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onCancelDownloads()", new Object[0]);
    }

    @Override // c6.y
    public final void b(int i10, Bundle bundle) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onGetSession(%d)", Integer.valueOf(i10));
    }

    @Override // c6.y
    public void j(Bundle bundle, Bundle bundle2) {
        this.f10997i.f11134e.u(this.f10996h);
        u.f11128g.d("onKeepAlive(%b)", Boolean.valueOf(bundle.getBoolean("keep_alive")));
    }

    @Override // c6.y
    public void m(int i10, Bundle bundle) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onStartDownload(%d)", Integer.valueOf(i10));
    }

    @Override // c6.y
    public void r(List list) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onGetSessionStates", new Object[0]);
    }

    @Override // c6.y
    public final void t(Bundle bundle, Bundle bundle2) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onNotifyChunkTransferred(%s, %s, %d, session=%d)", bundle.getString("module_name"), bundle.getString("slice_id"), Integer.valueOf(bundle.getInt("chunk_number")), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // c6.y
    public final void w(Bundle bundle, Bundle bundle2) {
        this.f10997i.f11133d.u(this.f10996h);
        u.f11128g.d("onNotifyModuleCompleted(%s, sessionId=%d)", bundle.getString("module_name"), Integer.valueOf(bundle.getInt("session_id")));
    }
}
