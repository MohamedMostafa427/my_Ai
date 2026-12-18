package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public static final com.google.gson.l A;
    public static final com.google.gson.k B;
    public static final com.google.gson.k C;
    public static final com.google.gson.l D;
    public static final com.google.gson.k E;
    public static final com.google.gson.l F;
    public static final com.google.gson.k G;
    public static final com.google.gson.l H;
    public static final com.google.gson.l I;
    public static final com.google.gson.k J;
    public static final com.google.gson.l K;
    public static final com.google.gson.k L;
    public static final com.google.gson.l M;
    public static final com.google.gson.k N;
    public static final com.google.gson.l O;
    public static final com.google.gson.k P;
    public static final com.google.gson.l Q;
    public static final com.google.gson.k R;
    public static final com.google.gson.l S;
    public static final com.google.gson.k T;
    public static final com.google.gson.l U;
    public static final com.google.gson.k V;
    public static final com.google.gson.l W;
    public static final com.google.gson.k X;
    public static final com.google.gson.l Y;
    public static final com.google.gson.k Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.k f12349a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final com.google.gson.l f12350a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.l f12351b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final com.google.gson.k f12352b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.k f12353c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final com.google.gson.l f12354c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.l f12355d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final com.google.gson.l f12356d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.k f12357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.k f12358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.l f12359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.k f12360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.gson.l f12361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.gson.k f12362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.gson.l f12363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.gson.k f12364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.gson.l f12365m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.gson.k f12366n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.gson.l f12367o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.k f12368p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.gson.l f12369q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.gson.k f12370r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.l f12371s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.gson.k f12372t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.gson.k f12373u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.gson.k f12374v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.gson.k f12375w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.gson.k f12376x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.gson.k f12377y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.gson.k f12378z;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends com.google.gson.k {
        a() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(j7.a aVar) {
            return new AtomicBoolean(aVar.V());
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, AtomicBoolean atomicBoolean) throws IOException {
            bVar.G0(atomicBoolean.get());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a0 extends com.google.gson.k {
        a0() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(j7.a aVar) throws IOException {
            JsonToken jsonTokenW0 = aVar.w0();
            if (jsonTokenW0 != JsonToken.NULL) {
                return jsonTokenW0 == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.s0())) : Boolean.valueOf(aVar.V());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Boolean bool) throws IOException {
            bVar.w0(bool);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b extends com.google.gson.k {
        b() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(j7.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.b();
            while (aVar.E()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.c0()));
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException(e10);
                }
            }
            aVar.n();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            bVar.e();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                bVar.u0(atomicIntegerArray.get(i10));
            }
            bVar.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b0 extends com.google.gson.k {
        b0() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return Boolean.valueOf(aVar.s0());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Boolean bool) throws IOException {
            bVar.z0(bool == null ? "null" : bool.toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12379a;

        c(com.google.gson.k kVar) {
            this.f12379a = kVar;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(j7.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.b();
            while (aVar.E()) {
                arrayList.add(Long.valueOf(((Number) this.f12379a.b(aVar)).longValue()));
            }
            aVar.n();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, AtomicLongArray atomicLongArray) throws IOException {
            bVar.e();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f12379a.d(bVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            bVar.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c0 extends com.google.gson.k {
        c0() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            try {
                int iC0 = aVar.c0();
                if (iC0 <= 255 && iC0 >= -128) {
                    return Byte.valueOf((byte) iC0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iC0 + " to byte; at path " + aVar.y());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.J();
            } else {
                bVar.u0(number.byteValue());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d extends com.google.gson.k {
        d() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            try {
                return Long.valueOf(aVar.d0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.J();
            } else {
                bVar.u0(number.longValue());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d0 extends com.google.gson.k {
        d0() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            try {
                int iC0 = aVar.c0();
                if (iC0 <= 65535 && iC0 >= -32768) {
                    return Short.valueOf((short) iC0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iC0 + " to short; at path " + aVar.y());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.J();
            } else {
                bVar.u0(number.shortValue());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e extends com.google.gson.k {
        e() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return Long.valueOf(aVar.d0());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.J();
            } else {
                bVar.z0(number.toString());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class e0 extends com.google.gson.k {
        e0() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.c0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.J();
            } else {
                bVar.u0(number.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f extends com.google.gson.k {
        f() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            String strS0 = aVar.s0();
            if (strS0.length() == 1) {
                return Character.valueOf(strS0.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strS0 + "; at " + aVar.y());
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Character ch) throws IOException {
            bVar.z0(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class f0 extends com.google.gson.k {
        f0() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(j7.a aVar) {
            try {
                return new AtomicInteger(aVar.c0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, AtomicInteger atomicInteger) throws IOException {
            bVar.u0(atomicInteger.get());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class g extends com.google.gson.k {
        g() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(j7.a aVar) throws IOException {
            JsonToken jsonTokenW0 = aVar.w0();
            if (jsonTokenW0 != JsonToken.NULL) {
                return jsonTokenW0 == JsonToken.BOOLEAN ? Boolean.toString(aVar.V()) : aVar.s0();
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, String str) throws IOException {
            bVar.z0(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class g0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12380a;

        g0(com.google.gson.k kVar) {
            this.f12380a = kVar;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(j7.a aVar) {
            return new AtomicLong(((Number) this.f12380a.b(aVar)).longValue());
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, AtomicLong atomicLong) {
            this.f12380a.d(bVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class h extends com.google.gson.k {
        h() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            String strS0 = aVar.s0();
            try {
                return com.google.gson.internal.s.b(strS0);
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strS0 + "' as BigDecimal; at path " + aVar.y(), e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, BigDecimal bigDecimal) throws IOException {
            bVar.y0(bigDecimal);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class h0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f12381a;

        h0(boolean z10) {
            this.f12381a = z10;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return Double.valueOf(aVar.Z());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.J();
                return;
            }
            double dDoubleValue = number.doubleValue();
            if (this.f12381a) {
                p.e(dDoubleValue);
            }
            bVar.s0(dDoubleValue);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class i extends com.google.gson.k {
        i() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            String strS0 = aVar.s0();
            try {
                return com.google.gson.internal.s.c(strS0);
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strS0 + "' as BigInteger; at path " + aVar.y(), e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, BigInteger bigInteger) throws IOException {
            bVar.y0(bigInteger);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    interface i0 {
        com.google.gson.l get();
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class j extends com.google.gson.k {
        j() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public LazilyParsedNumber b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return new LazilyParsedNumber(aVar.s0());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, LazilyParsedNumber lazilyParsedNumber) throws IOException {
            bVar.y0(lazilyParsedNumber);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class j0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f12382a;

        j0(boolean z10) {
            this.f12382a = z10;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return Float.valueOf((float) aVar.Z());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.J();
                return;
            }
            float fFloatValue = number.floatValue();
            if (this.f12382a) {
                p.e(fFloatValue);
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            bVar.y0(number);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class k extends com.google.gson.k {
        k() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(j7.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?\nSee " + com.google.gson.internal.y.a("java-lang-class-unsupported"));
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?\nSee " + com.google.gson.internal.y.a("java-lang-class-unsupported"));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static abstract class k0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f12383a;

        k0(String... strArr) {
            this.f12383a = Arrays.asList(strArr);
        }

        @Override // com.google.gson.k
        public Object b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            aVar.d();
            long[] jArr = new long[this.f12383a.size()];
            while (aVar.w0() != JsonToken.END_OBJECT) {
                int iIndexOf = this.f12383a.indexOf(aVar.f0());
                if (iIndexOf >= 0) {
                    jArr[iIndexOf] = aVar.d0();
                } else {
                    aVar.N0();
                }
            }
            aVar.o();
            return e(jArr);
        }

        @Override // com.google.gson.k
        public void d(j7.b bVar, Object obj) throws IOException {
            if (obj == null) {
                bVar.J();
                return;
            }
            bVar.f();
            long[] jArrF = f(obj);
            for (int i10 = 0; i10 < this.f12383a.size(); i10++) {
                bVar.E((String) this.f12383a.get(i10));
                bVar.u0(jArrF[i10]);
            }
            bVar.o();
        }

        abstract Object e(long[] jArr);

        abstract long[] f(Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class l extends com.google.gson.k {
        l() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return new StringBuilder(aVar.s0());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, StringBuilder sb) throws IOException {
            bVar.z0(sb == null ? null : sb.toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class m extends com.google.gson.k {
        m() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return new StringBuffer(aVar.s0());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, StringBuffer stringBuffer) throws IOException {
            bVar.z0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class n extends com.google.gson.k {
        n() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            String strS0 = aVar.s0();
            if (strS0.equals("null")) {
                return null;
            }
            return new URL(strS0);
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, URL url) throws IOException {
            bVar.z0(url == null ? null : url.toExternalForm());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class o extends com.google.gson.k {
        o() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            try {
                String strS0 = aVar.s0();
                if (strS0.equals("null")) {
                    return null;
                }
                return new URI(strS0);
            } catch (URISyntaxException e10) {
                throw new JsonIOException(e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, URI uri) throws IOException {
            bVar.z0(uri == null ? null : uri.toASCIIString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.p$p, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class C0151p extends com.google.gson.k {
        C0151p() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(j7.a aVar) throws IOException {
            if (aVar.w0() != JsonToken.NULL) {
                return InetAddress.getByName(aVar.s0());
            }
            aVar.j0();
            return null;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, InetAddress inetAddress) throws IOException {
            bVar.z0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class q extends com.google.gson.k {
        q() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            String strS0 = aVar.s0();
            try {
                return UUID.fromString(strS0);
            } catch (IllegalArgumentException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strS0 + "' as UUID; at path " + aVar.y(), e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, UUID uuid) throws IOException {
            bVar.z0(uuid == null ? null : uuid.toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class r extends com.google.gson.k {
        r() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(j7.a aVar) throws IOException {
            String strS0 = aVar.s0();
            try {
                return Currency.getInstance(strS0);
            } catch (IllegalArgumentException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strS0 + "' as Currency; at path " + aVar.y(), e10);
            }
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Currency currency) throws IOException {
            bVar.z0(currency.getCurrencyCode());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class s extends k0 {
        s(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Calendar e(long[] jArr) {
            return new GregorianCalendar(p.k(jArr[0]), p.k(jArr[1]), p.k(jArr[2]), p.k(jArr[3]), p.k(jArr[4]), p.k(jArr[5]));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(Calendar calendar) {
            return new long[]{calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13)};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class t extends com.google.gson.k {
        t() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.s0(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, Locale locale) throws IOException {
            bVar.z0(locale == null ? null : locale.toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class u extends com.google.gson.k {
        u() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(j7.a aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.b();
            JsonToken jsonTokenW0 = aVar.w0();
            int i10 = 0;
            while (jsonTokenW0 != JsonToken.END_ARRAY) {
                int i11 = z.f12396a[jsonTokenW0.ordinal()];
                boolean zV = true;
                if (i11 == 1 || i11 == 2) {
                    int iC0 = aVar.c0();
                    if (iC0 == 0) {
                        zV = false;
                    } else if (iC0 != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + iC0 + ", expected 0 or 1; at path " + aVar.y());
                    }
                } else {
                    if (i11 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenW0 + "; at path " + aVar.n0());
                    }
                    zV = aVar.V();
                }
                if (zV) {
                    bitSet.set(i10);
                }
                i10++;
                jsonTokenW0 = aVar.w0();
            }
            aVar.n();
            return bitSet;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, BitSet bitSet) throws IOException {
            bVar.e();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                bVar.u0(bitSet.get(i10) ? 1L : 0L);
            }
            bVar.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class v implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12384a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12385c;

        v(Class cls, com.google.gson.k kVar) {
            this.f12384a = cls;
            this.f12385c = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            if (typeToken.getRawType() == this.f12384a) {
                return this.f12385c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12384a.getName() + ",adapter=" + this.f12385c + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class w implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12386a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f12387c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12388e;

        w(Class cls, Class cls2, com.google.gson.k kVar) {
            this.f12386a = cls;
            this.f12387c = cls2;
            this.f12388e = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f12386a || rawType == this.f12387c) {
                return this.f12388e;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12387c.getName() + "+" + this.f12386a.getName() + ",adapter=" + this.f12388e + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class x implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12389a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f12390c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12391e;

        x(Class cls, Class cls2, com.google.gson.k kVar) {
            this.f12389a = cls;
            this.f12390c = cls2;
            this.f12391e = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f12389a || rawType == this.f12390c) {
                return this.f12391e;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12389a.getName() + "+" + this.f12390c.getName() + ",adapter=" + this.f12391e + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class y implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12392a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12393c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a extends com.google.gson.k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f12394a;

            a(Class cls) {
                this.f12394a = cls;
            }

            @Override // com.google.gson.k
            public Object b(j7.a aVar) {
                Object objB = y.this.f12393c.b(aVar);
                if (objB == null || this.f12394a.isInstance(objB)) {
                    return objB;
                }
                throw new JsonSyntaxException("Expected a " + this.f12394a.getName() + " but was " + objB.getClass().getName() + "; at path " + aVar.y());
            }

            @Override // com.google.gson.k
            public void d(j7.b bVar, Object obj) {
                y.this.f12393c.d(bVar, obj);
            }
        }

        y(Class cls, com.google.gson.k kVar) {
            this.f12392a = cls;
            this.f12393c = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class<?> rawType = typeToken.getRawType();
            if (this.f12392a.isAssignableFrom(rawType)) {
                return new a(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f12392a.getName() + ",adapter=" + this.f12393c + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12396a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12396a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12396a[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12396a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        com.google.gson.k kVarA = new k().a();
        f12349a = kVarA;
        f12351b = g(Class.class, kVarA);
        com.google.gson.k kVarA2 = new u().a();
        f12353c = kVarA2;
        f12355d = g(BitSet.class, kVarA2);
        a0 a0Var = new a0();
        f12357e = a0Var;
        f12358f = new b0();
        f12359g = h(Boolean.TYPE, Boolean.class, a0Var);
        c0 c0Var = new c0();
        f12360h = c0Var;
        f12361i = h(Byte.TYPE, Byte.class, c0Var);
        d0 d0Var = new d0();
        f12362j = d0Var;
        f12363k = h(Short.TYPE, Short.class, d0Var);
        e0 e0Var = new e0();
        f12364l = e0Var;
        f12365m = h(Integer.TYPE, Integer.class, e0Var);
        com.google.gson.k kVarA3 = new f0().a();
        f12366n = kVarA3;
        f12367o = g(AtomicInteger.class, kVarA3);
        com.google.gson.k kVarA4 = new a().a();
        f12368p = kVarA4;
        f12369q = g(AtomicBoolean.class, kVarA4);
        com.google.gson.k kVarA5 = new b().a();
        f12370r = kVarA5;
        f12371s = g(AtomicIntegerArray.class, kVarA5);
        f12372t = new d();
        f12373u = new e();
        f12374v = new j0(false);
        f12375w = new j0(true);
        f12376x = new h0(false);
        f12377y = new h0(true);
        f fVar = new f();
        f12378z = fVar;
        A = h(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        B = gVar;
        h hVar = new h();
        C = hVar;
        D = g(BigDecimal.class, hVar);
        i iVar = new i();
        E = iVar;
        F = g(BigInteger.class, iVar);
        j jVar = new j();
        G = jVar;
        H = g(LazilyParsedNumber.class, jVar);
        I = g(String.class, gVar);
        l lVar = new l();
        J = lVar;
        K = g(StringBuilder.class, lVar);
        m mVar = new m();
        L = mVar;
        M = g(StringBuffer.class, mVar);
        n nVar = new n();
        N = nVar;
        O = g(URL.class, nVar);
        o oVar = new o();
        P = oVar;
        Q = g(URI.class, oVar);
        C0151p c0151p = new C0151p();
        R = c0151p;
        S = j(InetAddress.class, c0151p);
        q qVar = new q();
        T = qVar;
        U = g(UUID.class, qVar);
        com.google.gson.k kVarA6 = new r().a();
        V = kVarA6;
        W = g(Currency.class, kVarA6);
        s sVar = new s("year", "month", "dayOfMonth", "hourOfDay", "minute", "second");
        X = sVar;
        Y = i(Calendar.class, GregorianCalendar.class, sVar);
        t tVar = new t();
        Z = tVar;
        f12350a0 = g(Locale.class, tVar);
        com.google.gson.internal.bind.g gVar2 = com.google.gson.internal.bind.g.f12292a;
        f12352b0 = gVar2;
        f12354c0 = j(com.google.gson.f.class, gVar2);
        f12356d0 = com.google.gson.internal.bind.d.f12265d;
    }

    public static com.google.gson.k c(com.google.gson.k kVar) {
        Objects.requireNonNull(kVar);
        return new g0(kVar).a();
    }

    public static com.google.gson.k d(com.google.gson.k kVar) {
        Objects.requireNonNull(kVar);
        return new c(kVar).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public static com.google.gson.l f() {
        try {
            com.google.gson.k kVar = com.google.gson.internal.bind.e.f12272d;
            return ((i0) com.google.gson.internal.bind.e.class.getDeclaredConstructor(null).newInstance(null)).get();
        } catch (LinkageError | ReflectiveOperationException unused) {
            return null;
        }
    }

    public static com.google.gson.l g(Class cls, com.google.gson.k kVar) {
        return new v(cls, kVar);
    }

    public static com.google.gson.l h(Class cls, Class cls2, com.google.gson.k kVar) {
        return new w(cls, cls2, kVar);
    }

    public static com.google.gson.l i(Class cls, Class cls2, com.google.gson.k kVar) {
        return new x(cls, cls2, kVar);
    }

    public static com.google.gson.l j(Class cls, com.google.gson.k kVar) {
        return new y(cls, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(long j10) {
        int i10 = (int) j10;
        if (i10 == j10) {
            return i10;
        }
        throw new IllegalArgumentException("Too big for an int: " + j10);
    }
}
