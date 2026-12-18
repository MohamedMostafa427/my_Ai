package x2;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f18152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f18153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f18154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f18155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f18156h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f18157a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f18158b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f18159c = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18160a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f18160a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18160a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18160a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18160a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f18161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f18163c;

        public b(c cVar) {
            this.f18161a = cVar;
        }

        @Override // x2.l
        public void a() {
            this.f18161a.c(this);
        }

        public void b(int i10, Bitmap.Config config) {
            this.f18162b = i10;
            this.f18163c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f18162b == bVar.f18162b && p3.l.e(this.f18163c, bVar.f18163c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f18162b * 31;
            Bitmap.Config config = this.f18163c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f18162b, this.f18163c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static class c extends x2.c {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // x2.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i10, Bitmap.Config config) {
            b bVar = (b) b();
            bVar.b(i10, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f18152d = configArr;
        f18153e = configArr;
        f18154f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f18155g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f18156h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    private b g(int i10, Bitmap.Config config) {
        b bVarE = this.f18157a.e(i10, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer num = (Integer) j(config2).ceilingKey(Integer.valueOf(i10));
            if (num != null && num.intValue() <= i10 * 8) {
                if (num.intValue() == i10 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f18157a.c(bVarE);
                return this.f18157a.e(num.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return f18153e;
        }
        int i10 = a.f18160a[config.ordinal()];
        if (i10 == 1) {
            return f18152d;
        }
        if (i10 == 2) {
            return f18154f;
        }
        if (i10 != 3) {
            return i10 != 4 ? new Bitmap.Config[]{config} : f18156h;
        }
        return f18155g;
    }

    private NavigableMap j(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f18159c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f18159c.put(config, treeMap);
        return treeMap;
    }

    @Override // x2.k
    public String a(int i10, int i11, Bitmap.Config config) {
        return h(p3.l.h(i10, i11, config), config);
    }

    @Override // x2.k
    public int b(Bitmap bitmap) {
        return p3.l.i(bitmap);
    }

    @Override // x2.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f18157a.e(p3.l.i(bitmap), bitmap.getConfig());
        this.f18158b.d(bVarE, bitmap);
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(bVarE.f18162b));
        navigableMapJ.put(Integer.valueOf(bVarE.f18162b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // x2.k
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        b bVarG = g(p3.l.h(i10, i11, config), config);
        Bitmap bitmap = (Bitmap) this.f18158b.a(bVarG);
        if (bitmap != null) {
            f(Integer.valueOf(bVarG.f18162b), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    @Override // x2.k
    public String e(Bitmap bitmap) {
        return h(p3.l.i(bitmap), bitmap.getConfig());
    }

    @Override // x2.k
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f18158b.f();
        if (bitmap != null) {
            f(Integer.valueOf(p3.l.i(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f18158b);
        sb.append(", sortedSizes=(");
        for (Map.Entry entry : this.f18159c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f18159c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
