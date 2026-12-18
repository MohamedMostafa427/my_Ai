package okhttp3;

import com.karumi.dexter.R;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f16380k = new b(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char[] f16381l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f16386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f16387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f16388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f16389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f16390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f16391j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0219a f16392i = new C0219a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f16393a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16396d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f16398f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f16399g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f16400h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16394b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f16395c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16397e = -1;

        /* JADX INFO: renamed from: okhttp3.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0219a {
            public /* synthetic */ C0219a(kotlin.jvm.internal.f fVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i10, int i11) {
                try {
                    int i12 = Integer.parseInt(b.b(s.f16380k, str, i10, i11, "", false, false, false, false, null, 248, null));
                    if (1 > i12 || i12 >= 65536) {
                        return -1;
                    }
                    return i12;
                } catch (NumberFormatException unused) {
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i10, int i11) {
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt == '[') {
                        do {
                            i10++;
                            if (i10 >= i11) {
                                break;
                            }
                        } while (str.charAt(i10) != ']');
                    } else if (cCharAt == ':') {
                        return i10;
                    }
                    i10++;
                }
                return i11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i10, int i11) {
                if (i11 - i10 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i10);
                if ((kotlin.jvm.internal.k.g(cCharAt, 97) >= 0 && kotlin.jvm.internal.k.g(cCharAt, R.styleable.AppCompatTheme_windowFixedWidthMajor) <= 0) || (kotlin.jvm.internal.k.g(cCharAt, 65) >= 0 && kotlin.jvm.internal.k.g(cCharAt, 90) <= 0)) {
                    while (true) {
                        i10++;
                        if (i10 >= i11) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i10);
                        if ('a' > cCharAt2 || cCharAt2 >= '{') {
                            if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i10;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i10, int i11) {
                int i12 = 0;
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i12++;
                    i10++;
                }
                return i12;
            }

            private C0219a() {
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f16398f = arrayList;
            arrayList.add("");
        }

        private final int c() {
            int i10 = this.f16397e;
            if (i10 != -1) {
                return i10;
            }
            b bVar = s.f16380k;
            String str = this.f16393a;
            kotlin.jvm.internal.k.c(str);
            return bVar.c(str);
        }

        private final boolean h(String str) {
            return kotlin.jvm.internal.k.a(str, ".") || kotlin.text.f.A(str, "%2e", true);
        }

        private final boolean i(String str) {
            return kotlin.jvm.internal.k.a(str, "..") || kotlin.text.f.A(str, "%2e.", true) || kotlin.text.f.A(str, ".%2e", true) || kotlin.text.f.A(str, "%2e%2e", true);
        }

        private final void l() {
            List list = this.f16398f;
            if (((String) list.remove(list.size() - 1)).length() != 0 || this.f16398f.isEmpty()) {
                this.f16398f.add("");
            } else {
                List list2 = this.f16398f;
                list2.set(list2.size() - 1, "");
            }
        }

        private final void n(String str, int i10, int i11, boolean z10, boolean z11) {
            String strB = b.b(s.f16380k, str, i10, i11, " \"<>^`{}|/\\?#", z11, false, false, false, null, 240, null);
            if (h(strB)) {
                return;
            }
            if (i(strB)) {
                l();
                return;
            }
            List list = this.f16398f;
            if (((CharSequence) list.get(list.size() - 1)).length() == 0) {
                List list2 = this.f16398f;
                list2.set(list2.size() - 1, strB);
            } else {
                this.f16398f.add(strB);
            }
            if (z10) {
                this.f16398f.add("");
            }
        }

        private final void q(String str, int i10, int i11) {
            if (i10 == i11) {
                return;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f16398f.clear();
                this.f16398f.add("");
                i10++;
            } else {
                List list = this.f16398f;
                list.set(list.size() - 1, "");
            }
            int i12 = i10;
            while (i12 < i11) {
                int iQ = l9.d.q(str, "/\\", i12, i11);
                boolean z10 = iQ < i11;
                str = str;
                n(str, i12, iQ, z10, true);
                i12 = z10 ? iQ + 1 : iQ;
            }
        }

        public final a a(String name, String str) {
            kotlin.jvm.internal.k.f(name, "name");
            if (this.f16399g == null) {
                this.f16399g = new ArrayList();
            }
            List list = this.f16399g;
            kotlin.jvm.internal.k.c(list);
            b bVar = s.f16380k;
            list.add(b.b(bVar, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List list2 = this.f16399g;
            kotlin.jvm.internal.k.c(list2);
            list2.add(str != null ? b.b(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        public final s b() {
            ArrayList arrayList;
            String str = this.f16393a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = s.f16380k;
            String strH = b.h(bVar, this.f16394b, 0, 0, false, 7, null);
            String strH2 = b.h(bVar, this.f16395c, 0, 0, false, 7, null);
            String str2 = this.f16396d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iC = c();
            List list = this.f16398f;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.k.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.h(s.f16380k, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f16399g;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList(kotlin.collections.k.w(list2, 10));
                for (String str3 : list2) {
                    arrayList3.add(str3 != null ? b.h(s.f16380k, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.f16400h;
            return new s(str, strH, strH2, str2, iC, arrayList2, arrayList, str4 != null ? b.h(s.f16380k, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final a d(String str) {
            b bVar;
            String strB;
            this.f16399g = (str == null || (strB = b.b((bVar = s.f16380k), str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : bVar.j(strB);
            return this;
        }

        public final a e(String str) {
            this.f16400h = str != null ? b.b(s.f16380k, str, 0, 0, "", false, false, false, true, null, 187, null) : null;
            return this;
        }

        public final List f() {
            return this.f16398f;
        }

        public final a g(String host) {
            kotlin.jvm.internal.k.f(host, "host");
            String strE = l9.a.e(b.h(s.f16380k, host, 0, 0, false, 7, null));
            if (strE != null) {
                this.f16396d = strE;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        public final a j(s sVar, String str) {
            String str2;
            int iQ;
            int i10;
            boolean z10;
            int i11;
            int i12;
            int i13;
            char c10;
            int i14;
            String input = str;
            kotlin.jvm.internal.k.f(input, "input");
            int iA = l9.d.A(input, 0, 0, 3, null);
            int iC = l9.d.C(input, iA, 0, 2, null);
            C0219a c0219a = f16392i;
            int iG = c0219a.g(input, iA, iC);
            String str3 = "this as java.lang.String…ing(startIndex, endIndex)";
            boolean z11 = true;
            int i15 = -1;
            if (iG != -1) {
                if (kotlin.text.f.I(input, "https:", iA, true)) {
                    this.f16393a = "https";
                    iA += 6;
                } else {
                    if (!kotlin.text.f.I(input, "http:", iA, true)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, iG);
                        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append('\'');
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f16393a = "http";
                    iA += 5;
                }
            } else {
                if (sVar == null) {
                    if (input.length() > 6) {
                        str2 = kotlin.text.f.Q0(input, 6) + "...";
                    } else {
                        str2 = input;
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
                }
                this.f16393a = sVar.q();
            }
            int iH = c0219a.h(input, iA, iC);
            int i16 = 63;
            int i17 = 35;
            if (iH >= 2 || sVar == null || !kotlin.jvm.internal.k.a(sVar.q(), this.f16393a)) {
                int i18 = iA + iH;
                boolean z12 = false;
                boolean z13 = false;
                while (true) {
                    iQ = l9.d.q(input, "@/\\?#", i18, iC);
                    int iCharAt = iQ != iC ? input.charAt(iQ) : i15;
                    if (iCharAt == i15 || iCharAt == i17 || iCharAt == 47 || iCharAt == 92 || iCharAt == i16) {
                        break;
                    }
                    if (iCharAt == 64) {
                        if (z12) {
                            z10 = z11;
                            i11 = i15;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f16395c);
                            sb2.append("%40");
                            input = str;
                            i12 = iQ;
                            sb2.append(b.b(s.f16380k, input, i18, iQ, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f16395c = sb2.toString();
                        } else {
                            int iP = l9.d.p(input, ':', i18, iQ);
                            b bVar = s.f16380k;
                            i11 = i15;
                            z10 = z11;
                            String strB = b.b(bVar, input, i18, iP, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z13) {
                                strB = this.f16394b + "%40" + strB;
                            }
                            this.f16394b = strB;
                            if (iP != iQ) {
                                i13 = iQ;
                                this.f16395c = b.b(bVar, str, iP + 1, i13, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z12 = z10;
                            } else {
                                i13 = iQ;
                            }
                            input = str;
                            i12 = i13;
                            z13 = z10;
                        }
                        i18 = i12 + 1;
                        i15 = i11;
                        iC = iC;
                        str3 = str3;
                        z11 = z10;
                        i16 = 63;
                        i17 = 35;
                    }
                }
                i10 = iC;
                String str4 = str3;
                int i19 = i15;
                C0219a c0219a2 = f16392i;
                int iF = c0219a2.f(input, i18, iQ);
                int i20 = iF + 1;
                if (i20 < iQ) {
                    this.f16396d = l9.a.e(b.h(s.f16380k, input, i18, iF, false, 4, null));
                    int iE = c0219a2.e(input, i20, iQ);
                    this.f16397e = iE;
                    if (iE == i19) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i20, iQ);
                        kotlin.jvm.internal.k.e(strSubstring2, str4);
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    b bVar2 = s.f16380k;
                    this.f16396d = l9.a.e(b.h(bVar2, input, i18, iF, false, 4, null));
                    String str5 = this.f16393a;
                    kotlin.jvm.internal.k.c(str5);
                    this.f16397e = bVar2.c(str5);
                }
                if (this.f16396d == null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i18, iF);
                    kotlin.jvm.internal.k.e(strSubstring3, str4);
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iA = iQ;
            } else {
                this.f16394b = sVar.g();
                this.f16395c = sVar.c();
                this.f16396d = sVar.h();
                this.f16397e = sVar.m();
                this.f16398f.clear();
                this.f16398f.addAll(sVar.e());
                if (iA == iC || input.charAt(iA) == '#') {
                    d(sVar.f());
                }
                i10 = iC;
            }
            int i21 = i10;
            int iQ2 = l9.d.q(input, "?#", iA, i21);
            q(input, iA, iQ2);
            if (iQ2 >= i21 || input.charAt(iQ2) != '?') {
                c10 = '#';
                i14 = iQ2;
            } else {
                c10 = '#';
                int iP2 = l9.d.p(input, '#', iQ2, i21);
                b bVar3 = s.f16380k;
                this.f16399g = bVar3.j(b.b(bVar3, input, iQ2 + 1, iP2, " \"'<>#", true, false, true, false, null, 208, null));
                i14 = iP2;
            }
            if (i14 < i21 && input.charAt(i14) == c10) {
                this.f16400h = b.b(s.f16380k, input, i14 + 1, i21, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a k(String password) {
            kotlin.jvm.internal.k.f(password, "password");
            this.f16395c = b.b(s.f16380k, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a m(int i10) {
            if (1 <= i10 && i10 < 65536) {
                this.f16397e = i10;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i10).toString());
        }

        public final a o(String str) {
            b bVar;
            String strB;
            this.f16399g = (str == null || (strB = b.b((bVar = s.f16380k), str, 0, 0, " \"'<>#", false, false, true, false, null, 219, null)) == null) ? null : bVar.j(strB);
            return this;
        }

        public final a p() {
            String str = this.f16396d;
            this.f16396d = str != null ? new Regex("[\"<>^`{|}]").d(str, "") : null;
            int size = this.f16398f.size();
            for (int i10 = 0; i10 < size; i10++) {
                List list = this.f16398f;
                list.set(i10, b.b(s.f16380k, (String) list.get(i10), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List list2 = this.f16399g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str2 = (String) list2.get(i11);
                    list2.set(i11, str2 != null ? b.b(s.f16380k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.f16400h;
            this.f16400h = str3 != null ? b.b(s.f16380k, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final a r(String scheme) {
            kotlin.jvm.internal.k.f(scheme, "scheme");
            if (kotlin.text.f.A(scheme, "http", true)) {
                this.f16393a = "http";
                return this;
            }
            if (kotlin.text.f.A(scheme, "https", true)) {
                this.f16393a = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + scheme);
        }

        public final void s(String str) {
            this.f16400h = str;
        }

        public final void t(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.f16395c = str;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0085  */
        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f16393a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.f16394b.length() > 0 || this.f16395c.length() > 0) {
                sb.append(this.f16394b);
                if (this.f16395c.length() > 0) {
                    sb.append(':');
                    sb.append(this.f16395c);
                }
                sb.append('@');
            }
            String str2 = this.f16396d;
            if (str2 != null) {
                kotlin.jvm.internal.k.c(str2);
                if (kotlin.text.f.Q(str2, ':', false, 2, null)) {
                    sb.append('[');
                    sb.append(this.f16396d);
                    sb.append(']');
                } else {
                    sb.append(this.f16396d);
                }
            }
            if (this.f16397e != -1 || this.f16393a != null) {
                int iC = c();
                String str3 = this.f16393a;
                if (str3 != null) {
                    b bVar = s.f16380k;
                    kotlin.jvm.internal.k.c(str3);
                    if (iC != bVar.c(str3)) {
                        sb.append(':');
                        sb.append(iC);
                    }
                } else {
                    sb.append(':');
                    sb.append(iC);
                }
            }
            b bVar2 = s.f16380k;
            bVar2.i(this.f16398f, sb);
            if (this.f16399g != null) {
                sb.append('?');
                List list = this.f16399g;
                kotlin.jvm.internal.k.c(list);
                bVar2.k(list, sb);
            }
            if (this.f16400h != null) {
                sb.append('#');
                sb.append(this.f16400h);
            }
            String string = sb.toString();
            kotlin.jvm.internal.k.e(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        public final void u(String str) {
            kotlin.jvm.internal.k.f(str, "<set-?>");
            this.f16394b = str;
        }

        public final void v(String str) {
            this.f16396d = str;
        }

        public final void w(int i10) {
            this.f16397e = i10;
        }

        public final void x(String str) {
            this.f16393a = str;
        }

        public final a y(String username) {
            kotlin.jvm.internal.k.f(username, "username");
            this.f16394b = b.b(s.f16380k, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ String b(b bVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 8) != 0) {
                z10 = false;
            }
            if ((i12 & 16) != 0) {
                z11 = false;
            }
            if ((i12 & 32) != 0) {
                z12 = false;
            }
            if ((i12 & 64) != 0) {
                z13 = false;
            }
            if ((i12 & 128) != 0) {
                charset = null;
            }
            return bVar.a(str, i10, i11, str2, z10, z11, z12, z13, charset);
        }

        private final boolean e(String str, int i10, int i11) {
            int i12 = i10 + 2;
            return i12 < i11 && str.charAt(i10) == '%' && l9.d.H(str.charAt(i10 + 1)) != -1 && l9.d.H(str.charAt(i12)) != -1;
        }

        public static /* synthetic */ String h(b bVar, String str, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 4) != 0) {
                z10 = false;
            }
            return bVar.g(str, i10, i11, z10);
        }

        private final void l(w9.c cVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
            int iCharCount = i10;
            w9.c cVar2 = null;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z12) {
                        cVar.S(z10 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z13)) {
                            if (!kotlin.text.f.Q(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z10 && (!z11 || e(str, iCharCount, i11))))) {
                                cVar.M0(iCodePointAt);
                            }
                        }
                        if (cVar2 == null) {
                            cVar2 = new w9.c();
                        }
                        if (charset == null || kotlin.jvm.internal.k.a(charset, StandardCharsets.UTF_8)) {
                            cVar2.M0(iCodePointAt);
                        } else {
                            cVar2.J0(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!cVar2.H()) {
                            byte b10 = cVar2.readByte();
                            cVar.writeByte(37);
                            cVar.writeByte(s.f16381l[((b10 & 255) >> 4) & 15]);
                            cVar.writeByte(s.f16381l[b10 & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void m(w9.c cVar, String str, int i10, int i11, boolean z10) {
            int i12;
            while (i10 < i11) {
                int iCodePointAt = str.codePointAt(i10);
                if (iCodePointAt == 37 && (i12 = i10 + 2) < i11) {
                    int iH = l9.d.H(str.charAt(i10 + 1));
                    int iH2 = l9.d.H(str.charAt(i12));
                    if (iH == -1 || iH2 == -1) {
                        cVar.M0(iCodePointAt);
                        i10 += Character.charCount(iCodePointAt);
                    } else {
                        cVar.writeByte((iH << 4) + iH2);
                        i10 = Character.charCount(iCodePointAt) + i12;
                    }
                } else if (iCodePointAt == 43 && z10) {
                    cVar.writeByte(32);
                    i10++;
                } else {
                    cVar.M0(iCodePointAt);
                    i10 += Character.charCount(iCodePointAt);
                }
            }
        }

        public final String a(String str, int i10, int i11, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
            kotlin.jvm.internal.k.f(str, "<this>");
            kotlin.jvm.internal.k.f(encodeSet, "encodeSet");
            int iCharCount = i10;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || kotlin.text.f.Q(encodeSet, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z10 || (z11 && !e(str, iCharCount, i11)))) || (iCodePointAt == 43 && z12)))) {
                    w9.c cVar = new w9.c();
                    cVar.L0(str, i10, iCharCount);
                    l(cVar, str, iCharCount, i11, encodeSet, z10, z11, z12, z13, charset);
                    return cVar.Z();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i10, i11);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final int c(String scheme) {
            kotlin.jvm.internal.k.f(scheme, "scheme");
            if (kotlin.jvm.internal.k.a(scheme, "http")) {
                return 80;
            }
            return kotlin.jvm.internal.k.a(scheme, "https") ? 443 : -1;
        }

        public final s d(String str) {
            kotlin.jvm.internal.k.f(str, "<this>");
            return new a().j(null, str).b();
        }

        public final s f(String str) {
            kotlin.jvm.internal.k.f(str, "<this>");
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i10, int i11, boolean z10) {
            kotlin.jvm.internal.k.f(str, "<this>");
            for (int i12 = i10; i12 < i11; i12++) {
                char cCharAt = str.charAt(i12);
                if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                    w9.c cVar = new w9.c();
                    cVar.L0(str, i10, i12);
                    m(cVar, str, i12, i11, z10);
                    return cVar.Z();
                }
            }
            String strSubstring = str.substring(i10, i11);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void i(List list, StringBuilder out) {
            kotlin.jvm.internal.k.f(list, "<this>");
            kotlin.jvm.internal.k.f(out, "out");
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                out.append('/');
                out.append((String) list.get(i10));
            }
        }

        public final List j(String str) {
            kotlin.jvm.internal.k.f(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                String str2 = str;
                int iA0 = kotlin.text.f.a0(str2, '&', i10, false, 4, null);
                if (iA0 == -1) {
                    iA0 = str2.length();
                }
                int iA1 = kotlin.text.f.a0(str2, '=', i10, false, 4, null);
                if (iA1 == -1 || iA1 > iA0) {
                    String strSubstring = str2.substring(i10, iA0);
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i10, iA1);
                    kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iA1 + 1, iA0);
                    kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i10 = iA0 + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void k(List list, StringBuilder out) {
            kotlin.jvm.internal.k.f(list, "<this>");
            kotlin.jvm.internal.k.f(out, "out");
            r8.d dVarJ = r8.g.j(r8.g.k(0, list.size()), 2);
            int iC = dVarJ.c();
            int iF = dVarJ.f();
            int iG = dVarJ.g();
            if ((iG <= 0 || iC > iF) && (iG >= 0 || iF > iC)) {
                return;
            }
            while (true) {
                String str = (String) list.get(iC);
                String str2 = (String) list.get(iC + 1);
                if (iC > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (iC == iF) {
                    return;
                } else {
                    iC += iG;
                }
            }
        }

        private b() {
        }
    }

    public s(String scheme, String username, String password, String host, int i10, List pathSegments, List list, String str, String url) {
        kotlin.jvm.internal.k.f(scheme, "scheme");
        kotlin.jvm.internal.k.f(username, "username");
        kotlin.jvm.internal.k.f(password, "password");
        kotlin.jvm.internal.k.f(host, "host");
        kotlin.jvm.internal.k.f(pathSegments, "pathSegments");
        kotlin.jvm.internal.k.f(url, "url");
        this.f16382a = scheme;
        this.f16383b = username;
        this.f16384c = password;
        this.f16385d = host;
        this.f16386e = i10;
        this.f16387f = pathSegments;
        this.f16388g = list;
        this.f16389h = str;
        this.f16390i = url;
        this.f16391j = kotlin.jvm.internal.k.a(scheme, "https");
    }

    public static final s l(String str) {
        return f16380k.f(str);
    }

    public final String b() {
        if (this.f16389h == null) {
            return null;
        }
        String strSubstring = this.f16390i.substring(kotlin.text.f.a0(this.f16390i, '#', 0, false, 6, null) + 1);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String c() {
        if (this.f16384c.length() == 0) {
            return "";
        }
        String strSubstring = this.f16390i.substring(kotlin.text.f.a0(this.f16390i, ':', this.f16382a.length() + 3, false, 4, null) + 1, kotlin.text.f.a0(this.f16390i, '@', 0, false, 6, null));
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String d() {
        int iA0 = kotlin.text.f.a0(this.f16390i, '/', this.f16382a.length() + 3, false, 4, null);
        String str = this.f16390i;
        String strSubstring = this.f16390i.substring(iA0, l9.d.q(str, "?#", iA0, str.length()));
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List e() {
        int iA0 = kotlin.text.f.a0(this.f16390i, '/', this.f16382a.length() + 3, false, 4, null);
        String str = this.f16390i;
        int iQ = l9.d.q(str, "?#", iA0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iA0 < iQ) {
            int i10 = iA0 + 1;
            int iP = l9.d.p(this.f16390i, '/', i10, iQ);
            String strSubstring = this.f16390i.substring(i10, iP);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iA0 = iP;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof s) && kotlin.jvm.internal.k.a(((s) obj).f16390i, this.f16390i);
    }

    public final String f() {
        if (this.f16388g == null) {
            return null;
        }
        int iA0 = kotlin.text.f.a0(this.f16390i, '?', 0, false, 6, null) + 1;
        String str = this.f16390i;
        String strSubstring = this.f16390i.substring(iA0, l9.d.p(str, '#', iA0, str.length()));
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String g() {
        if (this.f16383b.length() == 0) {
            return "";
        }
        int length = this.f16382a.length() + 3;
        String str = this.f16390i;
        String strSubstring = this.f16390i.substring(length, l9.d.q(str, ":@", length, str.length()));
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String h() {
        return this.f16385d;
    }

    public int hashCode() {
        return this.f16390i.hashCode();
    }

    public final boolean i() {
        return this.f16391j;
    }

    public final a j() {
        a aVar = new a();
        aVar.x(this.f16382a);
        aVar.u(g());
        aVar.t(c());
        aVar.v(this.f16385d);
        aVar.w(this.f16386e != f16380k.c(this.f16382a) ? this.f16386e : -1);
        aVar.f().clear();
        aVar.f().addAll(e());
        aVar.d(f());
        aVar.s(b());
        return aVar;
    }

    public final a k(String link) {
        kotlin.jvm.internal.k.f(link, "link");
        try {
            return new a().j(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int m() {
        return this.f16386e;
    }

    public final String n() {
        if (this.f16388g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f16380k.k(this.f16388g, sb);
        return sb.toString();
    }

    public final String o() {
        a aVarK = k("/...");
        kotlin.jvm.internal.k.c(aVarK);
        return aVarK.y("").k("").b().toString();
    }

    public final s p(String link) {
        kotlin.jvm.internal.k.f(link, "link");
        a aVarK = k(link);
        if (aVarK != null) {
            return aVarK.b();
        }
        return null;
    }

    public final String q() {
        return this.f16382a;
    }

    public final URI r() {
        String string = j().p().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").d(string, ""));
                kotlin.jvm.internal.k.e(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final URL s() {
        try {
            return new URL(this.f16390i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String toString() {
        return this.f16390i;
    }
}
