package a3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f163d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map f165e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f166a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f167b = f165e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f168c = true;

        static {
            String strG = g();
            f164d = strG;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strG)) {
                map.put("User-Agent", Collections.singletonList(new b(strG)));
            }
            f165e = Collections.unmodifiableMap(map);
        }

        private Map d() {
            HashMap map = new HashMap(this.f167b.size());
            for (Map.Entry entry : this.f167b.entrySet()) {
                map.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.f166a) {
                this.f166a = false;
                this.f167b = d();
            }
        }

        private List f(String str) {
            List list = (List) this.f167b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f167b.put(str, arrayList);
            return arrayList;
        }

        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public a a(String str, j jVar) {
            if (this.f168c && "User-Agent".equalsIgnoreCase(str)) {
                return h(str, jVar);
            }
            e();
            f(str).add(jVar);
            return this;
        }

        public a b(String str, String str2) {
            return a(str, new b(str2));
        }

        public k c() {
            this.f166a = true;
            return new k(this.f167b);
        }

        public a h(String str, j jVar) {
            e();
            if (jVar == null) {
                this.f167b.remove(str);
            } else {
                List listF = f(str);
                listF.clear();
                listF.add(jVar);
            }
            if (this.f168c && "User-Agent".equalsIgnoreCase(str)) {
                this.f168c = false;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f169a;

        b(String str) {
            this.f169a = str;
        }

        @Override // a3.j
        public String a() {
            return this.f169a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f169a.equals(((b) obj).f169a);
            }
            return false;
        }

        public int hashCode() {
            return this.f169a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f169a + "'}";
        }
    }

    k(Map map) {
        this.f162c = Collections.unmodifiableMap(map);
    }

    private String b(List list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strA = ((j) list.get(i10)).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i10 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map c() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f162c.entrySet()) {
            String strB = b((List) entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put((String) entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // a3.i
    public Map a() {
        if (this.f163d == null) {
            synchronized (this) {
                try {
                    if (this.f163d == null) {
                        this.f163d = Collections.unmodifiableMap(c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f163d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f162c.equals(((k) obj).f162c);
        }
        return false;
    }

    public int hashCode() {
        return this.f162c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f162c + '}';
    }
}
