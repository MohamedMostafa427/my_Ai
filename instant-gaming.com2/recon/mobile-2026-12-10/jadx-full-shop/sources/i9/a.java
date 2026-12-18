package i9;

import j9.k;
import j9.q;
import j9.r;
import j9.t;
import j9.v;
import j9.w;
import kotlin.jvm.internal.j;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0183a f13812d = new C0183a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f13813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k9.b f13814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f13815c;

    /* JADX INFO: renamed from: i9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0183a extends a {
        public /* synthetic */ C0183a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private C0183a() {
            super(new c(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), k9.c.a(), null);
        }
    }

    public /* synthetic */ a(c cVar, k9.b bVar, kotlin.jvm.internal.f fVar) {
        this(cVar, bVar);
    }

    public final Object a(d9.a deserializer, String string) {
        j.f(deserializer, "deserializer");
        j.f(string, "string");
        v vVarA = w.a(this, string);
        Object objQ = new t(this, WriteMode.OBJ, vVarA, deserializer.getDescriptor(), null).q(deserializer);
        vVarA.t();
        return objQ;
    }

    public final String b(d9.c serializer, Object obj) {
        j.f(serializer, "serializer");
        r rVar = new r();
        try {
            q.a(this, rVar, serializer, obj);
            return rVar.toString();
        } finally {
            rVar.g();
        }
    }

    public final c c() {
        return this.f13813a;
    }

    public k9.b d() {
        return this.f13814b;
    }

    public final k e() {
        return this.f13815c;
    }

    private a(c cVar, k9.b bVar) {
        this.f13813a = cVar;
        this.f13814b = bVar;
        this.f13815c = new k();
    }
}
