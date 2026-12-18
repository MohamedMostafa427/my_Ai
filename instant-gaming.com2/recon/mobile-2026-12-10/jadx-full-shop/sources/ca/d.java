package ca;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ExecutorService f6548m = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f6553e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f6555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f6556h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    List f6558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f6559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f6560l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f6549a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f6550b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6551c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f6552d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f6554f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ExecutorService f6557i = f6548m;

    d() {
    }

    f a() {
        f fVar = this.f6559k;
        return fVar != null ? fVar : f.a.a();
    }

    g b() {
        g gVar = this.f6560l;
        if (gVar != null) {
            return gVar;
        }
        if (da.a.a()) {
            return da.a.b().f13071b;
        }
        return null;
    }
}
