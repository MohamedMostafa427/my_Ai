package i9;

import j9.k;
import j9.q;
import j9.r;
import j9.t;
import j9.v;
import j9.w;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0182a f13795d = new C0182a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f13796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k9.b f13797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f13798c;

    /* JADX INFO: renamed from: i9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0182a extends a {
        public /* synthetic */ C0182a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0182a() {
            super(new c(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), k9.c.a(), null);
        }
    }

    public /* synthetic */ a(c cVar, k9.b bVar, kotlin.jvm.internal.f fVar) {
        this(cVar, bVar);
    }

    public final Object a(d9.a deserializer, String string) {
        kotlin.jvm.internal.k.f(deserializer, "deserializer");
        kotlin.jvm.internal.k.f(string, "string");
        v vVarA = w.a(this, string);
        Object objQ = new t(this, WriteMode.OBJ, vVarA, deserializer.getDescriptor(), null).q(deserializer);
        vVarA.t();
        return objQ;
    }

    public final String b(d9.c serializer, Object obj) {
        kotlin.jvm.internal.k.f(serializer, "serializer");
        r rVar = new r();
        try {
            q.a(this, rVar, serializer, obj);
            return rVar.toString();
        } finally {
            rVar.g();
        }
    }

    public final c c() {
        return this.f13796a;
    }

    public k9.b d() {
        return this.f13797b;
    }

    public final k e() {
        return this.f13798c;
    }

    private a(c cVar, k9.b bVar) {
        this.f13796a = cVar;
        this.f13797b = bVar;
        this.f13798c = new k();
    }
}
