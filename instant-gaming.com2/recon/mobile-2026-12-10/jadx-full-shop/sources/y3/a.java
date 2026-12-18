package y3;

import java.util.Currency;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f18646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Currency f18647c;

    public a(String eventName, double d10, Currency currency) {
        kotlin.jvm.internal.j.f(eventName, "eventName");
        kotlin.jvm.internal.j.f(currency, "currency");
        this.f18645a = eventName;
        this.f18646b = d10;
        this.f18647c = currency;
    }

    public final double a() {
        return this.f18646b;
    }

    public final Currency b() {
        return this.f18647c;
    }

    public final String c() {
        return this.f18645a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.j.a(this.f18645a, aVar.f18645a) && Double.compare(this.f18646b, aVar.f18646b) == 0 && kotlin.jvm.internal.j.a(this.f18647c, aVar.f18647c);
    }

    public int hashCode() {
        return (((this.f18645a.hashCode() * 31) + Double.hashCode(this.f18646b)) * 31) + this.f18647c.hashCode();
    }

    public String toString() {
        return "InAppPurchase(eventName=" + this.f18645a + ", amount=" + this.f18646b + ", currency=" + this.f18647c + ')';
    }
}
