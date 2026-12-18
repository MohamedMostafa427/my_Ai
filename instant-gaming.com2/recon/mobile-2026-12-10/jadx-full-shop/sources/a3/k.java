package a3;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f159d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map f161e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f162a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f163b = f161e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f164c = true;

        static {
            String strB = b();
            f160d = strB;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strB)) {
                map.put("User-Agent", Collections.singletonList(new b(strB)));
            }
            f161e = Collections.unmodifiableMap(map);
        }

        static String b() {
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

        public k a() {
            this.f162a = true;
            return new k(this.f163b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f165a;

        b(String str) {
            this.f165a = str;
        }

        @Override // a3.j
        public String a() {
            return this.f165a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f165a.equals(((b) obj).f165a);
            }
            return false;
        }

        public int hashCode() {
            return this.f165a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f165a + "'}";
        }
    }

    k(Map map) {
        this.f158c = Collections.unmodifiableMap(map);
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
        for (Map.Entry entry : this.f158c.entrySet()) {
            String strB = b((List) entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put((String) entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // a3.i
    public Map a() {
        if (this.f159d == null) {
            synchronized (this) {
                try {
                    if (this.f159d == null) {
                        this.f159d = Collections.unmodifiableMap(c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f159d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f158c.equals(((k) obj).f158c);
        }
        return false;
    }

    public int hashCode() {
        return this.f158c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f158c + '}';
    }
}
