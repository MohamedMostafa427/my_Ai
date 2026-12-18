package androidx.room;

import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements a2.f, a2.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f4670m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TreeMap f4671n = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4672a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f4673c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f4674e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double[] f4675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String[] f4676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[][] f4677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f4678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4679l;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: androidx.room.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0058a implements a2.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ d0 f4680a;

            C0058a(d0 d0Var) {
                this.f4680a = d0Var;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f4680a.close();
            }

            @Override // a2.e
            public void g(int i10, double d10) {
                this.f4680a.g(i10, d10);
            }

            @Override // a2.e
            public void j(int i10, long j10) {
                this.f4680a.j(i10, j10);
            }

            @Override // a2.e
            public void l(int i10, byte[] value) {
                kotlin.jvm.internal.j.f(value, "value");
                this.f4680a.l(i10, value);
            }

            @Override // a2.e
            public void m(int i10) {
                this.f4680a.m(i10);
            }

            @Override // a2.e
            public void w(int i10, String value) {
                kotlin.jvm.internal.j.f(value, "value");
                this.f4680a.w(i10, value);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final d0 a(String query, int i10) {
            kotlin.jvm.internal.j.f(query, "query");
            TreeMap treeMap = d0.f4671n;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    z7.m mVar = z7.m.f18844a;
                    d0 d0Var = new d0(i10, null);
                    d0Var.k(query, i10);
                    return d0Var;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                d0 d0Var2 = (d0) entryCeilingEntry.getValue();
                d0Var2.k(query, i10);
                kotlin.jvm.internal.j.c(d0Var2);
                return d0Var2;
            }
        }

        public final d0 b(a2.f supportSQLiteQuery) {
            kotlin.jvm.internal.j.f(supportSQLiteQuery, "supportSQLiteQuery");
            d0 d0VarA = a(supportSQLiteQuery.d(), supportSQLiteQuery.a());
            supportSQLiteQuery.b(new C0058a(d0VarA));
            return d0VarA;
        }

        private a() {
        }
    }

    public /* synthetic */ d0(int i10, kotlin.jvm.internal.f fVar) {
        this(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z7.m o(d0 d0Var, z1.d it) {
        kotlin.jvm.internal.j.f(it, "it");
        d0Var.f(it);
        return z7.m.f18844a;
    }

    @Override // a2.f
    public int a() {
        return this.f4679l;
    }

    @Override // a2.f
    public void b(a2.e statement) {
        kotlin.jvm.internal.j.f(statement, "statement");
        int iA = a();
        if (1 > iA) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.f4678k[i10];
            if (i11 == 1) {
                statement.m(i10);
            } else if (i11 == 2) {
                statement.j(i10, this.f4674e[i10]);
            } else if (i11 == 3) {
                statement.g(i10, this.f4675h[i10]);
            } else if (i11 == 4) {
                String str = this.f4676i[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.w(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f4677j[i10];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.l(i10, bArr);
            }
            if (i10 == iA) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // a2.f
    public String d() {
        String str = this.f4673c;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void f(z1.d statement) {
        kotlin.jvm.internal.j.f(statement, "statement");
        int iA = a();
        if (1 > iA) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.f4678k[i10];
            if (i11 == 1) {
                statement.m(i10);
            } else if (i11 == 2) {
                statement.j(i10, this.f4674e[i10]);
            } else if (i11 == 3) {
                statement.g(i10, this.f4675h[i10]);
            } else if (i11 == 4) {
                String str = this.f4676i[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.L(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f4677j[i10];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.l(i10, bArr);
            }
            if (i10 == iA) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // a2.e
    public void g(int i10, double d10) {
        this.f4678k[i10] = 3;
        this.f4675h[i10] = d10;
    }

    @Override // a2.e
    public void j(int i10, long j10) {
        this.f4678k[i10] = 2;
        this.f4674e[i10] = j10;
    }

    public final void k(String query, int i10) {
        kotlin.jvm.internal.j.f(query, "query");
        this.f4673c = query;
        this.f4679l = i10;
    }

    @Override // a2.e
    public void l(int i10, byte[] value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.f4678k[i10] = 5;
        this.f4677j[i10] = value;
    }

    @Override // a2.e
    public void m(int i10) {
        this.f4678k[i10] = 1;
    }

    public final b0 n() {
        return new b0(d(), new m8.l() { // from class: androidx.room.c0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return d0.o(this.f4601a, (z1.d) obj);
            }
        });
    }

    @Override // a2.e
    public void w(int i10, String value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.f4678k[i10] = 4;
        this.f4676i[i10] = value;
    }

    private d0(int i10) {
        this.f4672a = i10;
        int i11 = i10 + 1;
        this.f4678k = new int[i11];
        this.f4674e = new long[i11];
        this.f4675h = new double[i11];
        this.f4676i = new String[i11];
        this.f4677j = new byte[i11][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
