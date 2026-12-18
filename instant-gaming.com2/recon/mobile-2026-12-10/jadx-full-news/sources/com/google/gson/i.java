package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.s;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f12235a;

    public i(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f12235a = bool;
    }

    private static boolean w(i iVar) {
        Object obj = iVar.f12235a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f12235a == null) {
            return iVar.f12235a == null;
        }
        if (w(this) && w(iVar)) {
            if ((this.f12235a instanceof BigInteger) || (iVar.f12235a instanceof BigInteger)) {
                return m().equals(iVar.m());
            }
            return t().longValue() == iVar.t().longValue();
        }
        Object obj2 = this.f12235a;
        if (obj2 instanceof Number) {
            Object obj3 = iVar.f12235a;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return l().compareTo(iVar.l()) == 0;
                }
                double dQ = q();
                double dQ2 = iVar.q();
                return dQ == dQ2 || (Double.isNaN(dQ) && Double.isNaN(dQ2));
            }
        }
        return obj2.equals(iVar.f12235a);
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f12235a == null) {
            return 31;
        }
        if (w(this)) {
            jDoubleToLongBits = t().longValue();
        } else {
            Object obj = this.f12235a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(t().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public BigDecimal l() {
        Object obj = this.f12235a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : s.b(u());
    }

    public BigInteger m() {
        Object obj = this.f12235a;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return w(this) ? BigInteger.valueOf(t().longValue()) : s.c(u());
    }

    public boolean p() {
        return v() ? ((Boolean) this.f12235a).booleanValue() : Boolean.parseBoolean(u());
    }

    public double q() {
        return x() ? t().doubleValue() : Double.parseDouble(u());
    }

    public int r() {
        return x() ? t().intValue() : Integer.parseInt(u());
    }

    public long s() {
        return x() ? t().longValue() : Long.parseLong(u());
    }

    public Number t() {
        Object obj = this.f12235a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new LazilyParsedNumber((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public String u() {
        Object obj = this.f12235a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (x()) {
            return t().toString();
        }
        if (v()) {
            return ((Boolean) this.f12235a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f12235a.getClass());
    }

    public boolean v() {
        return this.f12235a instanceof Boolean;
    }

    public boolean x() {
        return this.f12235a instanceof Number;
    }

    public boolean y() {
        return this.f12235a instanceof String;
    }

    public i(Number number) {
        Objects.requireNonNull(number);
        this.f12235a = number;
    }

    public i(String str) {
        Objects.requireNonNull(str);
        this.f12235a = str;
    }
}
