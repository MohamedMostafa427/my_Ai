package androidx.work;

import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f5883d = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f5884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2.m0 f5885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f5886c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f5887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private UUID f5889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n2.m0 f5890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f5891e;

        public a(Class workerClass) {
            kotlin.jvm.internal.k.f(workerClass, "workerClass");
            this.f5887a = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.k.e(uuidRandomUUID, "randomUUID(...)");
            this.f5889c = uuidRandomUUID;
            String string = this.f5889c.toString();
            kotlin.jvm.internal.k.e(string, "toString(...)");
            String name = workerClass.getName();
            kotlin.jvm.internal.k.e(name, "getName(...)");
            this.f5890d = new n2.m0(string, name);
            String name2 = workerClass.getName();
            kotlin.jvm.internal.k.e(name2, "getName(...)");
            this.f5891e = kotlin.collections.c0.g(name2);
        }

        public final j0 a() {
            j0 j0VarB = b();
            d dVar = this.f5890d.f15716j;
            boolean z10 = dVar.g() || dVar.h() || dVar.i() || dVar.j();
            n2.m0 m0Var = this.f5890d;
            if (m0Var.f15723q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (m0Var.f15713g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            String strL = m0Var.l();
            if (strL == null) {
                n2.m0 m0Var2 = this.f5890d;
                m0Var2.r(j0.f5883d.b(m0Var2.f15709c));
            } else if (strL.length() > 127) {
                this.f5890d.r(kotlin.text.f.Q0(strL, 127));
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.k.e(uuidRandomUUID, "randomUUID(...)");
            i(uuidRandomUUID);
            return j0VarB;
        }

        public abstract j0 b();

        public final boolean c() {
            return this.f5888b;
        }

        public final UUID d() {
            return this.f5889c;
        }

        public final Set e() {
            return this.f5891e;
        }

        public abstract a f();

        public final n2.m0 g() {
            return this.f5890d;
        }

        public a h(OutOfQuotaPolicy policy) {
            kotlin.jvm.internal.k.f(policy, "policy");
            n2.m0 m0Var = this.f5890d;
            m0Var.f15723q = true;
            m0Var.f15724r = policy;
            return f();
        }

        public final a i(UUID id) {
            kotlin.jvm.internal.k.f(id, "id");
            this.f5889c = id;
            String string = id.toString();
            kotlin.jvm.internal.k.e(string, "toString(...)");
            this.f5890d = new n2.m0(string, this.f5890d);
            return f();
        }

        public final a j(f inputData) {
            kotlin.jvm.internal.k.f(inputData, "inputData");
            this.f5890d.f15711e = inputData;
            return f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
        kotlin.jvm.internal.k.f(id, "id");
        kotlin.jvm.internal.k.f(workSpec, "workSpec");
        kotlin.jvm.internal.k.f(tags, "tags");
        this.f5884a = id;
        this.f5885b = workSpec;
        this.f5886c = tags;
    }

    public UUID a() {
        return this.f5884a;
    }

    public final String b() {
        String string = a().toString();
        kotlin.jvm.internal.k.e(string, "toString(...)");
        return string;
    }

    public final Set c() {
        return this.f5886c;
    }

    public final n2.m0 d() {
        return this.f5885b;
    }
}
