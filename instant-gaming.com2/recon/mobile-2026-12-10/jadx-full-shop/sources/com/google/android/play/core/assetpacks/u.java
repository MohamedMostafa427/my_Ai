package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class u implements t4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c6.f0 f11128g = new c6.f0("AssetPackServiceImpl");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Intent f11129h = new Intent("com.google.android.play.core.assetmoduleservice.BIND_ASSET_MODULE_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z1 f11131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k3 f11132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c6.q0 f11133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c6.q0 f11134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f11135f = new AtomicBoolean();

    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.play.core.assetpacks.d] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.play.core.assetpacks.d] */
    u(Context context, z1 z1Var, k3 k3Var) {
        this.f11130a = context.getPackageName();
        this.f11131b = z1Var;
        this.f11132c = k3Var;
        if (c6.g.b(context)) {
            Context contextA = c6.e.a(context);
            c6.f0 f0Var = f11128g;
            Intent intent = f11129h;
            this.f11133d = new c6.q0(contextA, f0Var, "AssetPackService", intent, new Object() { // from class: com.google.android.play.core.assetpacks.d
            }, null);
            this.f11134e = new c6.q0(c6.e.a(context), f0Var, "AssetPackService-keepAlive", intent, new Object() { // from class: com.google.android.play.core.assetpacks.d
            }, null);
        }
        f11128g.a("AssetPackService initiated.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 20300);
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(0);
        arrayList.add(1);
        bundle.putIntegerArrayList("supported_compression_formats", arrayList);
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        arrayList2.add(1);
        arrayList2.add(2);
        bundle.putIntegerArrayList("supported_patch_formats", arrayList2);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle h(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", i10);
        return bundle;
    }

    private static Task i() {
        f11128g.b("onError(%d)", -11);
        return Tasks.forException(new AssetPackException(-11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(int i10, String str, int i11) {
        if (this.f11133d == null) {
            throw new cz("The Play Store app is not installed or is an unofficial version.", i10);
        }
        f11128g.d("notifyModuleCompleted", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11133d.t(new h(this, taskCompletionSource, i10, str, taskCompletionSource, i11), taskCompletionSource);
    }

    static /* bridge */ /* synthetic */ Bundle k(int i10, String str, String str2, int i11) {
        Bundle bundleX = x(i10, str);
        bundleX.putString("slice_id", str2);
        bundleX.putInt("chunk_number", i11);
        return bundleX;
    }

    static /* bridge */ /* synthetic */ Bundle n(Map map) {
        Bundle bundleG = g();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (Map.Entry entry : map.entrySet()) {
            Bundle bundle = new Bundle();
            bundle.putString("installed_asset_module_name", (String) entry.getKey());
            bundle.putLong("installed_asset_module_version", ((Long) entry.getValue()).longValue());
            arrayList.add(bundle);
        }
        bundleG.putParcelableArrayList("installed_asset_module", arrayList);
        return bundleG;
    }

    static /* bridge */ /* synthetic */ ArrayList t(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    static /* bridge */ /* synthetic */ List u(u uVar, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AssetPackState assetPackState = (AssetPackState) b.a((Bundle) it.next(), uVar.f11131b, uVar.f11132c).c().values().iterator().next();
            if (assetPackState == null) {
                f11128g.b("onGetSessionStates: Bundle contained no pack.", new Object[0]);
            }
            if (j0.a(assetPackState.i())) {
                arrayList.add(assetPackState.h());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle x(int i10, String str) {
        Bundle bundleH = h(i10);
        bundleH.putString("module_name", str);
        return bundleH;
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void a(int i10) {
        if (this.f11133d == null) {
            throw new cz("The Play Store app is not installed or is an unofficial version.", i10);
        }
        f11128g.d("notifySessionFailed", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11133d.t(new i(this, taskCompletionSource, i10, taskCompletionSource), taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void b(int i10, String str) {
        j(i10, str, 10);
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void c(List list) {
        if (this.f11133d == null) {
            return;
        }
        f11128g.d("cancelDownloads(%s)", list);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11133d.t(new e(this, taskCompletionSource, list, taskCompletionSource), taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final Task d(Map map) {
        if (this.f11133d == null) {
            return i();
        }
        f11128g.d("syncPacks", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11133d.t(new f(this, taskCompletionSource, map, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final void e(int i10, String str, String str2, int i11) {
        if (this.f11133d == null) {
            throw new cz("The Play Store app is not installed or is an unofficial version.", i10);
        }
        f11128g.d("notifyChunkTransferred", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11133d.t(new g(this, taskCompletionSource, i10, str, str2, i11, taskCompletionSource), taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final Task f(int i10, String str, String str2, int i11) {
        if (this.f11133d == null) {
            return i();
        }
        f11128g.d("getChunkFileDescriptor(%s, %s, %d, session=%d)", str, str2, Integer.valueOf(i11), Integer.valueOf(i10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f11133d.t(new j(this, taskCompletionSource, i10, str, str2, i11, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.t4
    public final synchronized void f() {
        if (this.f11134e == null) {
            f11128g.e("Keep alive connection manager is not initialized.", new Object[0]);
            return;
        }
        c6.f0 f0Var = f11128g;
        f0Var.d("keepAlive", new Object[0]);
        if (!this.f11135f.compareAndSet(false, true)) {
            f0Var.d("Service is already kept alive.", new Object[0]);
        } else {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f11134e.t(new l(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        }
    }
}
