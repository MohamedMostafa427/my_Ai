package z6;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p6.h;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z6.a f18810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f18811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f18812c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList f18813a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private z6.a f18814b = z6.a.f18807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f18815c = null;

        private boolean c(int i10) {
            ArrayList arrayList = this.f18813a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                if (((C0280c) obj).a() == i10) {
                    return true;
                }
            }
            return false;
        }

        public b a(h hVar, int i10, String str, String str2) {
            ArrayList arrayList = this.f18813a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new C0280c(hVar, i10, str, str2));
            return this;
        }

        public c b() throws GeneralSecurityException {
            if (this.f18813a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f18815c;
            if (num != null && !c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            c cVar = new c(this.f18814b, Collections.unmodifiableList(this.f18813a), this.f18815c);
            this.f18813a = null;
            return cVar;
        }

        public b d(z6.a aVar) {
            if (this.f18813a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f18814b = aVar;
            return this;
        }

        public b e(int i10) {
            if (this.f18813a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f18815c = Integer.valueOf(i10);
            return this;
        }
    }

    /* JADX INFO: renamed from: z6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0280c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f18816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f18818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18819d;

        public int a() {
            return this.f18817b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0280c)) {
                return false;
            }
            C0280c c0280c = (C0280c) obj;
            return this.f18816a == c0280c.f18816a && this.f18817b == c0280c.f18817b && this.f18818c.equals(c0280c.f18818c) && this.f18819d.equals(c0280c.f18819d);
        }

        public int hashCode() {
            return Objects.hash(this.f18816a, Integer.valueOf(this.f18817b), this.f18818c, this.f18819d);
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f18816a, Integer.valueOf(this.f18817b), this.f18818c, this.f18819d);
        }

        private C0280c(h hVar, int i10, String str, String str2) {
            this.f18816a = hVar;
            this.f18817b = i10;
            this.f18818c = str;
            this.f18819d = str2;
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
        return this.f18810a.equals(cVar.f18810a) && this.f18811b.equals(cVar.f18811b) && Objects.equals(this.f18812c, cVar.f18812c);
    }

    public int hashCode() {
        return Objects.hash(this.f18810a, this.f18811b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f18810a, this.f18811b, this.f18812c);
    }

    private c(z6.a aVar, List list, Integer num) {
        this.f18810a = aVar;
        this.f18811b = list;
        this.f18812c = num;
    }
}
