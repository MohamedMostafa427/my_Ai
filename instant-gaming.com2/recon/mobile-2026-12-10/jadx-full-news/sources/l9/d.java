package l9;

import a8.i;
import com.google.android.gms.common.api.Api;
import com.google.firebase.perf.util.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import kotlin.text.Regex;
import kotlin.text.f;
import okhttp3.a0;
import okhttp3.q;
import okhttp3.r;
import okhttp3.s;
import okhttp3.w;
import okhttp3.y;
import okhttp3.z;
import okio.ByteString;
import r8.g;
import w9.e;
import w9.o;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f15523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f15524b = r.f16377c.g(new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f15525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f15526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final o f15527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TimeZone f15528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Regex f15529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f15530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f15531i;

    static {
        byte[] bArr = new byte[0];
        f15523a = bArr;
        f15525c = a0.a.c(a0.f15995a, bArr, null, 1, null);
        f15526d = y.a.g(y.f16487a, bArr, null, 0, 0, 7, null);
        o.a aVar = o.f18063h;
        ByteString.a aVar2 = ByteString.f16519e;
        f15527e = aVar.d(aVar2.a("efbbbf"), aVar2.a("feff"), aVar2.a("fffe"), aVar2.a("0000ffff"), aVar2.a("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        k.c(timeZone);
        f15528f = timeZone;
        f15529g = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f15530h = false;
        String name = w.class.getName();
        k.e(name, "OkHttpClient::class.java.name");
        f15531i = f.v0(f.u0(name, "okhttp3."), "Client");
    }

    public static /* synthetic */ int A(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return z(str, i10, i11);
    }

    public static final int B(String str, int i10, int i11) {
        k.f(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
                if (i12 != i10) {
                    i12--;
                }
            }
        }
        return i10;
    }

    public static /* synthetic */ int C(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return B(str, i10, i11);
    }

    public static final int D(String str, int i10) {
        k.f(str, "<this>");
        int length = str.length();
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static final String[] E(String[] strArr, String[] other, Comparator comparator) {
        k.f(strArr, "<this>");
        k.f(other, "other");
        k.f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean F(Socket socket, e source) {
        k.f(socket, "<this>");
        k.f(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !source.H();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean G(String name) {
        k.f(name, "name");
        return f.A(name, "Authorization", true) || f.A(name, "Cookie", true) || f.A(name, "Proxy-Authorization", true) || f.A(name, "Set-Cookie", true);
    }

    public static final int H(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    public static final Charset I(e eVar, Charset charset) {
        k.f(eVar, "<this>");
        k.f(charset, "default");
        int iC = eVar.C(f15527e);
        if (iC == -1) {
            return charset;
        }
        if (iC == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            k.e(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iC == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            k.e(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iC == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            k.e(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iC == 3) {
            return u8.a.f17661a.a();
        }
        if (iC == 4) {
            return u8.a.f17661a.b();
        }
        throw new AssertionError();
    }

    public static final int J(e eVar) {
        k.f(eVar, "<this>");
        return d(eVar.readByte(), Constants.MAX_HOST_LENGTH) | (d(eVar.readByte(), Constants.MAX_HOST_LENGTH) << 16) | (d(eVar.readByte(), Constants.MAX_HOST_LENGTH) << 8);
    }

    public static final int K(w9.c cVar, byte b10) {
        k.f(cVar, "<this>");
        int i10 = 0;
        while (!cVar.H() && cVar.o(0L) == b10) {
            i10++;
            cVar.readByte();
        }
        return i10;
    }

    public static final boolean L(w9.w wVar, int i10, TimeUnit timeUnit) {
        k.f(wVar, "<this>");
        k.f(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = wVar.i().e() ? wVar.i().c() - jNanoTime : Long.MAX_VALUE;
        wVar.i().d(Math.min(jC, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            w9.c cVar = new w9.c();
            while (wVar.h0(cVar, 8192L) != -1) {
                cVar.d();
            }
            if (jC == Long.MAX_VALUE) {
                wVar.i().a();
                return true;
            }
            wVar.i().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                wVar.i().a();
                return false;
            }
            wVar.i().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                wVar.i().a();
            } else {
                wVar.i().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final ThreadFactory M(final String name, final boolean z10) {
        k.f(name, "name");
        return new ThreadFactory() { // from class: l9.c
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return d.N(name, z10, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread N(String name, boolean z10, Runnable runnable) {
        k.f(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(z10);
        return thread;
    }

    public static final List O(r rVar) {
        k.f(rVar, "<this>");
        r8.f fVarK = g.k(0, rVar.size());
        ArrayList arrayList = new ArrayList(kotlin.collections.k.w(fVarK, 10));
        Iterator it = fVarK.iterator();
        while (it.hasNext()) {
            int iNextInt = ((i) it).nextInt();
            arrayList.add(new r9.a(rVar.f(iNextInt), rVar.i(iNextInt)));
        }
        return arrayList;
    }

    public static final r P(List list) {
        k.f(list, "<this>");
        r.a aVar = new r.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r9.a aVar2 = (r9.a) it.next();
            aVar.c(aVar2.a().w(), aVar2.b().w());
        }
        return aVar.e();
    }

    public static final String Q(s sVar, boolean z10) {
        String strH;
        k.f(sVar, "<this>");
        if (f.R(sVar.h(), ":", false, 2, null)) {
            strH = '[' + sVar.h() + ']';
        } else {
            strH = sVar.h();
        }
        if (!z10 && sVar.m() == s.f16380k.c(sVar.q())) {
            return strH;
        }
        return strH + ':' + sVar.m();
    }

    public static /* synthetic */ String R(s sVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return Q(sVar, z10);
    }

    public static final List S(List list) {
        k.f(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(kotlin.collections.k.m0(list));
        k.e(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final Map T(Map map) {
        k.f(map, "<this>");
        if (map.isEmpty()) {
            return kotlin.collections.w.h();
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        k.e(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return mapUnmodifiableMap;
    }

    public static final long U(String str, long j10) {
        k.f(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final int V(String str, int i10) {
        if (str != null) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 > 2147483647L) {
                    return Api.BaseClientBuilder.API_PRIORITY_OTHER;
                }
                if (j10 < 0) {
                    return 0;
                }
                return (int) j10;
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public static final String W(String str, int i10, int i11) {
        k.f(str, "<this>");
        int iZ = z(str, i10, i11);
        String strSubstring = str.substring(iZ, B(str, iZ, i11));
        k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String X(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return W(str, i10, i11);
    }

    public static final Throwable Y(Exception exc, List suppressed) {
        k.f(exc, "<this>");
        k.f(suppressed, "suppressed");
        Iterator it = suppressed.iterator();
        while (it.hasNext()) {
            z7.a.a(exc, (Exception) it.next());
        }
        return exc;
    }

    public static final void Z(w9.d dVar, int i10) {
        k.f(dVar, "<this>");
        dVar.writeByte((i10 >>> 16) & Constants.MAX_HOST_LENGTH);
        dVar.writeByte((i10 >>> 8) & Constants.MAX_HOST_LENGTH);
        dVar.writeByte(i10 & Constants.MAX_HOST_LENGTH);
    }

    public static final void c(List list, Object obj) {
        k.f(list, "<this>");
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    public static final int d(byte b10, int i10) {
        return b10 & i10;
    }

    public static final int e(short s10, int i10) {
        return s10 & i10;
    }

    public static final long f(int i10, long j10) {
        return ((long) i10) & j10;
    }

    public static final q.c g(final q qVar) {
        k.f(qVar, "<this>");
        return new q.c() { // from class: l9.b
            @Override // okhttp3.q.c
            public final q a(okhttp3.e eVar) {
                return d.h(qVar, eVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q h(q this_asFactory, okhttp3.e it) {
        k.f(this_asFactory, "$this_asFactory");
        k.f(it, "it");
        return this_asFactory;
    }

    public static final boolean i(String str) {
        k.f(str, "<this>");
        return f15529g.c(str);
    }

    public static final boolean j(s sVar, s other) {
        k.f(sVar, "<this>");
        k.f(other, "other");
        return k.a(sVar.h(), other.h()) && sVar.m() == other.m() && k.a(sVar.q(), other.q());
    }

    public static final int k(String name, long j10, TimeUnit timeUnit) {
        k.f(name, "name");
        if (j10 < 0) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException((name + " too large.").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((name + " too small.").toString());
    }

    public static final void l(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void m(Closeable closeable) {
        k.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void n(Socket socket) {
        k.f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!k.a(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] o(String[] strArr, String value) {
        k.f(strArr, "<this>");
        k.f(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        k.e(objArrCopyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[kotlin.collections.e.G(strArr2)] = value;
        return strArr2;
    }

    public static final int p(String str, char c10, int i10, int i11) {
        k.f(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int q(String str, String delimiters, int i10, int i11) {
        k.f(str, "<this>");
        k.f(delimiters, "delimiters");
        while (i10 < i11) {
            if (f.Q(delimiters, str.charAt(i10), false, 2, null)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int r(String str, char c10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return p(str, c10, i10, i11);
    }

    public static final boolean s(w9.w wVar, int i10, TimeUnit timeUnit) {
        k.f(wVar, "<this>");
        k.f(timeUnit, "timeUnit");
        try {
            return L(wVar, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String t(String format, Object... args) {
        k.f(format, "format");
        k.f(args, "args");
        kotlin.jvm.internal.o oVar = kotlin.jvm.internal.o.f15013a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        k.e(str, "format(locale, format, *args)");
        return str;
    }

    public static final boolean u(String[] strArr, String[] strArr2, Comparator comparator) {
        k.f(strArr, "<this>");
        k.f(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator itA = kotlin.jvm.internal.b.a(strArr2);
                while (itA.hasNext()) {
                    if (comparator.compare(str, (String) itA.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long v(z zVar) {
        k.f(zVar, "<this>");
        String strC = zVar.x().c("Content-Length");
        if (strC != null) {
            return U(strC, -1L);
        }
        return -1L;
    }

    public static final List w(Object... elements) {
        k.f(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(kotlin.collections.k.o(Arrays.copyOf(objArr, objArr.length)));
        k.e(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int x(String[] strArr, String value, Comparator comparator) {
        k.f(strArr, "<this>");
        k.f(value, "value");
        k.f(comparator, "comparator");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], value) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int y(String str) {
        k.f(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (k.g(cCharAt, 31) <= 0 || k.g(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int z(String str, int i10, int i11) {
        k.f(str, "<this>");
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }
}
