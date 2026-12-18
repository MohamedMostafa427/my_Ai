package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f5443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f5444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f5445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f5446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f5448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private kotlin.coroutines.d f5449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o2.b f5450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n0 f5451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b0 f5452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j f5453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5454l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f5455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f5456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f5457c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f5455a = list;
            this.f5456b = list;
        }
    }

    public WorkerParameters(UUID uuid, f fVar, Collection collection, a aVar, int i10, int i11, Executor executor, kotlin.coroutines.d dVar, o2.b bVar, n0 n0Var, b0 b0Var, j jVar) {
        this.f5443a = uuid;
        this.f5444b = fVar;
        this.f5445c = new HashSet(collection);
        this.f5446d = aVar;
        this.f5447e = i10;
        this.f5454l = i11;
        this.f5448f = executor;
        this.f5449g = dVar;
        this.f5450h = bVar;
        this.f5451i = n0Var;
        this.f5452j = b0Var;
        this.f5453k = jVar;
    }

    public Executor a() {
        return this.f5448f;
    }

    public j b() {
        return this.f5453k;
    }

    public int c() {
        return this.f5454l;
    }

    public UUID d() {
        return this.f5443a;
    }

    public f e() {
        return this.f5444b;
    }

    public int f() {
        return this.f5447e;
    }

    public a g() {
        return this.f5446d;
    }

    public Set h() {
        return this.f5445c;
    }
}
