package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements Iterable, n8.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f16393c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f16394a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f16395a = new ArrayList(20);

        public final a a(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            b bVar = r.f16393c;
            bVar.d(name);
            bVar.e(value, name);
            c(name, value);
            return this;
        }

        public final a b(String line) {
            kotlin.jvm.internal.j.f(line, "line");
            int iA0 = kotlin.text.f.a0(line, ':', 1, false, 4, null);
            if (iA0 != -1) {
                String strSubstring = line.substring(0, iA0);
                kotlin.jvm.internal.j.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = line.substring(iA0 + 1);
                kotlin.jvm.internal.j.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                c(strSubstring, strSubstring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                c("", line);
                return this;
            }
            String strSubstring3 = line.substring(1);
            kotlin.jvm.internal.j.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
            c("", strSubstring3);
            return this;
        }

        public final a c(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            this.f16395a.add(name);
            this.f16395a.add(kotlin.text.f.M0(value).toString());
            return this;
        }

        public final a d(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            r.f16393c.d(name);
            c(name, value);
            return this;
        }

        public final r e() {
            return new r((String[]) this.f16395a.toArray(new String[0]), null);
        }

        public final List f() {
            return this.f16395a;
        }

        public final a g(String name) {
            kotlin.jvm.internal.j.f(name, "name");
            int i10 = 0;
            while (i10 < this.f16395a.size()) {
                if (kotlin.text.f.A(name, (String) this.f16395a.get(i10), true)) {
                    this.f16395a.remove(i10);
                    this.f16395a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public final a h(String name, String value) {
            kotlin.jvm.internal.j.f(name, "name");
            kotlin.jvm.internal.j.f(value, "value");
            b bVar = r.f16393c;
            bVar.d(name);
            bVar.e(value, name);
            g(name);
            c(name, value);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(l9.d.t("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str, String str2) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(l9.d.t("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i10), str2));
                    sb.append(l9.d.G(str2) ? "" : ": " + str);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iB = g8.c.b(length, 0, -2);
            if (iB > length) {
                return null;
            }
            while (!kotlin.text.f.A(str, strArr[length], true)) {
                if (length == iB) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        public final r g(String... namesAndValues) {
            kotlin.jvm.internal.j.f(namesAndValues, "namesAndValues");
            if (namesAndValues.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr = (String[]) namesAndValues.clone();
            int length = strArr.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr[i11] = kotlin.text.f.M0(str).toString();
            }
            int iB = g8.c.b(0, strArr.length - 1, 2);
            if (iB >= 0) {
                while (true) {
                    String str2 = strArr[i10];
                    String str3 = strArr[i10 + 1];
                    d(str2);
                    e(str3, str2);
                    if (i10 == iB) {
                        break;
                    }
                    i10 += 2;
                }
            }
            return new r(strArr, null);
        }

        private b() {
        }
    }

    public /* synthetic */ r(String[] strArr, kotlin.jvm.internal.f fVar) {
        this(strArr);
    }

    public final String c(String name) {
        kotlin.jvm.internal.j.f(name, "name");
        return f16393c.f(this.f16394a, name);
    }

    public boolean equals(Object obj) {
        return (obj instanceof r) && Arrays.equals(this.f16394a, ((r) obj).f16394a);
    }

    public final String f(int i10) {
        return this.f16394a[i10 * 2];
    }

    public final a g() {
        a aVar = new a();
        kotlin.collections.k.A(aVar.f(), this.f16394a);
        return aVar;
    }

    public final Map h() {
        TreeMap treeMap = new TreeMap(kotlin.text.f.B(kotlin.jvm.internal.n.f15029a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strF = f(i10);
            Locale US = Locale.US;
            kotlin.jvm.internal.j.e(US, "US");
            String lowerCase = strF.toLowerCase(US);
            kotlin.jvm.internal.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(i(i10));
        }
        return treeMap;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f16394a);
    }

    public final String i(int i10) {
        return this.f16394a[(i10 * 2) + 1];
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = z7.g.a(f(i10), i(i10));
        }
        return kotlin.jvm.internal.b.a(pairArr);
    }

    public final List j(String name) {
        kotlin.jvm.internal.j.f(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (kotlin.text.f.A(name, f(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(i(i10));
            }
        }
        if (arrayList == null) {
            return kotlin.collections.k.l();
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        kotlin.jvm.internal.j.e(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f16394a.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strF = f(i10);
            String strI = i(i10);
            sb.append(strF);
            sb.append(": ");
            if (l9.d.G(strF)) {
                strI = "██";
            }
            sb.append(strI);
            sb.append("\n");
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private r(String[] strArr) {
        this.f16394a = strArr;
    }
}
