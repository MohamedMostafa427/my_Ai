package n9;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import l9.d;
import okhttp3.r;
import okhttp3.x;
import okhttp3.z;
import p9.c;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f15855c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f15856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f15857b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        public final boolean a(z response, x request) {
            k.f(response, "response");
            k.f(request, "request");
            int iF = response.f();
            if (iF != 200 && iF != 410 && iF != 414 && iF != 501 && iF != 203 && iF != 204) {
                if (iF == 307) {
                    if (z.p(response, "Expires", null, 2, null) == null && response.b().c() == -1 && !response.b().b() && !response.b().a()) {
                        return false;
                    }
                } else if (iF != 308 && iF != 404 && iF != 405) {
                    switch (iF) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (z.p(response, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.b().h() || request.b().h()) ? false : true;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: n9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0205b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f15858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x f15859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z f15860c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f15861d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f15862e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f15863f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f15864g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Date f15865h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f15866i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f15867j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f15868k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f15869l;

        public C0205b(long j10, x request, z zVar) {
            k.f(request, "request");
            this.f15858a = j10;
            this.f15859b = request;
            this.f15860c = zVar;
            this.f15869l = -1;
            if (zVar != null) {
                this.f15866i = zVar.c0();
                this.f15867j = zVar.V();
                r rVarX = zVar.x();
                int size = rVarX.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strF = rVarX.f(i10);
                    String strI = rVarX.i(i10);
                    if (kotlin.text.f.A(strF, "Date", true)) {
                        this.f15861d = c.a(strI);
                        this.f15862e = strI;
                    } else if (kotlin.text.f.A(strF, "Expires", true)) {
                        this.f15865h = c.a(strI);
                    } else if (kotlin.text.f.A(strF, "Last-Modified", true)) {
                        this.f15863f = c.a(strI);
                        this.f15864g = strI;
                    } else if (kotlin.text.f.A(strF, "ETag", true)) {
                        this.f15868k = strI;
                    } else if (kotlin.text.f.A(strF, "Age", true)) {
                        this.f15869l = d.V(strI, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f15861d;
            long jMax = date != null ? Math.max(0L, this.f15867j - date.getTime()) : 0L;
            int i10 = this.f15869l;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.f15867j;
            return jMax + (j10 - this.f15866i) + (this.f15858a - j10);
        }

        private final b c() {
            String str;
            if (this.f15860c == null) {
                return new b(this.f15859b, null);
            }
            if (this.f15859b.f() && this.f15860c.n() == null) {
                return new b(this.f15859b, null);
            }
            if (!b.f15855c.a(this.f15860c, this.f15859b)) {
                return new b(this.f15859b, null);
            }
            okhttp3.d dVarB = this.f15859b.b();
            if (dVarB.g() || e(this.f15859b)) {
                return new b(this.f15859b, null);
            }
            okhttp3.d dVarB2 = this.f15860c.b();
            long jA = a();
            long jD = d();
            if (dVarB.c() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(dVarB.c()));
            }
            long millis = 0;
            long millis2 = dVarB.e() != -1 ? TimeUnit.SECONDS.toMillis(dVarB.e()) : 0L;
            if (!dVarB2.f() && dVarB.d() != -1) {
                millis = TimeUnit.SECONDS.toMillis(dVarB.d());
            }
            if (!dVarB2.g()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jD) {
                    z.a aVarF = this.f15860c.F();
                    if (j10 >= jD) {
                        aVarF.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarF.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new b(null, aVarF.c());
                }
            }
            String str2 = this.f15868k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f15863f != null) {
                    str2 = this.f15864g;
                } else {
                    if (this.f15861d == null) {
                        return new b(this.f15859b, null);
                    }
                    str2 = this.f15862e;
                }
                str = "If-Modified-Since";
            }
            r.a aVarG = this.f15859b.e().g();
            k.c(str2);
            aVarG.c(str, str2);
            return new b(this.f15859b.h().d(aVarG.e()).b(), this.f15860c);
        }

        private final long d() {
            z zVar = this.f15860c;
            k.c(zVar);
            okhttp3.d dVarB = zVar.b();
            if (dVarB.c() != -1) {
                return TimeUnit.SECONDS.toMillis(dVarB.c());
            }
            Date date = this.f15865h;
            if (date != null) {
                Date date2 = this.f15861d;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f15867j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f15863f != null && this.f15860c.Z().i().n() == null) {
                Date date3 = this.f15861d;
                long time2 = date3 != null ? date3.getTime() : this.f15866i;
                Date date4 = this.f15863f;
                k.c(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        private final boolean e(x xVar) {
            return (xVar.d("If-Modified-Since") == null && xVar.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            z zVar = this.f15860c;
            k.c(zVar);
            return zVar.b().c() == -1 && this.f15865h == null;
        }

        public final b b() {
            b bVarC = c();
            return (bVarC.b() == null || !this.f15859b.b().i()) ? bVarC : new b(null, null);
        }
    }

    public b(x xVar, z zVar) {
        this.f15856a = xVar;
        this.f15857b = zVar;
    }

    public final z a() {
        return this.f15857b;
    }

    public final x b() {
        return this.f15856a;
    }
}
