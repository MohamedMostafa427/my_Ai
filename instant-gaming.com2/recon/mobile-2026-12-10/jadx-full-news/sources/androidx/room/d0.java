package androidx.room;

import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements a2.f, a2.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f4675m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TreeMap f4676n = new TreeMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4677a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f4678c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f4679e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double[] f4680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String[] f4681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[][] f4682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f4683k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4684l;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: androidx.room.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0058a implements a2.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ d0 f4685a;

            C0058a(d0 d0Var) {
                this.f4685a = d0Var;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f4685a.close();
            }

            @Override // a2.e
            public void g(int i10, double d10) {
                this.f4685a.g(i10, d10);
            }

            @Override // a2.e
            public void j(int i10, long j10) {
                this.f4685a.j(i10, j10);
            }

            @Override // a2.e
            public void l(int i10, byte[] value) {
                kotlin.jvm.internal.k.f(value, "value");
                this.f4685a.l(i10, value);
            }

            @Override // a2.e
            public void m(int i10) {
                this.f4685a.m(i10);
            }

            @Override // a2.e
            public void w(int i10, String value) {
                kotlin.jvm.internal.k.f(value, "value");
                this.f4685a.w(i10, value);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final d0 a(String query, int i10) {
            kotlin.jvm.internal.k.f(query, "query");
            TreeMap treeMap = d0.f4676n;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    z7.m mVar = z7.m.f18828a;
                    d0 d0Var = new d0(i10, null);
                    d0Var.k(query, i10);
                    return d0Var;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                d0 d0Var2 = (d0) entryCeilingEntry.getValue();
                d0Var2.k(query, i10);
                kotlin.jvm.internal.k.c(d0Var2);
                return d0Var2;
            }
        }

        public final d0 b(a2.f supportSQLiteQuery) {
            kotlin.jvm.internal.k.f(supportSQLiteQuery, "supportSQLiteQuery");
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
        kotlin.jvm.internal.k.f(it, "it");
        d0Var.f(it);
        return z7.m.f18828a;
    }

    @Override // a2.f
    public int a() {
        return this.f4684l;
    }

    @Override // a2.f
    public void b(a2.e statement) {
        kotlin.jvm.internal.k.f(statement, "statement");
        int iA = a();
        if (1 > iA) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.f4683k[i10];
            if (i11 == 1) {
                statement.m(i10);
            } else if (i11 == 2) {
                statement.j(i10, this.f4679e[i10]);
            } else if (i11 == 3) {
                statement.g(i10, this.f4680h[i10]);
            } else if (i11 == 4) {
                String str = this.f4681i[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.w(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f4682j[i10];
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
        String str = this.f4678c;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void f(z1.d statement) {
        kotlin.jvm.internal.k.f(statement, "statement");
        int iA = a();
        if (1 > iA) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.f4683k[i10];
            if (i11 == 1) {
                statement.m(i10);
            } else if (i11 == 2) {
                statement.j(i10, this.f4679e[i10]);
            } else if (i11 == 3) {
                statement.g(i10, this.f4680h[i10]);
            } else if (i11 == 4) {
                String str = this.f4681i[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.L(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f4682j[i10];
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
        this.f4683k[i10] = 3;
        this.f4680h[i10] = d10;
    }

    @Override // a2.e
    public void j(int i10, long j10) {
        this.f4683k[i10] = 2;
        this.f4679e[i10] = j10;
    }

    public final void k(String query, int i10) {
        kotlin.jvm.internal.k.f(query, "query");
        this.f4678c = query;
        this.f4684l = i10;
    }

    @Override // a2.e
    public void l(int i10, byte[] value) {
        kotlin.jvm.internal.k.f(value, "value");
        this.f4683k[i10] = 5;
        this.f4682j[i10] = value;
    }

    @Override // a2.e
    public void m(int i10) {
        this.f4683k[i10] = 1;
    }

    public final b0 n() {
        return new b0(d(), new m8.l() { // from class: androidx.room.c0
            @Override // m8.l
            public final Object invoke(Object obj) {
                return d0.o(this.f4606a, (z1.d) obj);
            }
        });
    }

    @Override // a2.e
    public void w(int i10, String value) {
        kotlin.jvm.internal.k.f(value, "value");
        this.f4683k[i10] = 4;
        this.f4681i[i10] = value;
    }

    private d0(int i10) {
        this.f4677a = i10;
        int i11 = i10 + 1;
        this.f4683k = new int[i11];
        this.f4679e = new long[i11];
        this.f4680h = new double[i11];
        this.f4681i = new String[i11];
        this.f4682j = new byte[i11][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
