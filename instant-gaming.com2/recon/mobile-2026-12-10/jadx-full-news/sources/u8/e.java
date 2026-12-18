package u8;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.collections.k;
import m8.l;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f17672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f17673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f17674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f17675d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a extends kotlin.collections.b {
        a() {
        }

        @Override // kotlin.collections.a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return h((String) obj);
            }
            return false;
        }

        @Override // kotlin.collections.a
        public int f() {
            return e.this.c().groupCount() + 1;
        }

        public /* bridge */ boolean h(String str) {
            return super.contains(str);
        }

        @Override // kotlin.collections.b, java.util.List
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String get(int i10) {
            String strGroup = e.this.c().group(i10);
            return strGroup == null ? "" : strGroup;
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return j((String) obj);
            }
            return -1;
        }

        public /* bridge */ int j(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int l(String str) {
            return super.lastIndexOf(str);
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return l((String) obj);
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b extends kotlin.collections.a implements c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u8.b l(b bVar, int i10) {
            return bVar.j(i10);
        }

        @Override // kotlin.collections.a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof u8.b) {
                return i((u8.b) obj);
            }
            return false;
        }

        @Override // kotlin.collections.a
        public int f() {
            return e.this.c().groupCount() + 1;
        }

        public /* bridge */ boolean i(u8.b bVar) {
            return super.contains(bVar);
        }

        @Override // kotlin.collections.a, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return t8.g.o(k.E(k.m(this)), new l() { // from class: u8.f
                @Override // m8.l
                public final Object invoke(Object obj) {
                    return e.b.l(this.f17678a, ((Integer) obj).intValue());
                }
            }).iterator();
        }

        public u8.b j(int i10) {
            r8.f fVarD = g.d(e.this.c(), i10);
            if (fVarD.l().intValue() < 0) {
                return null;
            }
            String strGroup = e.this.c().group(i10);
            kotlin.jvm.internal.k.e(strGroup, "group(...)");
            return new u8.b(strGroup, fVarD);
        }
    }

    public e(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.k.f(matcher, "matcher");
        kotlin.jvm.internal.k.f(input, "input");
        this.f17672a = matcher;
        this.f17673b = input;
        this.f17674c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult c() {
        return this.f17672a;
    }

    @Override // u8.d
    public List a() {
        if (this.f17675d == null) {
            this.f17675d = new a();
        }
        List list = this.f17675d;
        kotlin.jvm.internal.k.c(list);
        return list;
    }
}
