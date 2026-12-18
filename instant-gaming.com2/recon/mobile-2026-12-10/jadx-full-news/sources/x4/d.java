package x4;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class d extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f18225c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f18227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Priority f18228c;

        b() {
        }

        @Override // x4.p.a
        public p a() {
            String str = "";
            if (this.f18226a == null) {
                str = " backendName";
            }
            if (this.f18228c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f18226a, this.f18227b, this.f18228c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // x4.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f18226a = str;
            return this;
        }

        @Override // x4.p.a
        public p.a c(byte[] bArr) {
            this.f18227b = bArr;
            return this;
        }

        @Override // x4.p.a
        public p.a d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f18228c = priority;
            return this;
        }
    }

    @Override // x4.p
    public String b() {
        return this.f18223a;
    }

    @Override // x4.p
    public byte[] c() {
        return this.f18224b;
    }

    @Override // x4.p
    public Priority d() {
        return this.f18225c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f18223a.equals(pVar.b())) {
                if (Arrays.equals(this.f18224b, pVar instanceof d ? ((d) pVar).f18224b : pVar.c()) && this.f18225c.equals(pVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f18223a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18224b)) * 1000003) ^ this.f18225c.hashCode();
    }

    private d(String str, byte[] bArr, Priority priority) {
        this.f18223a = str;
        this.f18224b = bArr;
        this.f18225c = priority;
    }
}
