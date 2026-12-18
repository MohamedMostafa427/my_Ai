package androidx.room.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f4798e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f4801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f4802d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0063a f4803h = new C0063a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f4808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4810g;

        /* JADX INFO: renamed from: androidx.room.util.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0063a {
            public /* synthetic */ C0063a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0063a() {
            }
        }

        public a(String name, String type, boolean z10, int i10, String str, int i11) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(type, "type");
            this.f4804a = name;
            this.f4805b = type;
            this.f4806c = z10;
            this.f4807d = i10;
            this.f4808e = str;
            this.f4809f = i11;
            this.f4810g = m.a(type);
        }

        public final boolean a() {
            return this.f4807d > 0;
        }

        public boolean equals(Object obj) {
            return p.c(this, obj);
        }

        public int hashCode() {
            return p.h(this);
        }

        public String toString() {
            return p.n(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final o a(z1.b connection, String tableName) {
            kotlin.jvm.internal.k.f(connection, "connection");
            kotlin.jvm.internal.k.f(tableName, "tableName");
            return m.g(connection, tableName);
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f4814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f4815e;

        public c(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
            kotlin.jvm.internal.k.f(referenceTable, "referenceTable");
            kotlin.jvm.internal.k.f(onDelete, "onDelete");
            kotlin.jvm.internal.k.f(onUpdate, "onUpdate");
            kotlin.jvm.internal.k.f(columnNames, "columnNames");
            kotlin.jvm.internal.k.f(referenceColumnNames, "referenceColumnNames");
            this.f4811a = referenceTable;
            this.f4812b = onDelete;
            this.f4813c = onUpdate;
            this.f4814d = columnNames;
            this.f4815e = referenceColumnNames;
        }

        public boolean equals(Object obj) {
            return p.d(this, obj);
        }

        public int hashCode() {
            return p.i(this);
        }

        public String toString() {
            return p.o(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f4816e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f4819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f4820d;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public d(String name, boolean z10, List columns, List orders) {
            kotlin.jvm.internal.k.f(name, "name");
            kotlin.jvm.internal.k.f(columns, "columns");
            kotlin.jvm.internal.k.f(orders, "orders");
            this.f4817a = name;
            this.f4818b = z10;
            this.f4819c = columns;
            this.f4820d = orders;
            if (orders.isEmpty()) {
                int size = columns.size();
                orders = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    orders.add("ASC");
                }
            }
            this.f4820d = orders;
        }

        public boolean equals(Object obj) {
            return p.e(this, obj);
        }

        public int hashCode() {
            return p.j(this);
        }

        public String toString() {
            return p.p(this);
        }
    }

    public o(String name, Map columns, Set foreignKeys, Set set) {
        kotlin.jvm.internal.k.f(name, "name");
        kotlin.jvm.internal.k.f(columns, "columns");
        kotlin.jvm.internal.k.f(foreignKeys, "foreignKeys");
        this.f4799a = name;
        this.f4800b = columns;
        this.f4801c = foreignKeys;
        this.f4802d = set;
    }

    public boolean equals(Object obj) {
        return p.f(this, obj);
    }

    public int hashCode() {
        return p.k(this);
    }

    public String toString() {
        return p.q(this);
    }
}
