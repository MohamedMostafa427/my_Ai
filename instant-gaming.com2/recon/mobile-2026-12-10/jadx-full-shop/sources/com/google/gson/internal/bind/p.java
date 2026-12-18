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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    public static final com.google.gson.k f12363a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final com.google.gson.l f12364a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.l f12365b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final com.google.gson.k f12366b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.k f12367c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final com.google.gson.l f12368c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.l f12369d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final com.google.gson.l f12370d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.k f12371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.k f12372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.l f12373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.k f12374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.gson.l f12375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.gson.k f12376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.gson.l f12377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.gson.k f12378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.gson.l f12379m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.gson.k f12380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.gson.l f12381o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.k f12382p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.gson.l f12383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.gson.k f12384r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.l f12385s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.gson.k f12386t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.gson.k f12387u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.gson.k f12388v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.gson.k f12389w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.gson.k f12390x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.gson.k f12391y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.gson.k f12392z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12393a;

        c(com.google.gson.k kVar) {
            this.f12393a = kVar;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(j7.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.b();
            while (aVar.E()) {
                arrayList.add(Long.valueOf(((Number) this.f12393a.b(aVar)).longValue()));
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
                this.f12393a.d(bVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            bVar.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class g0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12394a;

        g0(com.google.gson.k kVar) {
            this.f12394a = kVar;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(j7.a aVar) {
            return new AtomicLong(((Number) this.f12394a.b(aVar)).longValue());
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, AtomicLong atomicLong) {
            this.f12394a.d(bVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class h0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f12395a;

        h0(boolean z10) {
            this.f12395a = z10;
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
            if (this.f12395a) {
                p.e(dDoubleValue);
            }
            bVar.s0(dDoubleValue);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface i0 {
        com.google.gson.l get();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class j0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f12396a;

        j0(boolean z10) {
            this.f12396a = z10;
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
            if (this.f12396a) {
                p.e(fFloatValue);
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            bVar.y0(number);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static abstract class k0 extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f12397a;

        k0(String... strArr) {
            this.f12397a = Arrays.asList(strArr);
        }

        @Override // com.google.gson.k
        public Object b(j7.a aVar) throws IOException {
            if (aVar.w0() == JsonToken.NULL) {
                aVar.j0();
                return null;
            }
            aVar.d();
            long[] jArr = new long[this.f12397a.size()];
            while (aVar.w0() != JsonToken.END_OBJECT) {
                int iIndexOf = this.f12397a.indexOf(aVar.f0());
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
            for (int i10 = 0; i10 < this.f12397a.size(); i10++) {
                bVar.E((String) this.f12397a.get(i10));
                bVar.u0(jArrF[i10]);
            }
            bVar.o();
        }

        abstract Object e(long[] jArr);

        abstract long[] f(Object obj);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
                int i11 = z.f12410a[jsonTokenW0.ordinal()];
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

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class v implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12398a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12399c;

        v(Class cls, com.google.gson.k kVar) {
            this.f12398a = cls;
            this.f12399c = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            if (typeToken.getRawType() == this.f12398a) {
                return this.f12399c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12398a.getName() + ",adapter=" + this.f12399c + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class w implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12400a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f12401c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12402e;

        w(Class cls, Class cls2, com.google.gson.k kVar) {
            this.f12400a = cls;
            this.f12401c = cls2;
            this.f12402e = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f12400a || rawType == this.f12401c) {
                return this.f12402e;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12401c.getName() + "+" + this.f12400a.getName() + ",adapter=" + this.f12402e + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class x implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12403a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class f12404c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12405e;

        x(Class cls, Class cls2, com.google.gson.k kVar) {
            this.f12403a = cls;
            this.f12404c = cls2;
            this.f12405e = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f12403a || rawType == this.f12404c) {
                return this.f12405e;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f12403a.getName() + "+" + this.f12404c.getName() + ",adapter=" + this.f12405e + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class y implements com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f12406a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12407c;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends com.google.gson.k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f12408a;

            a(Class cls) {
                this.f12408a = cls;
            }

            @Override // com.google.gson.k
            public Object b(j7.a aVar) {
                Object objB = y.this.f12407c.b(aVar);
                if (objB == null || this.f12408a.isInstance(objB)) {
                    return objB;
                }
                throw new JsonSyntaxException("Expected a " + this.f12408a.getName() + " but was " + objB.getClass().getName() + "; at path " + aVar.y());
            }

            @Override // com.google.gson.k
            public void d(j7.b bVar, Object obj) {
                y.this.f12407c.d(bVar, obj);
            }
        }

        y(Class cls, com.google.gson.k kVar) {
            this.f12406a = cls;
            this.f12407c = kVar;
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class<?> rawType = typeToken.getRawType();
            if (this.f12406a.isAssignableFrom(rawType)) {
                return new a(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f12406a.getName() + ",adapter=" + this.f12407c + "]";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12410a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f12410a = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12410a[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12410a[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        com.google.gson.k kVarA = new k().a();
        f12363a = kVarA;
        f12365b = g(Class.class, kVarA);
        com.google.gson.k kVarA2 = new u().a();
        f12367c = kVarA2;
        f12369d = g(BitSet.class, kVarA2);
        a0 a0Var = new a0();
        f12371e = a0Var;
        f12372f = new b0();
        f12373g = h(Boolean.TYPE, Boolean.class, a0Var);
        c0 c0Var = new c0();
        f12374h = c0Var;
        f12375i = h(Byte.TYPE, Byte.class, c0Var);
        d0 d0Var = new d0();
        f12376j = d0Var;
        f12377k = h(Short.TYPE, Short.class, d0Var);
        e0 e0Var = new e0();
        f12378l = e0Var;
        f12379m = h(Integer.TYPE, Integer.class, e0Var);
        com.google.gson.k kVarA3 = new f0().a();
        f12380n = kVarA3;
        f12381o = g(AtomicInteger.class, kVarA3);
        com.google.gson.k kVarA4 = new a().a();
        f12382p = kVarA4;
        f12383q = g(AtomicBoolean.class, kVarA4);
        com.google.gson.k kVarA5 = new b().a();
        f12384r = kVarA5;
        f12385s = g(AtomicIntegerArray.class, kVarA5);
        f12386t = new d();
        f12387u = new e();
        f12388v = new j0(false);
        f12389w = new j0(true);
        f12390x = new h0(false);
        f12391y = new h0(true);
        f fVar = new f();
        f12392z = fVar;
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
        f12364a0 = g(Locale.class, tVar);
        com.google.gson.internal.bind.g gVar2 = com.google.gson.internal.bind.g.f12306a;
        f12366b0 = gVar2;
        f12368c0 = j(com.google.gson.f.class, gVar2);
        f12370d0 = com.google.gson.internal.bind.d.f12279d;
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
            com.google.gson.k kVar = com.google.gson.internal.bind.e.f12286d;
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
