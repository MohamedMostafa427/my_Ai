package kotlin.text;

import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k extends g {
    private static final m8.l e(final String str) {
        return str.length() == 0 ? new m8.l() { // from class: kotlin.text.h
            @Override // m8.l
            public final Object invoke(Object obj) {
                return k.f((String) obj);
            }
        } : new m8.l() { // from class: kotlin.text.i
            @Override // m8.l
            public final Object invoke(Object obj) {
                return k.g(str, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String line) {
        kotlin.jvm.internal.j.f(line, "line");
        return line;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(String str, String line) {
        kotlin.jvm.internal.j.f(line, "line");
        return str + line;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    private static final int h(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (!b.c(str.charAt(i10))) {
                if (i10 == -1) {
                    return str.length();
                }
                return i10;
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    public static final String i(String str, final String indent) {
        kotlin.jvm.internal.j.f(str, "<this>");
        kotlin.jvm.internal.j.f(indent, "indent");
        return t8.g.n(t8.g.o(u.j0(str), new m8.l() { // from class: kotlin.text.j
            @Override // m8.l
            public final Object invoke(Object obj) {
                return k.k(indent, (String) obj);
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ String j(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "    ";
        }
        return i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(String str, String it) {
        kotlin.jvm.internal.j.f(it, "it");
        if (u.d0(it)) {
            return it.length() < str.length() ? str : it;
        }
        return str + it;
    }

    public static final String l(String str, String newIndent) {
        String str2;
        kotlin.jvm.internal.j.f(str, "<this>");
        kotlin.jvm.internal.j.f(newIndent, "newIndent");
        List listK0 = u.k0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK0) {
            if (!u.d0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.k.w(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            arrayList2.add(Integer.valueOf(h((String) obj2)));
        }
        Integer num = (Integer) kotlin.collections.k.X(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listK0.size());
        m8.l lVarE = e(newIndent);
        int iN = kotlin.collections.k.n(listK0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listK0) {
            int i12 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.k.v();
            }
            String str3 = (String) obj3;
            if ((i10 == 0 || i10 == iN) && u.d0(str3)) {
                str3 = null;
            } else {
                String strN0 = w.N0(str3, iIntValue);
                if (strN0 != null && (str2 = (String) lVarE.invoke(strN0)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i10 = i12;
        }
        return ((StringBuilder) kotlin.collections.u.R(arrayList3, new StringBuilder(length), (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : "\n", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? null : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : null)).toString();
    }

    public static final String m(String str, String newIndent, String marginPrefix) {
        String str2;
        String str3;
        kotlin.jvm.internal.j.f(str, "<this>");
        kotlin.jvm.internal.j.f(newIndent, "newIndent");
        kotlin.jvm.internal.j.f(marginPrefix, "marginPrefix");
        if (u.d0(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listK0 = u.k0(str);
        int length = str.length() + (newIndent.length() * listK0.size());
        m8.l lVarE = e(newIndent);
        int iN = kotlin.collections.k.n(listK0);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listK0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.k.v();
            }
            String str4 = (String) obj;
            String strSubstring = null;
            if ((i10 == 0 || i10 == iN) && u.d0(str4)) {
                str2 = marginPrefix;
                str4 = null;
            } else {
                int length2 = str4.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!b.c(str4.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    str2 = marginPrefix;
                } else {
                    int i13 = i12;
                    str2 = marginPrefix;
                    if (r.K(str4, str2, i13, false, 4, null)) {
                        int length3 = str2.length() + i13;
                        kotlin.jvm.internal.j.d(str4, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str4.substring(length3);
                        kotlin.jvm.internal.j.e(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str3 = (String) lVarE.invoke(strSubstring)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
            i10 = i11;
            marginPrefix = str2;
        }
        return ((StringBuilder) kotlin.collections.u.R(arrayList, new StringBuilder(length), (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : "\n", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? null : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : null)).toString();
    }

    public static String n(String str) {
        kotlin.jvm.internal.j.f(str, "<this>");
        return l(str, "");
    }

    public static final String o(String str, String marginPrefix) {
        kotlin.jvm.internal.j.f(str, "<this>");
        kotlin.jvm.internal.j.f(marginPrefix, "marginPrefix");
        return m(str, "", marginPrefix);
    }

    public static /* synthetic */ String p(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return o(str, str2);
    }
}
