package y3;

import java.util.Currency;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f18630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Currency f18631c;

    public a(String eventName, double d10, Currency currency) {
        kotlin.jvm.internal.k.f(eventName, "eventName");
        kotlin.jvm.internal.k.f(currency, "currency");
        this.f18629a = eventName;
        this.f18630b = d10;
        this.f18631c = currency;
    }

    public final double a() {
        return this.f18630b;
    }

    public final Currency b() {
        return this.f18631c;
    }

    public final String c() {
        return this.f18629a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.k.a(this.f18629a, aVar.f18629a) && Double.compare(this.f18630b, aVar.f18630b) == 0 && kotlin.jvm.internal.k.a(this.f18631c, aVar.f18631c);
    }

    public int hashCode() {
        return (((this.f18629a.hashCode() * 31) + Double.hashCode(this.f18630b)) * 31) + this.f18631c.hashCode();
    }

    public String toString() {
        return "InAppPurchase(eventName=" + this.f18629a + ", amount=" + this.f18630b + ", currency=" + this.f18631c + ')';
    }
}
