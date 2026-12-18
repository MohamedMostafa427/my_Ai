package okhttp3.internal.http2;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.common.api.Api;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;
import okio.ByteString;
import w9.e;
import w9.l;
import w9.w;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r9.a[] f16214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f16215c;

    static {
        a aVar = new a();
        f16213a = aVar;
        r9.a aVar2 = new r9.a(r9.a.f17152j, "");
        ByteString byteString = r9.a.f17149g;
        r9.a aVar3 = new r9.a(byteString, FirebasePerformance.HttpMethod.GET);
        r9.a aVar4 = new r9.a(byteString, FirebasePerformance.HttpMethod.POST);
        ByteString byteString2 = r9.a.f17150h;
        r9.a aVar5 = new r9.a(byteString2, "/");
        r9.a aVar6 = new r9.a(byteString2, "/index.html");
        ByteString byteString3 = r9.a.f17151i;
        r9.a aVar7 = new r9.a(byteString3, "http");
        r9.a aVar8 = new r9.a(byteString3, "https");
        ByteString byteString4 = r9.a.f17148f;
        f16214b = new r9.a[]{aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, new r9.a(byteString4, "200"), new r9.a(byteString4, "204"), new r9.a(byteString4, "206"), new r9.a(byteString4, "304"), new r9.a(byteString4, "400"), new r9.a(byteString4, "404"), new r9.a(byteString4, "500"), new r9.a("accept-charset", ""), new r9.a("accept-encoding", "gzip, deflate"), new r9.a("accept-language", ""), new r9.a("accept-ranges", ""), new r9.a("accept", ""), new r9.a("access-control-allow-origin", ""), new r9.a("age", ""), new r9.a("allow", ""), new r9.a("authorization", ""), new r9.a("cache-control", ""), new r9.a("content-disposition", ""), new r9.a("content-encoding", ""), new r9.a("content-language", ""), new r9.a("content-length", ""), new r9.a("content-location", ""), new r9.a("content-range", ""), new r9.a("content-type", ""), new r9.a("cookie", ""), new r9.a("date", ""), new r9.a("etag", ""), new r9.a("expect", ""), new r9.a("expires", ""), new r9.a(Constants.MessagePayloadKeys.FROM, ""), new r9.a("host", ""), new r9.a("if-match", ""), new r9.a("if-modified-since", ""), new r9.a("if-none-match", ""), new r9.a("if-range", ""), new r9.a("if-unmodified-since", ""), new r9.a("last-modified", ""), new r9.a("link", ""), new r9.a(FirebaseAnalytics.Param.LOCATION, ""), new r9.a("max-forwards", ""), new r9.a("proxy-authenticate", ""), new r9.a("proxy-authorization", ""), new r9.a("range", ""), new r9.a("referer", ""), new r9.a("refresh", ""), new r9.a("retry-after", ""), new r9.a("server", ""), new r9.a("set-cookie", ""), new r9.a("strict-transport-security", ""), new r9.a("transfer-encoding", ""), new r9.a("user-agent", ""), new r9.a("vary", ""), new r9.a("via", ""), new r9.a("www-authenticate", "")};
        f16215c = aVar.d();
    }

    private a() {
    }

    private final Map d() {
        r9.a[] aVarArr = f16214b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(aVarArr.length);
        int length = aVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            r9.a[] aVarArr2 = f16214b;
            if (!linkedHashMap.containsKey(aVarArr2[i10].f17153a)) {
                linkedHashMap.put(aVarArr2[i10].f17153a, Integer.valueOf(i10));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        k.e(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final ByteString a(ByteString name) throws IOException {
        k.f(name, "name");
        int iT = name.t();
        for (int i10 = 0; i10 < iT; i10++) {
            byte bD = name.d(i10);
            if (65 <= bD && bD < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.w());
            }
        }
        return name;
    }

    public final Map b() {
        return f16215c;
    }

    public final r9.a[] c() {
        return f16214b;
    }

    /* JADX INFO: renamed from: okhttp3.internal.http2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class C0211a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f16218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e f16219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public r9.a[] f16220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16221f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f16222g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f16223h;

        public C0211a(w source, int i10, int i11) {
            k.f(source, "source");
            this.f16216a = i10;
            this.f16217b = i11;
            this.f16218c = new ArrayList();
            this.f16219d = l.b(source);
            r9.a[] aVarArr = new r9.a[8];
            this.f16220e = aVarArr;
            this.f16221f = aVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.f16217b;
            int i11 = this.f16223h;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private final void b() {
            kotlin.collections.e.u(this.f16220e, null, 0, 0, 6, null);
            this.f16221f = this.f16220e.length - 1;
            this.f16222g = 0;
            this.f16223h = 0;
        }

        private final int c(int i10) {
            return this.f16221f + 1 + i10;
        }

        private final int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f16220e.length;
                while (true) {
                    length--;
                    i11 = this.f16221f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    r9.a aVar = this.f16220e[length];
                    k.c(aVar);
                    int i13 = aVar.f17155c;
                    i10 -= i13;
                    this.f16223h -= i13;
                    this.f16222g--;
                    i12++;
                }
                r9.a[] aVarArr = this.f16220e;
                System.arraycopy(aVarArr, i11 + 1, aVarArr, i11 + 1 + i12, this.f16222g);
                this.f16221f += i12;
            }
            return i12;
        }

        private final ByteString f(int i10) throws IOException {
            if (h(i10)) {
                return a.f16213a.c()[i10].f17153a;
            }
            int iC = c(i10 - a.f16213a.c().length);
            if (iC >= 0) {
                r9.a[] aVarArr = this.f16220e;
                if (iC < aVarArr.length) {
                    r9.a aVar = aVarArr[iC];
                    k.c(aVar);
                    return aVar.f17153a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void g(int i10, r9.a aVar) {
            this.f16218c.add(aVar);
            int i11 = aVar.f17155c;
            if (i10 != -1) {
                r9.a aVar2 = this.f16220e[c(i10)];
                k.c(aVar2);
                i11 -= aVar2.f17155c;
            }
            int i12 = this.f16217b;
            if (i11 > i12) {
                b();
                return;
            }
            int iD = d((this.f16223h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f16222g + 1;
                r9.a[] aVarArr = this.f16220e;
                if (i13 > aVarArr.length) {
                    r9.a[] aVarArr2 = new r9.a[aVarArr.length * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.f16221f = this.f16220e.length - 1;
                    this.f16220e = aVarArr2;
                }
                int i14 = this.f16221f;
                this.f16221f = i14 - 1;
                this.f16220e[i14] = aVar;
                this.f16222g++;
            } else {
                this.f16220e[i10 + c(i10) + iD] = aVar;
            }
            this.f16223h += i11;
        }

        private final boolean h(int i10) {
            return i10 >= 0 && i10 <= a.f16213a.c().length - 1;
        }

        private final int i() {
            return l9.d.d(this.f16219d.readByte(), com.google.firebase.perf.util.Constants.MAX_HOST_LENGTH);
        }

        private final void l(int i10) throws IOException {
            if (h(i10)) {
                this.f16218c.add(a.f16213a.c()[i10]);
                return;
            }
            int iC = c(i10 - a.f16213a.c().length);
            if (iC >= 0) {
                r9.a[] aVarArr = this.f16220e;
                if (iC < aVarArr.length) {
                    List list = this.f16218c;
                    r9.a aVar = aVarArr[iC];
                    k.c(aVar);
                    list.add(aVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void n(int i10) {
            g(-1, new r9.a(f(i10), j()));
        }

        private final void o() {
            g(-1, new r9.a(a.f16213a.a(j()), j()));
        }

        private final void p(int i10) throws IOException {
            this.f16218c.add(new r9.a(f(i10), j()));
        }

        private final void q() throws IOException {
            this.f16218c.add(new r9.a(a.f16213a.a(j()), j()));
        }

        public final List e() {
            List listK0 = kotlin.collections.k.k0(this.f16218c);
            this.f16218c.clear();
            return listK0;
        }

        public final ByteString j() {
            int i10 = i();
            boolean z10 = (i10 & 128) == 128;
            long jM = m(i10, 127);
            if (!z10) {
                return this.f16219d.u(jM);
            }
            w9.c cVar = new w9.c();
            r9.e.f17198a.b(this.f16219d, jM, cVar);
            return cVar.E();
        }

        public final void k() throws IOException {
            while (!this.f16219d.H()) {
                int iD = l9.d.d(this.f16219d.readByte(), com.google.firebase.perf.util.Constants.MAX_HOST_LENGTH);
                if (iD == 128) {
                    throw new IOException("index == 0");
                }
                if ((iD & 128) == 128) {
                    l(m(iD, 127) - 1);
                } else if (iD == 64) {
                    o();
                } else if ((iD & 64) == 64) {
                    n(m(iD, 63) - 1);
                } else if ((iD & 32) == 32) {
                    int iM = m(iD, 31);
                    this.f16217b = iM;
                    if (iM < 0 || iM > this.f16216a) {
                        throw new IOException("Invalid dynamic table size update " + this.f16217b);
                    }
                    a();
                } else if (iD == 16 || iD == 0) {
                    q();
                } else {
                    p(m(iD, 15) - 1);
                }
            }
        }

        public final int m(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int i14 = i();
                if ((i14 & 128) == 0) {
                    return i11 + (i14 << i13);
                }
                i11 += (i14 & 127) << i13;
                i13 += 7;
            }
        }

        public /* synthetic */ C0211a(w wVar, int i10, int i11, int i12, f fVar) {
            this(wVar, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f16225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w9.c f16226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f16227d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16228e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f16229f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public r9.a[] f16230g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f16231h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f16232i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f16233j;

        public b(int i10, boolean z10, w9.c out) {
            k.f(out, "out");
            this.f16224a = i10;
            this.f16225b = z10;
            this.f16226c = out;
            this.f16227d = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f16229f = i10;
            r9.a[] aVarArr = new r9.a[8];
            this.f16230g = aVarArr;
            this.f16231h = aVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.f16229f;
            int i11 = this.f16233j;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    c(i11 - i10);
                }
            }
        }

        private final void b() {
            kotlin.collections.e.u(this.f16230g, null, 0, 0, 6, null);
            this.f16231h = this.f16230g.length - 1;
            this.f16232i = 0;
            this.f16233j = 0;
        }

        private final int c(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f16230g.length;
                while (true) {
                    length--;
                    i11 = this.f16231h;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    r9.a aVar = this.f16230g[length];
                    k.c(aVar);
                    i10 -= aVar.f17155c;
                    int i13 = this.f16233j;
                    r9.a aVar2 = this.f16230g[length];
                    k.c(aVar2);
                    this.f16233j = i13 - aVar2.f17155c;
                    this.f16232i--;
                    i12++;
                }
                r9.a[] aVarArr = this.f16230g;
                System.arraycopy(aVarArr, i11 + 1, aVarArr, i11 + 1 + i12, this.f16232i);
                r9.a[] aVarArr2 = this.f16230g;
                int i14 = this.f16231h;
                Arrays.fill(aVarArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.f16231h += i12;
            }
            return i12;
        }

        private final void d(r9.a aVar) {
            int i10 = aVar.f17155c;
            int i11 = this.f16229f;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.f16233j + i10) - i11);
            int i12 = this.f16232i + 1;
            r9.a[] aVarArr = this.f16230g;
            if (i12 > aVarArr.length) {
                r9.a[] aVarArr2 = new r9.a[aVarArr.length * 2];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.f16231h = this.f16230g.length - 1;
                this.f16230g = aVarArr2;
            }
            int i13 = this.f16231h;
            this.f16231h = i13 - 1;
            this.f16230g[i13] = aVar;
            this.f16232i++;
            this.f16233j += i10;
        }

        public final void e(int i10) {
            this.f16224a = i10;
            int iMin = Math.min(i10, 16384);
            int i11 = this.f16229f;
            if (i11 == iMin) {
                return;
            }
            if (iMin < i11) {
                this.f16227d = Math.min(this.f16227d, iMin);
            }
            this.f16228e = true;
            this.f16229f = iMin;
            a();
        }

        public final void f(ByteString data) {
            k.f(data, "data");
            if (this.f16225b) {
                r9.e eVar = r9.e.f17198a;
                if (eVar.d(data) < data.t()) {
                    w9.c cVar = new w9.c();
                    eVar.c(data, cVar);
                    ByteString byteStringE = cVar.E();
                    h(byteStringE.t(), 127, 128);
                    this.f16226c.t0(byteStringE);
                    return;
                }
            }
            h(data.t(), 127, 0);
            this.f16226c.t0(data);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        public final void g(List headerBlock) {
            int length;
            int length2;
            k.f(headerBlock, "headerBlock");
            if (this.f16228e) {
                int i10 = this.f16227d;
                if (i10 < this.f16229f) {
                    h(i10, 31, 32);
                }
                this.f16228e = false;
                this.f16227d = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                h(this.f16229f, 31, 32);
            }
            int size = headerBlock.size();
            for (int i11 = 0; i11 < size; i11++) {
                r9.a aVar = (r9.a) headerBlock.get(i11);
                ByteString byteStringV = aVar.f17153a.v();
                ByteString byteString = aVar.f17154b;
                a aVar2 = a.f16213a;
                Integer num = (Integer) aVar2.b().get(byteStringV);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (k.a(aVar2.c()[iIntValue].f17154b, byteString)) {
                        length = length2;
                    } else if (k.a(aVar2.c()[length2].f17154b, byteString)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.f16230g.length;
                    for (int i12 = this.f16231h + 1; i12 < length3; i12++) {
                        r9.a aVar3 = this.f16230g[i12];
                        k.c(aVar3);
                        if (k.a(aVar3.f17153a, byteStringV)) {
                            r9.a aVar4 = this.f16230g[i12];
                            k.c(aVar4);
                            if (k.a(aVar4.f17154b, byteString)) {
                                length2 = a.f16213a.c().length + (i12 - this.f16231h);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.f16231h) + a.f16213a.c().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.f16226c.writeByte(64);
                    f(byteStringV);
                    f(byteString);
                    d(aVar);
                } else if (!byteStringV.u(r9.a.f17147e) || k.a(r9.a.f17152j, byteStringV)) {
                    h(length, 63, 64);
                    f(byteString);
                    d(aVar);
                } else {
                    h(length, 15, 0);
                    f(byteString);
                }
            }
        }

        public final void h(int i10, int i11, int i12) {
            if (i10 < i11) {
                this.f16226c.writeByte(i10 | i12);
                return;
            }
            this.f16226c.writeByte(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.f16226c.writeByte(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.f16226c.writeByte(i13);
        }

        public /* synthetic */ b(int i10, boolean z10, w9.c cVar, int i11, f fVar) {
            this((i11 & 1) != 0 ? BlockstoreClient.MAX_SIZE : i10, (i11 & 2) != 0 ? true : z10, cVar);
        }
    }
}
