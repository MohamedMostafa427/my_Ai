package u8;

import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r8.f f17686b;

    public b(String value, r8.f range) {
        j.f(value, "value");
        j.f(range, "range");
        this.f17685a = value;
        this.f17686b = range;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.a(this.f17685a, bVar.f17685a) && j.a(this.f17686b, bVar.f17686b);
    }

    public int hashCode() {
        return (this.f17685a.hashCode() * 31) + this.f17686b.hashCode();
    }

    public String toString() {
        return "MatchGroup(value=" + this.f17685a + ", range=" + this.f17686b + ')';
    }
}
