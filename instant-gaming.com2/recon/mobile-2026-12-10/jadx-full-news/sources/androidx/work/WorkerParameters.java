package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f5448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f5449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f5450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f5451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f5453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private kotlin.coroutines.d f5454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o2.b f5455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n0 f5456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b0 f5457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j f5458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5459l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f5460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f5461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f5462c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f5460a = list;
            this.f5461b = list;
        }
    }

    public WorkerParameters(UUID uuid, f fVar, Collection collection, a aVar, int i10, int i11, Executor executor, kotlin.coroutines.d dVar, o2.b bVar, n0 n0Var, b0 b0Var, j jVar) {
        this.f5448a = uuid;
        this.f5449b = fVar;
        this.f5450c = new HashSet(collection);
        this.f5451d = aVar;
        this.f5452e = i10;
        this.f5459l = i11;
        this.f5453f = executor;
        this.f5454g = dVar;
        this.f5455h = bVar;
        this.f5456i = n0Var;
        this.f5457j = b0Var;
        this.f5458k = jVar;
    }

    public Executor a() {
        return this.f5453f;
    }

    public j b() {
        return this.f5458k;
    }

    public int c() {
        return this.f5459l;
    }

    public UUID d() {
        return this.f5448a;
    }

    public f e() {
        return this.f5449b;
    }

    public int f() {
        return this.f5452e;
    }

    public a g() {
        return this.f5451d;
    }

    public Set h() {
        return this.f5450c;
    }
}
