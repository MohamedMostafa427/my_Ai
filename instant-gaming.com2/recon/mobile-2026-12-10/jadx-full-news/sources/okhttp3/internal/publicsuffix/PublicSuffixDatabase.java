package okhttp3.internal.publicsuffix;

import com.google.firebase.perf.util.Constants;
import j8.b;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.k;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import l9.d;
import s9.j;
import t8.g;
import w9.e;
import w9.i;
import w9.l;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f16323e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f16324f = {42};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List f16325g = k.e("*");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PublicSuffixDatabase f16326h = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f16327a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CountDownLatch f16328b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f16329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f16330d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            int iD;
            boolean z10;
            int iD2;
            int length = bArr.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = (i12 + length) / 2;
                while (i13 > -1 && bArr[i13] != 10) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (bArr[i11] == 10) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        iD = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        iD = d.d(bArr2[i17][i18], Constants.MAX_HOST_LENGTH);
                        z10 = z12;
                    }
                    iD2 = iD - d.d(bArr[i14 + i19], Constants.MAX_HOST_LENGTH);
                    if (iD2 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (bArr2[i17].length != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == bArr2.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (iD2 >= 0) {
                    if (iD2 <= 0) {
                        int i20 = i16 - i19;
                        int length2 = bArr2[i17].length - i18;
                        int length3 = bArr2.length;
                        for (int i21 = i17 + 1; i21 < length3; i21++) {
                            length2 += bArr2[i21].length;
                        }
                        if (length2 >= i20) {
                            if (length2 <= i20) {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                kotlin.jvm.internal.k.e(UTF_8, "UTF_8");
                                return new String(bArr, i14, i16, UTF_8);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                length = i13;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.f16326h;
        }

        private a() {
        }
    }

    private final List b(List list) {
        String str;
        String strB;
        String str2;
        List listL;
        List listL2;
        if (this.f16327a.get() || !this.f16327a.compareAndSet(false, true)) {
            try {
                this.f16328b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (this.f16329c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 < size; i10++) {
            String str3 = (String) list.get(i10);
            Charset UTF_8 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.k.e(UTF_8, "UTF_8");
            byte[] bytes = str3.getBytes(UTF_8);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            str = null;
            if (i11 >= size) {
                strB = null;
                break;
            }
            a aVar = f16323e;
            byte[] bArr2 = this.f16329c;
            if (bArr2 == null) {
                kotlin.jvm.internal.k.u("publicSuffixListBytes");
                bArr2 = null;
            }
            strB = aVar.b(bArr2, bArr, i11);
            if (strB != null) {
                break;
            }
            i11++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                str2 = null;
                break;
            }
            bArr3[i12] = f16324f;
            a aVar2 = f16323e;
            byte[] bArr4 = this.f16329c;
            if (bArr4 == null) {
                kotlin.jvm.internal.k.u("publicSuffixListBytes");
                bArr4 = null;
            }
            String strB2 = aVar2.b(bArr4, bArr3, i12);
            if (strB2 != null) {
                str2 = strB2;
                break;
            }
            i12++;
        }
        if (str2 != null) {
            int i13 = size - 1;
            for (int i14 = 0; i14 < i13; i14++) {
                a aVar3 = f16323e;
                byte[] bArr5 = this.f16330d;
                if (bArr5 == null) {
                    kotlin.jvm.internal.k.u("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                String strB3 = aVar3.b(bArr5, bArr, i14);
                if (strB3 != null) {
                    str = strB3;
                    break;
                }
            }
        }
        if (str != null) {
            return kotlin.text.f.A0('!' + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (strB == null && str2 == null) {
            return f16325g;
        }
        if (strB == null || (listL = kotlin.text.f.A0(strB, new char[]{'.'}, false, 0, 6, null)) == null) {
            listL = k.l();
        }
        if (str2 == null || (listL2 = kotlin.text.f.A0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            listL2 = k.l();
        }
        return listL.size() > listL2.size() ? listL : listL2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, byte[]] */
    private final void d() {
        try {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                e eVarB = l.b(new i(l.e(resourceAsStream)));
                try {
                    ref$ObjectRef.element = eVarB.o0(eVarB.readInt());
                    ref$ObjectRef2.element = eVarB.o0(eVarB.readInt());
                    m mVar = m.f18828a;
                    b.a(eVarB, null);
                    synchronized (this) {
                        T t10 = ref$ObjectRef.element;
                        kotlin.jvm.internal.k.c(t10);
                        this.f16329c = (byte[]) t10;
                        T t11 = ref$ObjectRef2.element;
                        kotlin.jvm.internal.k.c(t11);
                        this.f16330d = (byte[]) t11;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        b.a(eVarB, th);
                        throw th2;
                    }
                }
            }
            this.f16328b.countDown();
        } catch (Throwable th3) {
            this.f16328b.countDown();
            throw th3;
        }
    }

    private final void e() {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z10 = true;
                } catch (IOException e10) {
                    j.f17352a.g().j("Failed to read public suffix list", 5, e10);
                    if (!z10) {
                        return;
                    }
                }
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!z10) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    private final List f(String str) {
        List listA0 = kotlin.text.f.A0(str, new char[]{'.'}, false, 0, 6, null);
        return kotlin.jvm.internal.k.a(k.W(listA0), "") ? k.I(listA0, 1) : listA0;
    }

    public final String c(String domain) {
        int size;
        int size2;
        kotlin.jvm.internal.k.f(domain, "domain");
        String unicodeDomain = IDN.toUnicode(domain);
        kotlin.jvm.internal.k.e(unicodeDomain, "unicodeDomain");
        List listF = f(unicodeDomain);
        List listB = b(listF);
        if (listF.size() == listB.size() && ((String) listB.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listB.get(0)).charAt(0) == '!') {
            size = listF.size();
            size2 = listB.size();
        } else {
            size = listF.size();
            size2 = listB.size() + 1;
        }
        return g.n(g.h(k.E(f(domain)), size - size2), ".", null, null, 0, null, null, 62, null);
    }
}
