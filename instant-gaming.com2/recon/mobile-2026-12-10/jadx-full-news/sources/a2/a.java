package a2;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0005a f104e = new C0005a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f105a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f106c;

    /* JADX INFO: renamed from: a2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0005a {
        public /* synthetic */ C0005a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final void a(e eVar, int i10, Object obj) {
            if (obj == null) {
                eVar.m(i10);
                return;
            }
            if (obj instanceof byte[]) {
                eVar.l(i10, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                eVar.g(i10, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                eVar.g(i10, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                eVar.j(i10, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                eVar.j(i10, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                eVar.j(i10, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                eVar.j(i10, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                eVar.w(i10, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                eVar.j(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        public final void b(e statement, Object[] objArr) {
            k.f(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                a(statement, i10, obj);
            }
        }

        private C0005a() {
        }
    }

    public a(String query, Object[] objArr) {
        k.f(query, "query");
        this.f105a = query;
        this.f106c = objArr;
    }

    @Override // a2.f
    public int a() {
        Object[] objArr = this.f106c;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    @Override // a2.f
    public void b(e statement) {
        k.f(statement, "statement");
        f104e.b(statement, this.f106c);
    }

    @Override // a2.f
    public String d() {
        return this.f105a;
    }
}
