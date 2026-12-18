package v4;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17706a;

    private c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f17706a = str;
    }

    public static c b(String str) {
        return new c(str);
    }

    public String a() {
        return this.f17706a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f17706a.equals(((c) obj).f17706a);
        }
        return false;
    }

    public int hashCode() {
        return this.f17706a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f17706a + "\"}";
    }
}
