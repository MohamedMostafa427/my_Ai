package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f8268a = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f8270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a0 f8271d;

    static {
        String strB = kotlin.jvm.internal.m.b(t0.class).b();
        if (strB == null) {
            strB = "UrlRedirectCache";
        }
        f8269b = strB;
        f8270c = strB + "_Redirect";
    }

    private t0() {
    }

    public static final void a(Uri uri, Uri uri2) {
        if (uri == null || uri2 == null) {
            return;
        }
        OutputStream outputStreamI = null;
        try {
            a0 a0VarB = b();
            String string = uri.toString();
            kotlin.jvm.internal.k.e(string, "fromUri.toString()");
            outputStreamI = a0VarB.i(string, f8270c);
            String string2 = uri2.toString();
            kotlin.jvm.internal.k.e(string2, "toUri.toString()");
            byte[] bytes = string2.getBytes(u8.a.f17662b);
            kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
            outputStreamI.write(bytes);
        } catch (IOException e10) {
            m0.f8180e.a(LoggingBehavior.CACHE, 4, f8269b, "IOException when accessing cache: " + e10.getMessage());
        } finally {
            w0.j(outputStreamI);
        }
    }

    public static final synchronized a0 b() {
        a0 a0Var;
        try {
            a0Var = f8271d;
            if (a0Var == null) {
                a0Var = new a0(f8269b, new a0.e());
            }
            f8271d = a0Var;
        } catch (Throwable th) {
            throw th;
        }
        return a0Var;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0083: MOVE (r0 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:132), block:B:29:0x0083 */
    public static final Uri c(Uri uri) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        InputStreamReader inputStreamReader3 = null;
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        kotlin.jvm.internal.k.e(string, "uri.toString()");
        HashSet hashSet = new HashSet();
        hashSet.add(string);
        try {
            try {
                a0 a0VarB = b();
                InputStream inputStreamF = a0VarB.f(string, f8270c);
                inputStreamReader = null;
                boolean z10 = false;
                while (inputStreamF != null) {
                    try {
                        InputStreamReader inputStreamReader4 = new InputStreamReader(inputStreamF);
                        try {
                            char[] cArr = new char[128];
                            StringBuilder sb = new StringBuilder();
                            for (int i10 = inputStreamReader4.read(cArr, 0, 128); i10 > 0; i10 = inputStreamReader4.read(cArr, 0, 128)) {
                                sb.append(cArr, 0, i10);
                            }
                            w0.j(inputStreamReader4);
                            String string2 = sb.toString();
                            kotlin.jvm.internal.k.e(string2, "urlBuilder.toString()");
                            if (hashSet.contains(string2)) {
                                if (kotlin.jvm.internal.k.a(string2, string)) {
                                    inputStreamReader = inputStreamReader4;
                                    z10 = true;
                                    break;
                                }
                                m0.f8180e.a(LoggingBehavior.CACHE, 6, f8269b, "A loop detected in UrlRedirectCache");
                                w0.j(inputStreamReader4);
                                return null;
                            }
                            hashSet.add(string2);
                            inputStreamF = a0VarB.f(string2, f8270c);
                            string = string2;
                            inputStreamReader = inputStreamReader4;
                            z10 = true;
                        } catch (IOException e10) {
                            e = e10;
                            inputStreamReader = inputStreamReader4;
                            m0.f8180e.a(LoggingBehavior.CACHE, 4, f8269b, "IOException when accessing cache: " + e.getMessage());
                        } catch (Throwable th) {
                            th = th;
                            inputStreamReader3 = inputStreamReader4;
                            w0.j(inputStreamReader3);
                            throw th;
                        }
                    } catch (IOException e11) {
                        e = e11;
                    }
                }
                if (z10) {
                    Uri uri2 = Uri.parse(string);
                    w0.j(inputStreamReader);
                    return uri2;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader3 = inputStreamReader2;
            }
        } catch (IOException e12) {
            e = e12;
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
        w0.j(inputStreamReader);
        return null;
    }
}
