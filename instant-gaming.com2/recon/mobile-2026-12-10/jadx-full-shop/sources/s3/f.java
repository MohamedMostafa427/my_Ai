package s3;

import a4.i;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f17305i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map f17306j = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f17307a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f17308c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f17309e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f17310h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(String str, String str2) {
            return j.a("r2", str) ? new Regex("[^\\d.]").d(str2, "") : str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:17:0x0043  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void d(Map map, String str, String str2) {
            switch (str.hashCode()) {
                case 3585:
                    if (str.equals("r3")) {
                        str2 = (!kotlin.text.f.L(str2, "m", false, 2, null) && !kotlin.text.f.L(str2, "b", false, 2, null) && !kotlin.text.f.L(str2, "ge", false, 2, null)) ? "f" : "m";
                    }
                    break;
                case 3586:
                    if (str.equals("r4")) {
                        str2 = new Regex("[^a-z]+").d(str2, "");
                    }
                    break;
                case 3587:
                    if (str.equals("r5")) {
                        str2 = new Regex("[^a-z]+").d(str2, "");
                    }
                    break;
                case 3588:
                    if (str.equals("r6") && kotlin.text.f.R(str2, "-", false, 2, null)) {
                        str2 = ((String[]) new Regex("-").e(str2, 0).toArray(new String[0]))[0];
                    }
                    break;
            }
            map.put(str, str2);
        }

        public final void e(Activity activity) {
            j.f(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapB = f.b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object fVar = mapB.get(numValueOf);
            if (fVar == null) {
                fVar = new f(activity, null);
                mapB.put(numValueOf, fVar);
            }
            f.c((f) fVar);
        }

        private a() {
        }
    }

    public /* synthetic */ f(Activity activity, kotlin.jvm.internal.f fVar) {
        this(activity);
    }

    public static final /* synthetic */ Map b() {
        if (m4.a.c(f.class)) {
            return null;
        }
        try {
            return f17306j;
        } catch (Throwable th) {
            m4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(f fVar) {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            fVar.h();
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    private final void d(final View view) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            g(new Runnable() { // from class: s3.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.e(view, this);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(View view, f this$0) {
        if (m4.a.c(f.class)) {
            return;
        }
        try {
            j.f(view, "$view");
            j.f(this$0, "this$0");
            if (view instanceof EditText) {
                this$0.f(view);
            }
        } catch (Throwable th) {
            m4.a.b(th, f.class);
        }
    }

    private final void f(View view) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.d(view, "null cannot be cast to non-null type android.widget.EditText");
            String string = kotlin.text.f.M0(((EditText) view).getText().toString()).toString();
            Locale locale = Locale.getDefault();
            j.e(locale, "getDefault()");
            String lowerCase = string.toLowerCase(locale);
            j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase.length() != 0 && !this.f17307a.contains(lowerCase) && lowerCase.length() <= 100) {
                this.f17307a.add(lowerCase);
                HashMap map = new HashMap();
                List listB = c.b(view);
                List listA = null;
                for (d dVar : d.f17298d.c()) {
                    a aVar = f17305i;
                    String strC = aVar.c(dVar.c(), lowerCase);
                    if (dVar.d().length() <= 0 || c.f(strC, dVar.d())) {
                        if (c.e(listB, dVar.b())) {
                            aVar.d(map, dVar.c(), strC);
                        } else {
                            if (listA == null) {
                                listA = c.a(view);
                            }
                            if (c.e(listA, dVar.b())) {
                                aVar.d(map, dVar.c(), strC);
                            }
                        }
                    }
                }
                com.facebook.appevents.f.f7592b.f(map);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void g(Runnable runnable) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.f17308c.post(runnable);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void h() {
        View viewD;
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (!this.f17310h.getAndSet(true) && (viewD = i.d((Activity) this.f17309e.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewD.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalFocusChangeListener(this);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (m4.a.c(this)) {
            return;
        }
        if (view != null) {
            try {
                d(view);
            } catch (Throwable th) {
                m4.a.b(th, this);
                return;
            }
        }
        if (view2 != null) {
            d(view2);
        }
    }

    private f(Activity activity) {
        this.f17307a = new LinkedHashSet();
        this.f17308c = new Handler(Looper.getMainLooper());
        this.f17309e = new WeakReference(activity);
        this.f17310h = new AtomicBoolean(false);
    }
}
