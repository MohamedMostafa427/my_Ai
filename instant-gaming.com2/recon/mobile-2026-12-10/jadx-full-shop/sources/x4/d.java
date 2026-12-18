package x4;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class d extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f18240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Priority f18241c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f18242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f18243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Priority f18244c;

        b() {
        }

        @Override // x4.p.a
        public p a() {
            String str = "";
            if (this.f18242a == null) {
                str = " backendName";
            }
            if (this.f18244c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f18242a, this.f18243b, this.f18244c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // x4.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f18242a = str;
            return this;
        }

        @Override // x4.p.a
        public p.a c(byte[] bArr) {
            this.f18243b = bArr;
            return this;
        }

        @Override // x4.p.a
        public p.a d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f18244c = priority;
            return this;
        }
    }

    @Override // x4.p
    public String b() {
        return this.f18239a;
    }

    @Override // x4.p
    public byte[] c() {
        return this.f18240b;
    }

    @Override // x4.p
    public Priority d() {
        return this.f18241c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f18239a.equals(pVar.b())) {
                if (Arrays.equals(this.f18240b, pVar instanceof d ? ((d) pVar).f18240b : pVar.c()) && this.f18241c.equals(pVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f18239a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18240b)) * 1000003) ^ this.f18241c.hashCode();
    }

    private d(String str, byte[] bArr, Priority priority) {
        this.f18239a = str;
        this.f18240b = bArr;
        this.f18241c = priority;
    }
}
