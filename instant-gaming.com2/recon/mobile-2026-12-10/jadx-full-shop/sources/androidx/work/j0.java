package androidx.work;

import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f5878d = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f5879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2.m0 f5880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f5881c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f5882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private UUID f5884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n2.m0 f5885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f5886e;

        public a(Class workerClass) {
            kotlin.jvm.internal.j.f(workerClass, "workerClass");
            this.f5882a = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.j.e(uuidRandomUUID, "randomUUID(...)");
            this.f5884c = uuidRandomUUID;
            String string = this.f5884c.toString();
            kotlin.jvm.internal.j.e(string, "toString(...)");
            String name = workerClass.getName();
            kotlin.jvm.internal.j.e(name, "getName(...)");
            this.f5885d = new n2.m0(string, name);
            String name2 = workerClass.getName();
            kotlin.jvm.internal.j.e(name2, "getName(...)");
            this.f5886e = kotlin.collections.c0.g(name2);
        }

        public final j0 a() {
            j0 j0VarB = b();
            d dVar = this.f5885d.f15732j;
            boolean z10 = dVar.g() || dVar.h() || dVar.i() || dVar.j();
            n2.m0 m0Var = this.f5885d;
            if (m0Var.f15739q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (m0Var.f15729g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            String strL = m0Var.l();
            if (strL == null) {
                n2.m0 m0Var2 = this.f5885d;
                m0Var2.r(j0.f5878d.b(m0Var2.f15725c));
            } else if (strL.length() > 127) {
                this.f5885d.r(kotlin.text.f.Q0(strL, 127));
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.j.e(uuidRandomUUID, "randomUUID(...)");
            i(uuidRandomUUID);
            return j0VarB;
        }

        public abstract j0 b();

        public final boolean c() {
            return this.f5883b;
        }

        public final UUID d() {
            return this.f5884c;
        }

        public final Set e() {
            return this.f5886e;
        }

        public abstract a f();

        public final n2.m0 g() {
            return this.f5885d;
        }

        public a h(OutOfQuotaPolicy policy) {
            kotlin.jvm.internal.j.f(policy, "policy");
            n2.m0 m0Var = this.f5885d;
            m0Var.f15739q = true;
            m0Var.f15740r = policy;
            return f();
        }

        public final a i(UUID id) {
            kotlin.jvm.internal.j.f(id, "id");
            this.f5884c = id;
            String string = id.toString();
            kotlin.jvm.internal.j.e(string, "toString(...)");
            this.f5885d = new n2.m0(string, this.f5885d);
            return f();
        }

        public final a j(f inputData) {
            kotlin.jvm.internal.j.f(inputData, "inputData");
            this.f5885d.f15727e = inputData;
            return f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            List listB0 = kotlin.text.f.B0(str, new String[]{"."}, false, 0, 6, null);
            String str2 = listB0.size() == 1 ? (String) listB0.get(0) : (String) kotlin.collections.k.W(listB0);
            return str2.length() <= 127 ? str2 : kotlin.text.f.Q0(str2, 127);
        }

        private b() {
        }
    }

    public j0(UUID id, n2.m0 workSpec, Set tags) {
        kotlin.jvm.internal.j.f(id, "id");
        kotlin.jvm.internal.j.f(workSpec, "workSpec");
        kotlin.jvm.internal.j.f(tags, "tags");
        this.f5879a = id;
        this.f5880b = workSpec;
        this.f5881c = tags;
    }

    public UUID a() {
        return this.f5879a;
    }

    public final String b() {
        String string = a().toString();
        kotlin.jvm.internal.j.e(string, "toString(...)");
        return string;
    }

    public final Set c() {
        return this.f5881c;
    }

    public final n2.m0 d() {
        return this.f5880b;
    }
}
