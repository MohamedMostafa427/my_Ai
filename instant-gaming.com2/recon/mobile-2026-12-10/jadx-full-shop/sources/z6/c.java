package z6;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p6.h;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z6.a f18826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f18827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f18828c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList f18829a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private z6.a f18830b = z6.a.f18823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f18831c = null;

        private boolean c(int i10) {
            ArrayList arrayList = this.f18829a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                if (((C0281c) obj).a() == i10) {
                    return true;
                }
            }
            return false;
        }

        public b a(h hVar, int i10, String str, String str2) {
            ArrayList arrayList = this.f18829a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new C0281c(hVar, i10, str, str2));
            return this;
        }

        public c b() throws GeneralSecurityException {
            if (this.f18829a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f18831c;
            if (num != null && !c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            c cVar = new c(this.f18830b, Collections.unmodifiableList(this.f18829a), this.f18831c);
            this.f18829a = null;
            return cVar;
        }

        public b d(z6.a aVar) {
            if (this.f18829a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f18830b = aVar;
            return this;
        }

        public b e(int i10) {
            if (this.f18829a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f18831c = Integer.valueOf(i10);
            return this;
        }
    }

    /* JADX INFO: renamed from: z6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class C0281c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f18832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f18834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18835d;

        public int a() {
            return this.f18833b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0281c)) {
                return false;
            }
            C0281c c0281c = (C0281c) obj;
            return this.f18832a == c0281c.f18832a && this.f18833b == c0281c.f18833b && this.f18834c.equals(c0281c.f18834c) && this.f18835d.equals(c0281c.f18835d);
        }

        public int hashCode() {
            return Objects.hash(this.f18832a, Integer.valueOf(this.f18833b), this.f18834c, this.f18835d);
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f18832a, Integer.valueOf(this.f18833b), this.f18834c, this.f18835d);
        }

        private C0281c(h hVar, int i10, String str, String str2) {
            this.f18832a = hVar;
            this.f18833b = i10;
            this.f18834c = str;
            this.f18835d = str2;
        }
    }

    public static b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f18826a.equals(cVar.f18826a) && this.f18827b.equals(cVar.f18827b) && Objects.equals(this.f18828c, cVar.f18828c);
    }

    public int hashCode() {
        return Objects.hash(this.f18826a, this.f18827b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f18826a, this.f18827b, this.f18828c);
    }

    private c(z6.a aVar, List list, Integer num) {
        this.f18826a = aVar;
        this.f18827b = list;
        this.f18828c = num;
    }
}
