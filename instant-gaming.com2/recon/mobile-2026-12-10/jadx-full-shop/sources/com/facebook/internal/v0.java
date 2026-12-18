package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0 f8287a = new v0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f8289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a0 f8290d;

    static {
        String strB = kotlin.jvm.internal.l.b(v0.class).b();
        if (strB == null) {
            strB = "UrlRedirectCache";
        }
        f8288b = strB;
        f8289c = strB + "_Redirect";
    }

    private v0() {
    }

    public static final void a(Uri uri, Uri uri2) {
        if (uri == null || uri2 == null) {
            return;
        }
        OutputStream outputStreamI = null;
        try {
            a0 a0VarB = b();
            String string = uri.toString();
            kotlin.jvm.internal.j.e(string, "fromUri.toString()");
            outputStreamI = a0VarB.i(string, f8289c);
            String string2 = uri2.toString();
            kotlin.jvm.internal.j.e(string2, "toUri.toString()");
            byte[] bytes = string2.getBytes(u8.a.f17677b);
            kotlin.jvm.internal.j.e(bytes, "this as java.lang.String).getBytes(charset)");
            outputStreamI.write(bytes);
        } catch (IOException e10) {
            n0.f8195e.a(LoggingBehavior.CACHE, 4, f8288b, "IOException when accessing cache: " + e10.getMessage());
        } finally {
            y0.j(outputStreamI);
        }
    }

    public static final synchronized a0 b() {
        a0 a0Var;
        try {
            a0Var = f8290d;
            if (a0Var == null) {
                a0Var = new a0(f8288b, new a0.e());
            }
            f8290d = a0Var;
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
        kotlin.jvm.internal.j.e(string, "uri.toString()");
        HashSet hashSet = new HashSet();
        hashSet.add(string);
        try {
            try {
                a0 a0VarB = b();
                InputStream inputStreamF = a0VarB.f(string, f8289c);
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
                            y0.j(inputStreamReader4);
                            String string2 = sb.toString();
                            kotlin.jvm.internal.j.e(string2, "urlBuilder.toString()");
                            if (hashSet.contains(string2)) {
                                if (kotlin.jvm.internal.j.a(string2, string)) {
                                    inputStreamReader = inputStreamReader4;
                                    z10 = true;
                                    break;
                                }
                                n0.f8195e.a(LoggingBehavior.CACHE, 6, f8288b, "A loop detected in UrlRedirectCache");
                                y0.j(inputStreamReader4);
                                return null;
                            }
                            hashSet.add(string2);
                            inputStreamF = a0VarB.f(string2, f8289c);
                            string = string2;
                            inputStreamReader = inputStreamReader4;
                            z10 = true;
                        } catch (IOException e10) {
                            e = e10;
                            inputStreamReader = inputStreamReader4;
                            n0.f8195e.a(LoggingBehavior.CACHE, 4, f8288b, "IOException when accessing cache: " + e.getMessage());
                        } catch (Throwable th) {
                            th = th;
                            inputStreamReader3 = inputStreamReader4;
                            y0.j(inputStreamReader3);
                            throw th;
                        }
                    } catch (IOException e11) {
                        e = e11;
                    }
                }
                if (z10) {
                    Uri uri2 = Uri.parse(string);
                    y0.j(inputStreamReader);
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
        y0.j(inputStreamReader);
        return null;
    }
}
