package ca;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ExecutorService f6535m = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f6540e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f6542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f6543h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    List f6545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f6546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f6547l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f6536a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f6537b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6538c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f6539d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f6541f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ExecutorService f6544i = f6535m;

    d() {
    }

    f a() {
        f fVar = this.f6546k;
        return fVar != null ? fVar : f.a.a();
    }

    g b() {
        g gVar = this.f6547l;
        if (gVar != null) {
            return gVar;
        }
        if (da.a.a()) {
            return da.a.b().f13054b;
        }
        return null;
    }
}
