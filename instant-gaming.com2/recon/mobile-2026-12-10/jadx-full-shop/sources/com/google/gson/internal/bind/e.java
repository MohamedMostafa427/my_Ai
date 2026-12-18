package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
final class e implements p.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.gson.k f12283a = new f("seconds", "nanos");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.gson.k f12284b = new g("seconds", "nanos");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.gson.k f12285c = new h("year", "month", "day");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.k f12286d = new i("hour", "minute", "second", "nano");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.gson.k f12287e = new k("month", "day");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.gson.k f12288f = new n("years", "months", "days");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.gson.k f12289g = new a("year");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.gson.k f12290h = new b("year", "month");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.gson.k f12291i = new c().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final com.google.gson.l f12292j = new C0150e();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends p.k0 {
        a(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Year e(long[] jArr) {
            return Year.of(Math.toIntExact(jArr[0]));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(Year year) {
            return new long[]{year.getValue()};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b extends p.k0 {
        b(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public YearMonth e(long[] jArr) {
            return YearMonth.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(YearMonth yearMonth) {
            return new long[]{yearMonth.getYear(), yearMonth.getMonthValue()};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c extends com.google.gson.k {
        c() {
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ZoneId b(j7.a aVar) throws IOException {
            aVar.d();
            String strS0 = null;
            Integer numValueOf = null;
            while (aVar.w0() != JsonToken.END_OBJECT) {
                String strF0 = aVar.f0();
                strF0.getClass();
                if (strF0.equals("totalSeconds")) {
                    numValueOf = Integer.valueOf(aVar.c0());
                } else if (strF0.equals("id")) {
                    strS0 = aVar.s0();
                } else {
                    aVar.N0();
                }
            }
            aVar.o();
            if (strS0 != null) {
                return ZoneId.of(strS0);
            }
            if (numValueOf != null) {
                return ZoneOffset.ofTotalSeconds(numValueOf.intValue());
            }
            throw new JsonSyntaxException("Missing id or totalSeconds field; at path " + aVar.y());
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, ZoneId zoneId) throws IOException {
            if (zoneId instanceof ZoneOffset) {
                bVar.f();
                bVar.E("totalSeconds");
                bVar.u0(((ZoneOffset) zoneId).getTotalSeconds());
                bVar.o();
                return;
            }
            bVar.f();
            bVar.E("id");
            bVar.z0(zoneId.getId());
            bVar.o();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12295c;

        d(com.google.gson.k kVar, com.google.gson.k kVar2, com.google.gson.k kVar3) {
            this.f12293a = kVar;
            this.f12294b = kVar2;
            this.f12295c = kVar3;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ZonedDateTime b(j7.a aVar) throws IOException {
            aVar.d();
            LocalDateTime localDateTime = null;
            ZoneOffset zoneOffset = null;
            ZoneId zoneId = null;
            while (aVar.w0() != JsonToken.END_OBJECT) {
                String strF0 = aVar.f0();
                strF0.getClass();
                switch (strF0) {
                    case "offset":
                        zoneOffset = (ZoneOffset) this.f12294b.b(aVar);
                        break;
                    case "zone":
                        zoneId = (ZoneId) this.f12295c.b(aVar);
                        break;
                    case "dateTime":
                        localDateTime = (LocalDateTime) this.f12293a.b(aVar);
                        break;
                    default:
                        aVar.N0();
                        break;
                }
            }
            aVar.o();
            return ZonedDateTime.ofInstant((LocalDateTime) e.q(localDateTime, "dateTime", aVar), (ZoneOffset) e.q(zoneOffset, "offset", aVar), (ZoneId) e.q(zoneId, "zone", aVar));
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, ZonedDateTime zonedDateTime) throws IOException {
            if (zonedDateTime == null) {
                bVar.J();
                return;
            }
            bVar.f();
            bVar.E("dateTime");
            this.f12293a.d(bVar, zonedDateTime.toLocalDateTime());
            bVar.E("offset");
            this.f12294b.d(bVar, zonedDateTime.getOffset());
            bVar.E("zone");
            this.f12295c.d(bVar, zonedDateTime.getZone());
            bVar.o();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class C0150e implements com.google.gson.l {
        C0150e() {
        }

        @Override // com.google.gson.l
        public com.google.gson.k d(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (!rawType.getName().startsWith("java.time.")) {
                return null;
            }
            if (rawType == Duration.class) {
                return e.f12283a;
            }
            if (rawType == Instant.class) {
                return e.f12284b;
            }
            if (rawType == LocalDate.class) {
                return e.f12285c;
            }
            if (rawType == LocalTime.class) {
                return e.f12286d;
            }
            if (rawType == LocalDateTime.class) {
                return e.n(gson);
            }
            if (rawType == MonthDay.class) {
                return e.f12287e;
            }
            if (rawType == OffsetDateTime.class) {
                return e.o(gson);
            }
            if (rawType == OffsetTime.class) {
                return e.p(gson);
            }
            if (rawType == Period.class) {
                return e.f12288f;
            }
            if (rawType == Year.class) {
                return e.f12289g;
            }
            if (rawType == YearMonth.class) {
                return e.f12290h;
            }
            if (rawType == ZoneId.class || rawType == ZoneOffset.class) {
                return e.f12291i;
            }
            if (rawType == ZonedDateTime.class) {
                return e.r(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class f extends p.k0 {
        f(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Duration e(long[] jArr) {
            return Duration.ofSeconds(jArr[0], jArr[1]);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(Duration duration) {
            return new long[]{duration.getSeconds(), duration.getNano()};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class g extends p.k0 {
        g(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Instant e(long[] jArr) {
            return Instant.ofEpochSecond(jArr[0], jArr[1]);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(Instant instant) {
            return new long[]{instant.getEpochSecond(), instant.getNano()};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class h extends p.k0 {
        h(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public LocalDate e(long[] jArr) {
            return LocalDate.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(LocalDate localDate) {
            return new long[]{localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth()};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class i extends p.k0 {
        i(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public LocalTime e(long[] jArr) {
            return LocalTime.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]), Math.toIntExact(jArr[3]));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(LocalTime localTime) {
            return new long[]{localTime.getHour(), localTime.getMinute(), localTime.getSecond(), localTime.getNano()};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class j extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12297b;

        j(com.google.gson.k kVar, com.google.gson.k kVar2) {
            this.f12296a = kVar;
            this.f12297b = kVar2;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public LocalDateTime b(j7.a aVar) throws IOException {
            aVar.d();
            LocalDate localDate = null;
            LocalTime localTime = null;
            while (aVar.w0() != JsonToken.END_OBJECT) {
                String strF0 = aVar.f0();
                strF0.getClass();
                if (strF0.equals("date")) {
                    localDate = (LocalDate) this.f12296a.b(aVar);
                } else if (strF0.equals("time")) {
                    localTime = (LocalTime) this.f12297b.b(aVar);
                } else {
                    aVar.N0();
                }
            }
            aVar.o();
            return LocalDateTime.of((LocalDate) e.q(localDate, "date", aVar), (LocalTime) e.q(localTime, "time", aVar));
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, LocalDateTime localDateTime) throws IOException {
            bVar.f();
            bVar.E("date");
            this.f12296a.d(bVar, localDateTime.toLocalDate());
            bVar.E("time");
            this.f12297b.d(bVar, localDateTime.toLocalTime());
            bVar.o();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class k extends p.k0 {
        k(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public MonthDay e(long[] jArr) {
            return MonthDay.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(MonthDay monthDay) {
            return new long[]{monthDay.getMonthValue(), monthDay.getDayOfMonth()};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class l extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12299b;

        l(com.google.gson.k kVar, com.google.gson.k kVar2) {
            this.f12298a = kVar;
            this.f12299b = kVar2;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public OffsetDateTime b(j7.a aVar) throws IOException {
            aVar.d();
            LocalDateTime localDateTime = null;
            ZoneOffset zoneOffset = null;
            while (aVar.w0() != JsonToken.END_OBJECT) {
                String strF0 = aVar.f0();
                strF0.getClass();
                if (strF0.equals("offset")) {
                    zoneOffset = (ZoneOffset) this.f12299b.b(aVar);
                } else if (strF0.equals("dateTime")) {
                    localDateTime = (LocalDateTime) this.f12298a.b(aVar);
                } else {
                    aVar.N0();
                }
            }
            aVar.o();
            return OffsetDateTime.of((LocalDateTime) e.q(localDateTime, "dateTime", aVar), (ZoneOffset) e.q(zoneOffset, "offset", aVar));
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, OffsetDateTime offsetDateTime) throws IOException {
            bVar.f();
            bVar.E("dateTime");
            this.f12298a.d(bVar, offsetDateTime.toLocalDateTime());
            bVar.E("offset");
            this.f12299b.d(bVar, offsetDateTime.getOffset());
            bVar.o();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class m extends com.google.gson.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.gson.k f12301b;

        m(com.google.gson.k kVar, com.google.gson.k kVar2) {
            this.f12300a = kVar;
            this.f12301b = kVar2;
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public OffsetTime b(j7.a aVar) throws IOException {
            aVar.d();
            LocalTime localTime = null;
            ZoneOffset zoneOffset = null;
            while (aVar.w0() != JsonToken.END_OBJECT) {
                String strF0 = aVar.f0();
                strF0.getClass();
                if (strF0.equals("offset")) {
                    zoneOffset = (ZoneOffset) this.f12301b.b(aVar);
                } else if (strF0.equals("time")) {
                    localTime = (LocalTime) this.f12300a.b(aVar);
                } else {
                    aVar.N0();
                }
            }
            aVar.o();
            return OffsetTime.of((LocalTime) e.q(localTime, "time", aVar), (ZoneOffset) e.q(zoneOffset, "offset", aVar));
        }

        @Override // com.google.gson.k
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(j7.b bVar, OffsetTime offsetTime) throws IOException {
            bVar.f();
            bVar.E("time");
            this.f12300a.d(bVar, offsetTime.toLocalTime());
            bVar.E("offset");
            this.f12301b.d(bVar, offsetTime.getOffset());
            bVar.o();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class n extends p.k0 {
        n(String... strArr) {
            super(strArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Period e(long[] jArr) {
            return Period.of(Math.toIntExact(jArr[0]), Math.toIntExact(jArr[1]), Math.toIntExact(jArr[2]));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.p.k0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] f(Period period) {
            return new long[]{period.getYears(), period.getMonths(), period.getDays()};
        }
    }

    e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.gson.k n(Gson gson) {
        return new j(gson.getAdapter(LocalDate.class), gson.getAdapter(LocalTime.class)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.gson.k o(Gson gson) {
        return new l(n(gson), gson.getAdapter(ZoneOffset.class)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.gson.k p(Gson gson) {
        return new m(gson.getAdapter(LocalTime.class), gson.getAdapter(ZoneOffset.class)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object q(Object obj, String str, j7.a aVar) {
        if (obj != null) {
            return obj;
        }
        throw new JsonSyntaxException("Missing " + str + " field; at path " + aVar.y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.gson.k r(Gson gson) {
        return new d(n(gson), gson.getAdapter(ZoneOffset.class), gson.getAdapter(ZoneId.class)).a();
    }

    @Override // com.google.gson.internal.bind.p.i0
    public com.google.gson.l get() {
        return f12292j;
    }
}
