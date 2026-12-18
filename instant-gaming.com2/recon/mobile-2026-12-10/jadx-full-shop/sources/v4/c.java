package v4;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17721a;

    private c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f17721a = str;
    }

    public static c b(String str) {
        return new c(str);
    }

    public String a() {
        return this.f17721a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f17721a.equals(((c) obj).f17721a);
        }
        return false;
    }

    public int hashCode() {
        return this.f17721a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f17721a + "\"}";
    }
}
