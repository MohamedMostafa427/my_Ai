package p9;

import com.google.firebase.perf.FirebasePerformance;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.w;
import okhttp3.l;
import okhttp3.m;
import okhttp3.r;
import okhttp3.s;
import okhttp3.z;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ByteString f16660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ByteString f16661b;

    static {
        ByteString.a aVar = ByteString.f16535e;
        f16660a = aVar.c("\"\\");
        f16661b = aVar.c("\t ,=");
    }

    public static final List a(r rVar, String headerName) {
        kotlin.jvm.internal.j.f(rVar, "<this>");
        kotlin.jvm.internal.j.f(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = rVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (kotlin.text.f.A(headerName, rVar.f(i10), true)) {
                try {
                    c(new w9.c().S(rVar.i(i10)), arrayList);
                } catch (EOFException e10) {
                    s9.j.f17368a.g().j("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(z zVar) {
        kotlin.jvm.internal.j.f(zVar, "<this>");
        if (kotlin.jvm.internal.j.a(zVar.Z().g(), FirebasePerformance.HttpMethod.HEAD)) {
            return false;
        }
        int iF = zVar.f();
        return (((iF >= 100 && iF < 200) || iF == 204 || iF == 304) && l9.d.v(zVar) == -1 && !kotlin.text.f.A("chunked", z.p(zVar, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[EDGE_INSN: B:59:0x00bc->B:48:0x00bc BREAK  A[LOOP:2: B:22:0x0073->B:47:0x00ba], SYNTHETIC] */
    private static final void c(w9.c cVar, List list) {
        String strE;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(cVar);
                    strE2 = e(cVar);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(cVar);
                String strE3 = e(cVar);
                if (strE3 == null) {
                    if (cVar.H()) {
                        list.add(new okhttp3.g(strE2, w.h()));
                        return;
                    }
                    return;
                }
                int iK = l9.d.K(cVar, (byte) 61);
                boolean zG2 = g(cVar);
                if (zG || !(zG2 || cVar.H())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iK2 = iK + l9.d.K(cVar, (byte) 61);
                    while (true) {
                        if (strE3 != null) {
                            if (iK2 != 0) {
                                break;
                                break;
                            }
                            if (iK2 <= 1) {
                                return;
                            }
                            if (h(cVar, (byte) 34)) {
                                strE = d(cVar);
                            } else {
                                strE = e(cVar);
                            }
                            if (strE != null) {
                                return;
                            }
                            if (g(cVar)) {
                            }
                            strE3 = null;
                        } else {
                            strE3 = e(cVar);
                            if (!g(cVar)) {
                                iK2 = l9.d.K(cVar, (byte) 61);
                                if (iK2 != 0) {
                                    break;
                                }
                                if (iK2 <= 1 || g(cVar)) {
                                    return;
                                }
                                if (h(cVar, (byte) 34)) {
                                    strE = d(cVar);
                                } else {
                                    strE = e(cVar);
                                }
                                if (strE != null || ((String) linkedHashMap.put(strE3, strE)) != null) {
                                    return;
                                }
                                if (g(cVar) && !cVar.H()) {
                                    return;
                                } else {
                                    strE3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new okhttp3.g(strE2, linkedHashMap));
                    strE2 = strE3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strE3 + kotlin.text.f.D("=", iK));
                    kotlin.jvm.internal.j.e(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    list.add(new okhttp3.g(strE2, mapSingletonMap));
                }
            }
        }
    }

    private static final String d(w9.c cVar) {
        if (cVar.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        w9.c cVar2 = new w9.c();
        while (true) {
            long jX = cVar.x(f16660a);
            if (jX == -1) {
                return null;
            }
            if (cVar.o(jX) == 34) {
                cVar2.r0(cVar, jX);
                cVar.readByte();
                return cVar2.Z();
            }
            if (cVar.size() == jX + 1) {
                return null;
            }
            cVar2.r0(cVar, jX);
            cVar.readByte();
            cVar2.r0(cVar, 1L);
        }
    }

    private static final String e(w9.c cVar) {
        long jX = cVar.x(f16661b);
        if (jX == -1) {
            jX = cVar.size();
        }
        if (jX != 0) {
            return cVar.c0(jX);
        }
        return null;
    }

    public static final void f(m mVar, s url, r headers) {
        kotlin.jvm.internal.j.f(mVar, "<this>");
        kotlin.jvm.internal.j.f(url, "url");
        kotlin.jvm.internal.j.f(headers, "headers");
        if (mVar == m.f16378b) {
            return;
        }
        List listE = l.f16363j.e(url, headers);
        if (listE.isEmpty()) {
            return;
        }
        mVar.a(url, listE);
    }

    private static final boolean g(w9.c cVar) {
        boolean z10 = false;
        while (!cVar.H()) {
            byte bO = cVar.o(0L);
            if (bO == 44) {
                cVar.readByte();
                z10 = true;
            } else {
                if (bO != 32 && bO != 9) {
                    break;
                }
                cVar.readByte();
            }
        }
        return z10;
    }

    private static final boolean h(w9.c cVar, byte b10) {
        return !cVar.H() && cVar.o(0L) == b10;
    }
}
