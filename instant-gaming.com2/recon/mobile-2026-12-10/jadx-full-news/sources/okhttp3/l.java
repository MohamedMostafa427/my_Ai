package okhttp3;

import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f16347j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f16348k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f16349l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f16350m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f16351n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f16356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f16357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f16358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f16359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f16360i;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final int a(String str, int i10, int i11, boolean z10) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z10)) {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        private final boolean b(String str, String str2) {
            if (kotlin.jvm.internal.k.a(str, str2)) {
                return true;
            }
            return kotlin.text.f.z(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !l9.d.i(str);
        }

        private final String f(String str) {
            if (kotlin.text.f.z(str, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strE = l9.a.e(kotlin.text.f.u0(str, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i10, int i11) {
            int iA = a(str, i10, i11, false);
            Matcher matcher = l.f16351n.matcher(str);
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int iB0 = -1;
            int i15 = -1;
            int i16 = -1;
            while (iA < i11) {
                int iA2 = a(str, iA + 1, i11, true);
                matcher.region(iA, iA2);
                if (i13 == -1 && matcher.usePattern(l.f16351n).matches()) {
                    String strGroup = matcher.group(1);
                    kotlin.jvm.internal.k.e(strGroup, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    kotlin.jvm.internal.k.e(strGroup2, "matcher.group(2)");
                    i15 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    kotlin.jvm.internal.k.e(strGroup3, "matcher.group(3)");
                    i16 = Integer.parseInt(strGroup3);
                } else if (i14 == -1 && matcher.usePattern(l.f16350m).matches()) {
                    String strGroup4 = matcher.group(1);
                    kotlin.jvm.internal.k.e(strGroup4, "matcher.group(1)");
                    i14 = Integer.parseInt(strGroup4);
                } else if (iB0 == -1 && matcher.usePattern(l.f16349l).matches()) {
                    String strGroup5 = matcher.group(1);
                    kotlin.jvm.internal.k.e(strGroup5, "matcher.group(1)");
                    Locale US = Locale.US;
                    kotlin.jvm.internal.k.e(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = l.f16349l.pattern();
                    kotlin.jvm.internal.k.e(strPattern, "MONTH_PATTERN.pattern()");
                    iB0 = kotlin.text.f.b0(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i12 == -1 && matcher.usePattern(l.f16348k).matches()) {
                    String strGroup6 = matcher.group(1);
                    kotlin.jvm.internal.k.e(strGroup6, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i11, false);
            }
            if (70 <= i12 && i12 < 100) {
                i12 += 1900;
            }
            if (i12 >= 0 && i12 < 70) {
                i12 += Constants.MAX_URL_LENGTH;
            }
            if (i12 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iB0 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i14 || i14 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i13 < 0 || i13 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i15 < 0 || i15 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i16 < 0 || i16 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(l9.d.f15528f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i12);
            gregorianCalendar.set(2, iB0 - 1);
            gregorianCalendar.set(5, i14);
            gregorianCalendar.set(11, i13);
            gregorianCalendar.set(12, i15);
            gregorianCalendar.set(13, i16);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j10;
            } catch (NumberFormatException e10) {
                if (new Regex("-?\\d+").c(str)) {
                    return kotlin.text.f.L(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e10;
            }
        }

        public final l c(s url, String setCookie) {
            kotlin.jvm.internal.k.f(url, "url");
            kotlin.jvm.internal.k.f(setCookie, "setCookie");
            return d(System.currentTimeMillis(), url, setCookie);
        }

        public final l d(long j10, s url, String setCookie) {
            long j11;
            kotlin.jvm.internal.k.f(url, "url");
            kotlin.jvm.internal.k.f(setCookie, "setCookie");
            int iR = l9.d.r(setCookie, ';', 0, 0, 6, null);
            int iR2 = l9.d.r(setCookie, '=', 0, iR, 2, null);
            l lVar = null;
            if (iR2 == iR) {
                return null;
            }
            String strX = l9.d.X(setCookie, 0, iR2, 1, null);
            if (strX.length() == 0 || l9.d.y(strX) != -1) {
                return null;
            }
            String strW = l9.d.W(setCookie, iR2 + 1, iR);
            if (l9.d.y(strW) != -1) {
                return null;
            }
            int i10 = iR + 1;
            int length = setCookie.length();
            String strF = null;
            String str = null;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = true;
            long jH = -1;
            long jG = 253402300799999L;
            while (i10 < length) {
                int iP = l9.d.p(setCookie, ';', i10, length);
                int iP2 = l9.d.p(setCookie, '=', i10, iP);
                String strW2 = l9.d.W(setCookie, i10, iP2);
                String strW3 = iP2 < iP ? l9.d.W(setCookie, iP2 + 1, iP) : "";
                l lVar2 = lVar;
                if (kotlin.text.f.A(strW2, "expires", true)) {
                    try {
                        jG = g(strW3, 0, strW3.length());
                        z11 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (kotlin.text.f.A(strW2, "max-age", true)) {
                    jH = h(strW3);
                    z11 = true;
                } else if (kotlin.text.f.A(strW2, "domain", true)) {
                    strF = f(strW3);
                    z13 = false;
                } else if (kotlin.text.f.A(strW2, "path", true)) {
                    str = strW3;
                } else if (kotlin.text.f.A(strW2, "secure", true)) {
                    z12 = true;
                } else if (kotlin.text.f.A(strW2, "httponly", true)) {
                    z10 = true;
                }
                i10 = iP + 1;
                lVar = lVar2;
            }
            l lVar3 = lVar;
            if (jH == Long.MIN_VALUE) {
                j11 = Long.MIN_VALUE;
            } else if (jH != -1) {
                long j12 = j10 + (jH <= 9223372036854775L ? jH * ((long) 1000) : Long.MAX_VALUE);
                j11 = (j12 < j10 || j12 > 253402300799999L) ? 253402300799999L : j12;
            } else {
                j11 = jG;
            }
            String strH = url.h();
            if (strF == null) {
                strF = strH;
            } else if (!b(strH, strF)) {
                return lVar3;
            }
            if (strH.length() != strF.length() && PublicSuffixDatabase.f16323e.c().c(strF) == null) {
                return lVar3;
            }
            String strSubstring = "/";
            if (str == null || !kotlin.text.f.L(str, "/", false, 2, lVar3)) {
                String strD = url.d();
                int iG0 = kotlin.text.f.g0(strD, '/', 0, false, 6, null);
                if (iG0 != 0) {
                    strSubstring = strD.substring(0, iG0);
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str = strSubstring;
            }
            return new l(strX, strW, j11, strF, str, z12, z10, z11, z13, null);
        }

        public final List e(s url, r headers) {
            kotlin.jvm.internal.k.f(url, "url");
            kotlin.jvm.internal.k.f(headers, "headers");
            List listJ = headers.j("Set-Cookie");
            int size = listJ.size();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                l lVarC = c(url, (String) listJ.get(i10));
                if (lVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(lVarC);
                }
            }
            if (arrayList == null) {
                return kotlin.collections.k.l();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.k.e(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        private a() {
        }
    }

    public /* synthetic */ l(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, kotlin.jvm.internal.f fVar) {
        this(str, str2, j10, str3, str4, z10, z11, z12, z13);
    }

    public final String e() {
        return this.f16352a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.k.a(lVar.f16352a, this.f16352a) && kotlin.jvm.internal.k.a(lVar.f16353b, this.f16353b) && lVar.f16354c == this.f16354c && kotlin.jvm.internal.k.a(lVar.f16355d, this.f16355d) && kotlin.jvm.internal.k.a(lVar.f16356e, this.f16356e) && lVar.f16357f == this.f16357f && lVar.f16358g == this.f16358g && lVar.f16359h == this.f16359h && lVar.f16360i == this.f16360i;
    }

    public final String f(boolean z10) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f16352a);
        sb.append('=');
        sb.append(this.f16353b);
        if (this.f16359h) {
            if (this.f16354c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(p9.c.b(new Date(this.f16354c)));
            }
        }
        if (!this.f16360i) {
            sb.append("; domain=");
            if (z10) {
                sb.append(".");
            }
            sb.append(this.f16355d);
        }
        sb.append("; path=");
        sb.append(this.f16356e);
        if (this.f16357f) {
            sb.append("; secure");
        }
        if (this.f16358g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "toString()");
        return string;
    }

    public final String g() {
        return this.f16353b;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f16352a.hashCode()) * 31) + this.f16353b.hashCode()) * 31) + Long.hashCode(this.f16354c)) * 31) + this.f16355d.hashCode()) * 31) + this.f16356e.hashCode()) * 31) + Boolean.hashCode(this.f16357f)) * 31) + Boolean.hashCode(this.f16358g)) * 31) + Boolean.hashCode(this.f16359h)) * 31) + Boolean.hashCode(this.f16360i);
    }

    public String toString() {
        return f(false);
    }

    private l(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f16352a = str;
        this.f16353b = str2;
        this.f16354c = j10;
        this.f16355d = str3;
        this.f16356e = str4;
        this.f16357f = z10;
        this.f16358g = z11;
        this.f16359h = z12;
        this.f16360i = z13;
    }
}
