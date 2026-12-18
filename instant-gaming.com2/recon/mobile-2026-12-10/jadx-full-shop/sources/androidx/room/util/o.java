package androidx.room.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f4793e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f4796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f4797d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0063a f4798h = new C0063a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f4803e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4804f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4805g;

        /* JADX INFO: renamed from: androidx.room.util.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0063a {
            public /* synthetic */ C0063a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0063a() {
            }
        }

        public a(String name, String type, boolean z10, int i10, String str, int i11) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(type, "type");
            this.f4799a = name;
            this.f4800b = type;
            this.f4801c = z10;
            this.f4802d = i10;
            this.f4803e = str;
            this.f4804f = i11;
            this.f4805g = m.a(type);
        }

        public final boolean a() {
            return this.f4802d > 0;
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final o a(z1.b connection, String tableName) {
            kotlin.jvm.internal.j.f(connection, "connection");
            kotlin.jvm.internal.j.f(tableName, "tableName");
            return m.g(connection, tableName);
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f4809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f4810e;

        public c(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
            kotlin.jvm.internal.j.f(referenceTable, "referenceTable");
            kotlin.jvm.internal.j.f(onDelete, "onDelete");
            kotlin.jvm.internal.j.f(onUpdate, "onUpdate");
            kotlin.jvm.internal.j.f(columnNames, "columnNames");
            kotlin.jvm.internal.j.f(referenceColumnNames, "referenceColumnNames");
            this.f4806a = referenceTable;
            this.f4807b = onDelete;
            this.f4808c = onUpdate;
            this.f4809d = columnNames;
            this.f4810e = referenceColumnNames;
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f4811e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f4814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f4815d;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(columns, "columns");
            kotlin.jvm.internal.j.f(orders, "orders");
            this.f4812a = name;
            this.f4813b = z10;
            this.f4814c = columns;
            this.f4815d = orders;
            if (orders.isEmpty()) {
                int size = columns.size();
                orders = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    orders.add("ASC");
                }
            }
            this.f4815d = orders;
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
        kotlin.jvm.internal.j.f(name, "name");
        kotlin.jvm.internal.j.f(columns, "columns");
        kotlin.jvm.internal.j.f(foreignKeys, "foreignKeys");
        this.f4794a = name;
        this.f4795b = columns;
        this.f4796c = foreignKeys;
        this.f4797d = set;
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
