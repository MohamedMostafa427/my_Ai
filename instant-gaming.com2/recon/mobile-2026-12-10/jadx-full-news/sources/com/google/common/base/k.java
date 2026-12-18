package com.google.common.base;

import com.google.android.gms.common.api.Api;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.a f11268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f11270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11271d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.a f11272a;

        /* JADX INFO: renamed from: com.google.common.base.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0136a extends d {
            C0136a(k kVar, CharSequence charSequence) {
                super(kVar, charSequence);
            }

            @Override // com.google.common.base.k.d
            int f(int i10) {
                return i10 + 1;
            }

            @Override // com.google.common.base.k.d
            int g(int i10) {
                return a.this.f11272a.b(this.f11278e, i10);
            }
        }

        a(com.google.common.base.a aVar) {
            this.f11272a = aVar;
        }

        @Override // com.google.common.base.k.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(k kVar, CharSequence charSequence) {
            return new C0136a(kVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11274a;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class a extends d {
            a(k kVar, CharSequence charSequence) {
                super(kVar, charSequence);
            }

            @Override // com.google.common.base.k.d
            public int f(int i10) {
                return i10 + b.this.f11274a.length();
            }

            @Override // com.google.common.base.k.d
            public int g(int i10) {
                int length = b.this.f11274a.length();
                int length2 = this.f11278e.length() - length;
                while (i10 <= length2) {
                    for (int i11 = 0; i11 < length; i11++) {
                        if (this.f11278e.charAt(i11 + i10) != b.this.f11274a.charAt(i11)) {
                            i10++;
                        }
                    }
                    return i10;
                }
                return -1;
            }
        }

        b(String str) {
            this.f11274a = str;
        }

        @Override // com.google.common.base.k.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(k kVar, CharSequence charSequence) {
            return new a(kVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f11276a;

        c(CharSequence charSequence) {
            this.f11276a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return k.this.j(this.f11276a);
        }

        public String toString() {
            com.google.common.base.d dVarF = com.google.common.base.d.f(", ");
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            StringBuilder sbB = dVarF.b(sb, this);
            sbB.append(']');
            return sbB.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class d extends AbstractIterator {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final CharSequence f11278e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final com.google.common.base.a f11279h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final boolean f11280i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f11281j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11282k;

        protected d(k kVar, CharSequence charSequence) {
            this.f11279h = kVar.f11268a;
            this.f11280i = kVar.f11269b;
            this.f11282k = kVar.f11271d;
            this.f11278e = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b() {
            int i10 = this.f11281j;
            while (true) {
                int i11 = this.f11281j;
                if (i11 == -1) {
                    return (String) c();
                }
                int iG = g(i11);
                if (iG == -1) {
                    iG = this.f11278e.length();
                    this.f11281j = -1;
                } else {
                    this.f11281j = f(iG);
                }
                int i12 = this.f11281j;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f11281j = i13;
                    if (i13 > this.f11278e.length()) {
                        this.f11281j = -1;
                    }
                } else {
                    while (i10 < iG && this.f11279h.d(this.f11278e.charAt(i10))) {
                        i10++;
                    }
                    while (iG > i10 && this.f11279h.d(this.f11278e.charAt(iG - 1))) {
                        iG--;
                    }
                    if (!this.f11280i || i10 != iG) {
                        int i14 = this.f11282k;
                        if (i14 == 1) {
                            iG = this.f11278e.length();
                            this.f11281j = -1;
                            while (iG > i10 && this.f11279h.d(this.f11278e.charAt(iG - 1))) {
                                iG--;
                            }
                        } else {
                            this.f11282k = i14 - 1;
                        }
                        return this.f11278e.subSequence(i10, iG).toString();
                    }
                    i10 = this.f11281j;
                }
            }
        }

        abstract int f(int i10);

        abstract int g(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private interface e {
        Iterator a(k kVar, CharSequence charSequence);
    }

    private k(e eVar) {
        this(eVar, false, com.google.common.base.a.e(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    public static k f(char c10) {
        return g(com.google.common.base.a.c(c10));
    }

    public static k g(com.google.common.base.a aVar) {
        j.j(aVar);
        return new k(new a(aVar));
    }

    public static k h(String str) {
        j.e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? f(str.charAt(0)) : new k(new b(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator j(CharSequence charSequence) {
        return this.f11270c.a(this, charSequence);
    }

    public k e() {
        return new k(this.f11270c, true, this.f11268a, this.f11271d);
    }

    public Iterable i(CharSequence charSequence) {
        j.j(charSequence);
        return new c(charSequence);
    }

    private k(e eVar, boolean z10, com.google.common.base.a aVar, int i10) {
        this.f11270c = eVar;
        this.f11269b = z10;
        this.f11268a = aVar;
        this.f11271d = i10;
    }
}
