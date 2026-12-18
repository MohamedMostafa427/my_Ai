package m0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import androidx.collection.n;
import androidx.collection.t;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final n f15553a = new n(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f15554b = h.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f15555c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final t f15556d = new t();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f15558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m0.e f15559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f15560d;

        a(String str, Context context, m0.e eVar, int i10) {
            this.f15557a = str;
            this.f15558b = context;
            this.f15559c = eVar;
            this.f15560d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f15557a, this.f15558b, g0.g.a(new Object[]{this.f15559c}), this.f15560d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class b implements p0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0.a f15561a;

        b(m0.a aVar) {
            this.f15561a = aVar;
        }

        @Override // p0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f15561a.b(eVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f15563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f15564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f15565d;

        c(String str, Context context, List list, int i10) {
            this.f15562a = str;
            this.f15563b = context;
            this.f15564c = list;
            this.f15565d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f15562a, this.f15563b, this.f15564c, this.f15565d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class d implements p0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15566a;

        d(String str) {
            this.f15566a = str;
        }

        @Override // p0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f15555c) {
                try {
                    t tVar = f.f15556d;
                    ArrayList arrayList = (ArrayList) tVar.get(this.f15566a);
                    if (arrayList == null) {
                        return;
                    }
                    tVar.remove(this.f15566a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((p0.a) arrayList.get(i10)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List list, int i10) {
        StringBuilder sb = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb.append(((m0.e) list.get(i11)).d());
            sb.append("-");
            sb.append(i10);
            if (i11 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    private static int b(g.a aVar) {
        int i10 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        g.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i10 = 0;
            for (g.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, List list, int i10) {
        e2.a.c("getFontSync");
        try {
            n nVar = f15553a;
            Typeface typeface = (Typeface) nVar.get(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                e2.a.f();
                return eVar;
            }
            try {
                g.a aVarE = m0.d.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    e2.a.f();
                    return eVar2;
                }
                Typeface typefaceB = (!aVarE.f() || Build.VERSION.SDK_INT < 29) ? g0.h.b(context, null, aVarE.c(), i10) : g0.h.c(context, null, aVarE.d(), i10);
                if (typefaceB == null) {
                    e eVar3 = new e(-3);
                    e2.a.f();
                    return eVar3;
                }
                nVar.put(str, typefaceB);
                e eVar4 = new e(typefaceB);
                e2.a.f();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                e2.a.f();
                return eVar5;
            }
        } catch (Throwable th) {
            e2.a.f();
            throw th;
        }
    }

    static Typeface d(Context context, List list, int i10, Executor executor, m0.a aVar) {
        String strA = a(list, i10);
        Typeface typeface = (Typeface) f15553a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f15555c) {
            try {
                t tVar = f15556d;
                ArrayList arrayList = (ArrayList) tVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                tVar.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i10);
                if (executor == null) {
                    executor = f15554b;
                }
                h.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, m0.e eVar, m0.a aVar, int i10, int i11) {
        String strA = a(g0.g.a(new Object[]{eVar}), i10);
        Typeface typeface = (Typeface) f15553a.get(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, g0.g.a(new Object[]{eVar}), i10);
            aVar.b(eVarC);
            return eVarC.f15567a;
        }
        try {
            e eVar2 = (e) h.d(f15554b, new a(strA, context, eVar, i10), i11);
            aVar.b(eVar2);
            return eVar2.f15567a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f15567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f15568b;

        e(int i10) {
            this.f15567a = null;
            this.f15568b = i10;
        }

        boolean a() {
            return this.f15568b == 0;
        }

        e(Typeface typeface) {
            this.f15567a = typeface;
            this.f15568b = 0;
        }
    }
}
