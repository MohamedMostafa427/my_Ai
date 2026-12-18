package okhttp3;

import com.google.android.gms.common.api.Api;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f16022n = new b(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f16023o = new a().d().a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f16024p = new a().e().c(Api.BaseClientBuilder.API_PRIORITY_OTHER, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f16028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f16029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f16030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f16031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f16033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f16034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f16035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f16036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f16037m;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f16038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16040c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f16041d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16042e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16043f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f16044g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f16045h;

        private final int b(long j10) {
            return j10 > 2147483647L ? Api.BaseClientBuilder.API_PRIORITY_OTHER : (int) j10;
        }

        public final d a() {
            return new d(this.f16038a, this.f16039b, this.f16040c, -1, false, false, false, this.f16041d, this.f16042e, this.f16043f, this.f16044g, this.f16045h, null, null);
        }

        public final a c(int i10, TimeUnit timeUnit) {
            kotlin.jvm.internal.j.f(timeUnit, "timeUnit");
            if (i10 >= 0) {
                this.f16041d = b(timeUnit.toSeconds(i10));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i10).toString());
        }

        public final a d() {
            this.f16038a = true;
            return this;
        }

        public final a e() {
            this.f16043f = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final int a(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                if (kotlin.text.f.Q(str2, str.charAt(i10), false, 2, null)) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004b  */
        /* JADX WARN: Code duplicated, block: B:17:0x006a  */
        /* JADX WARN: Code duplicated, block: B:28:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:41:0x0106  */
        /* JADX WARN: Code duplicated, block: B:43:0x010e  */
        /* JADX WARN: Code duplicated, block: B:44:0x0114  */
        /* JADX WARN: Code duplicated, block: B:46:0x011c  */
        /* JADX WARN: Code duplicated, block: B:47:0x0122  */
        /* JADX WARN: Code duplicated, block: B:49:0x012a  */
        /* JADX WARN: Code duplicated, block: B:50:0x0130  */
        /* JADX WARN: Code duplicated, block: B:52:0x0138  */
        /* JADX WARN: Code duplicated, block: B:53:0x013f  */
        /* JADX WARN: Code duplicated, block: B:55:0x0147  */
        /* JADX WARN: Code duplicated, block: B:56:0x014f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0157  */
        /* JADX WARN: Code duplicated, block: B:59:0x015d  */
        /* JADX WARN: Code duplicated, block: B:61:0x0166  */
        /* JADX WARN: Code duplicated, block: B:62:0x016e  */
        /* JADX WARN: Code duplicated, block: B:64:0x0176  */
        /* JADX WARN: Code duplicated, block: B:65:0x017e  */
        /* JADX WARN: Code duplicated, block: B:67:0x0186  */
        public final d b(r rVar) {
            int iA;
            int iA2;
            boolean z10;
            String string;
            int i10;
            String str;
            String string2;
            r headers = rVar;
            kotlin.jvm.internal.j.f(headers, "headers");
            int size = headers.size();
            boolean z11 = true;
            boolean z12 = true;
            int i11 = 0;
            String str2 = null;
            boolean z13 = false;
            boolean z14 = false;
            int iV = -1;
            int iV2 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int iV3 = -1;
            int iV4 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            while (i11 < size) {
                String strF = headers.f(i11);
                String strI = headers.i(i11);
                if (kotlin.text.f.A(strF, "Cache-Control", z11)) {
                    if (str2 == null) {
                        str2 = strI;
                    }
                    iA = 0;
                    while (iA < strI.length()) {
                        iA2 = a(strI, "=,;", iA);
                        String strSubstring = strI.substring(iA, iA2);
                        z10 = z11;
                        kotlin.jvm.internal.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = kotlin.text.f.M0(strSubstring).toString();
                        if (iA2 != strI.length()) {
                            i10 = size;
                            if (strI.charAt(iA2) == ',' && strI.charAt(iA2) != ';') {
                                int iD = l9.d.D(strI, iA2 + 1);
                                if (iD >= strI.length() || strI.charAt(iD) != '\"') {
                                    str = strI;
                                    iA = a(str, ",;", iD);
                                    String strSubstring2 = str.substring(iD, iA);
                                    kotlin.jvm.internal.j.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    string2 = kotlin.text.f.M0(strSubstring2).toString();
                                } else {
                                    int i12 = iD + 1;
                                    String str3 = strI;
                                    int iA0 = kotlin.text.f.a0(str3, '\"', i12, false, 4, null);
                                    str = str3;
                                    String strSubstring3 = str.substring(i12, iA0);
                                    kotlin.jvm.internal.j.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                    iA = iA0 + 1;
                                    string2 = strSubstring3;
                                }
                            }
                            if (kotlin.text.f.A("no-cache", string, z10)) {
                                z11 = z10;
                                z13 = z11;
                            } else if (kotlin.text.f.A("no-store", string, z10)) {
                                z11 = z10;
                                z14 = z11;
                            } else {
                                if (kotlin.text.f.A("max-age", string, z10)) {
                                    iV = l9.d.V(string2, -1);
                                } else if (kotlin.text.f.A("s-maxage", string, z10)) {
                                    iV2 = l9.d.V(string2, -1);
                                } else if (kotlin.text.f.A("private", string, z10)) {
                                    z11 = z10;
                                    z15 = z11;
                                } else if (kotlin.text.f.A("public", string, z10)) {
                                    z11 = z10;
                                    z16 = z11;
                                } else if (kotlin.text.f.A("must-revalidate", string, z10)) {
                                    z11 = z10;
                                    z17 = z11;
                                } else if (kotlin.text.f.A("max-stale", string, z10)) {
                                    iV3 = l9.d.V(string2, Api.BaseClientBuilder.API_PRIORITY_OTHER);
                                } else if (kotlin.text.f.A("min-fresh", string, z10)) {
                                    iV4 = l9.d.V(string2, -1);
                                } else if (kotlin.text.f.A("only-if-cached", string, z10)) {
                                    z11 = z10;
                                    z18 = z11;
                                } else if (kotlin.text.f.A("no-transform", string, z10)) {
                                    z11 = z10;
                                    z19 = z11;
                                } else if (kotlin.text.f.A("immutable", string, z10)) {
                                    z11 = z10;
                                    z20 = z11;
                                }
                                z11 = z10;
                            }
                            strI = str;
                            size = i10;
                        } else {
                            i10 = size;
                        }
                        str = strI;
                        iA = iA2 + 1;
                        string2 = null;
                        if (kotlin.text.f.A("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (kotlin.text.f.A("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (kotlin.text.f.A("max-age", string, z10)) {
                                iV = l9.d.V(string2, -1);
                            } else if (kotlin.text.f.A("s-maxage", string, z10)) {
                                iV2 = l9.d.V(string2, -1);
                            } else if (kotlin.text.f.A("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (kotlin.text.f.A("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (kotlin.text.f.A("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (kotlin.text.f.A("max-stale", string, z10)) {
                                iV3 = l9.d.V(string2, Api.BaseClientBuilder.API_PRIORITY_OTHER);
                            } else if (kotlin.text.f.A("min-fresh", string, z10)) {
                                iV4 = l9.d.V(string2, -1);
                            } else if (kotlin.text.f.A("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (kotlin.text.f.A("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (kotlin.text.f.A("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strI = str;
                        size = i10;
                    }
                    i11++;
                    headers = rVar;
                    z11 = z11;
                    size = size;
                } else {
                    if (kotlin.text.f.A(strF, "Pragma", z11)) {
                    }
                    i11++;
                    headers = rVar;
                    z11 = z11;
                    size = size;
                }
                z12 = false;
                iA = 0;
                while (iA < strI.length()) {
                    iA2 = a(strI, "=,;", iA);
                    String strSubstring4 = strI.substring(iA, iA2);
                    z10 = z11;
                    kotlin.jvm.internal.j.e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = kotlin.text.f.M0(strSubstring4).toString();
                    if (iA2 != strI.length()) {
                        i10 = size;
                        if (strI.charAt(iA2) == ',') {
                        }
                        if (kotlin.text.f.A("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (kotlin.text.f.A("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (kotlin.text.f.A("max-age", string, z10)) {
                                iV = l9.d.V(string2, -1);
                            } else if (kotlin.text.f.A("s-maxage", string, z10)) {
                                iV2 = l9.d.V(string2, -1);
                            } else if (kotlin.text.f.A("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (kotlin.text.f.A("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (kotlin.text.f.A("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (kotlin.text.f.A("max-stale", string, z10)) {
                                iV3 = l9.d.V(string2, Api.BaseClientBuilder.API_PRIORITY_OTHER);
                            } else if (kotlin.text.f.A("min-fresh", string, z10)) {
                                iV4 = l9.d.V(string2, -1);
                            } else if (kotlin.text.f.A("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (kotlin.text.f.A("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (kotlin.text.f.A("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strI = str;
                        size = i10;
                    } else {
                        i10 = size;
                    }
                    str = strI;
                    iA = iA2 + 1;
                    string2 = null;
                    if (kotlin.text.f.A("no-cache", string, z10)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (kotlin.text.f.A("no-store", string, z10)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if (kotlin.text.f.A("max-age", string, z10)) {
                            iV = l9.d.V(string2, -1);
                        } else if (kotlin.text.f.A("s-maxage", string, z10)) {
                            iV2 = l9.d.V(string2, -1);
                        } else if (kotlin.text.f.A("private", string, z10)) {
                            z11 = z10;
                            z15 = z11;
                        } else if (kotlin.text.f.A("public", string, z10)) {
                            z11 = z10;
                            z16 = z11;
                        } else if (kotlin.text.f.A("must-revalidate", string, z10)) {
                            z11 = z10;
                            z17 = z11;
                        } else if (kotlin.text.f.A("max-stale", string, z10)) {
                            iV3 = l9.d.V(string2, Api.BaseClientBuilder.API_PRIORITY_OTHER);
                        } else if (kotlin.text.f.A("min-fresh", string, z10)) {
                            iV4 = l9.d.V(string2, -1);
                        } else if (kotlin.text.f.A("only-if-cached", string, z10)) {
                            z11 = z10;
                            z18 = z11;
                        } else if (kotlin.text.f.A("no-transform", string, z10)) {
                            z11 = z10;
                            z19 = z11;
                        } else if (kotlin.text.f.A("immutable", string, z10)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    strI = str;
                    size = i10;
                }
                i11++;
                headers = rVar;
                z11 = z11;
                size = size;
            }
            return new d(z13, z14, iV, iV2, z15, z16, z17, iV3, iV4, z18, z19, z20, !z12 ? null : str2, null);
        }

        private b() {
        }
    }

    public /* synthetic */ d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, kotlin.jvm.internal.f fVar) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }

    public final boolean a() {
        return this.f16029e;
    }

    public final boolean b() {
        return this.f16030f;
    }

    public final int c() {
        return this.f16027c;
    }

    public final int d() {
        return this.f16032h;
    }

    public final int e() {
        return this.f16033i;
    }

    public final boolean f() {
        return this.f16031g;
    }

    public final boolean g() {
        return this.f16025a;
    }

    public final boolean h() {
        return this.f16026b;
    }

    public final boolean i() {
        return this.f16034j;
    }

    public String toString() {
        String str = this.f16037m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f16025a) {
            sb.append("no-cache, ");
        }
        if (this.f16026b) {
            sb.append("no-store, ");
        }
        if (this.f16027c != -1) {
            sb.append("max-age=");
            sb.append(this.f16027c);
            sb.append(", ");
        }
        if (this.f16028d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f16028d);
            sb.append(", ");
        }
        if (this.f16029e) {
            sb.append("private, ");
        }
        if (this.f16030f) {
            sb.append("public, ");
        }
        if (this.f16031g) {
            sb.append("must-revalidate, ");
        }
        if (this.f16032h != -1) {
            sb.append("max-stale=");
            sb.append(this.f16032h);
            sb.append(", ");
        }
        if (this.f16033i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f16033i);
            sb.append(", ");
        }
        if (this.f16034j) {
            sb.append("only-if-cached, ");
        }
        if (this.f16035k) {
            sb.append("no-transform, ");
        }
        if (this.f16036l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "StringBuilder().apply(builderAction).toString()");
        this.f16037m = string;
        return string;
    }

    private d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f16025a = z10;
        this.f16026b = z11;
        this.f16027c = i10;
        this.f16028d = i11;
        this.f16029e = z12;
        this.f16030f = z13;
        this.f16031g = z14;
        this.f16032h = i12;
        this.f16033i = i13;
        this.f16034j = z15;
        this.f16035k = z16;
        this.f16036l = z17;
        this.f16037m = str;
    }
}
