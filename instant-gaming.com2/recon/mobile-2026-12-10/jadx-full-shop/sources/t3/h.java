package t3;

import a4.i;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.f0;
import com.facebook.internal.j0;
import com.facebook.internal.n0;
import com.facebook.internal.y0;
import com.facebook.z;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f17484e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static h f17486g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f17487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f17488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timer f17489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17490d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(f0 it) {
            j.f(it, "it");
            n0.f8195e.b(LoggingBehavior.APP_EVENTS, h.d(), "App index sent to FB!");
        }

        public final GraphRequest b(String str, AccessToken accessToken, String str2, String requestType) {
            j.f(requestType, "requestType");
            if (str == null) {
                return null;
            }
            GraphRequest.c cVar = GraphRequest.f7260n;
            n nVar = n.f15029a;
            String str3 = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1));
            j.e(str3, "format(locale, format, *args)");
            GraphRequest graphRequestA = cVar.A(accessToken, str3, null, null);
            Bundle bundleU = graphRequestA.u();
            bundleU.putString("tree", str);
            bundleU.putString("app_version", i.c());
            bundleU.putString("platform", "android");
            bundleU.putString("request_type", requestType);
            if (j.a(requestType, "app_indexing")) {
                bundleU.putString("device_session_id", com.facebook.appevents.codeless.a.g());
            }
            graphRequestA.G(bundleU);
            graphRequestA.C(new GraphRequest.b() { // from class: t3.g
                @Override // com.facebook.GraphRequest.b
                public final void a(f0 f0Var) {
                    h.a.c(f0Var);
                }
            });
            return graphRequestA;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f17491a;

        public b(View rootView) {
            j.f(rootView, "rootView");
            this.f17491a = new WeakReference(rootView);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() {
            View view = (View) this.f17491a.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            j.e(bitmapCreateBitmap, "createBitmap(view.width,…t, Bitmap.Config.RGB_565)");
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            j.e(strEncodeToString, "encodeToString(outputStr…eArray(), Base64.NO_WRAP)");
            return strEncodeToString;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Activity activity = (Activity) h.c(h.this).get();
                View viewD = i.d(activity);
                if (activity != null && viewD != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    if (com.facebook.appevents.codeless.a.h()) {
                        if (j0.b()) {
                            u3.c.a();
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new b(viewD));
                        h.e(h.this).post(futureTask);
                        String str = "";
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception unused) {
                            h.d();
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("screenname", simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(u3.d.d(viewD));
                            jSONObject.put("view", jSONArray);
                        } catch (JSONException unused2) {
                            h.d();
                        }
                        String string = jSONObject.toString();
                        j.e(string, "viewTree.toString()");
                        h.f(h.this, string);
                    }
                }
            } catch (Exception unused3) {
                h.d();
            }
        }
    }

    static {
        String canonicalName = h.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f17485f = canonicalName;
    }

    public h(Activity activity) {
        j.f(activity, "activity");
        this.f17488b = new WeakReference(activity);
        this.f17490d = null;
        this.f17487a = new Handler(Looper.getMainLooper());
        f17486g = this;
    }

    public static final /* synthetic */ WeakReference c(h hVar) {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return hVar.f17488b;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ String d() {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return f17485f;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ Handler e(h hVar) {
        if (m4.a.c(h.class)) {
            return null;
        }
        try {
            return hVar.f17487a;
        } catch (Throwable th) {
            m4.a.b(th, h.class);
            return null;
        }
    }

    public static final /* synthetic */ void f(h hVar, String str) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            hVar.j(str);
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(h this$0, TimerTask indexingTask) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            j.f(this$0, "this$0");
            j.f(indexingTask, "$indexingTask");
            try {
                Timer timer = this$0.f17489c;
                if (timer != null) {
                    timer.cancel();
                }
                this$0.f17490d = null;
                Timer timer2 = new Timer();
                timer2.scheduleAtFixedRate(indexingTask, 0L, 1000L);
                this$0.f17489c = timer2;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    private final void j(final String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            z.w().execute(new Runnable() { // from class: t3.f
                @Override // java.lang.Runnable
                public final void run() {
                    h.k(str, this);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(String tree, h this$0) {
        if (m4.a.c(h.class)) {
            return;
        }
        try {
            j.f(tree, "$tree");
            j.f(this$0, "this$0");
            String strO0 = y0.o0(tree);
            AccessToken accessTokenE = AccessToken.f7143p.e();
            if (strO0 == null || !j.a(strO0, this$0.f17490d)) {
                this$0.g(f17484e.b(tree, accessTokenE, z.n(), "app_indexing"), strO0);
            }
        } catch (Throwable th) {
            m4.a.b(th, h.class);
        }
    }

    public final void g(GraphRequest graphRequest, String str) {
        if (m4.a.c(this) || graphRequest == null) {
            return;
        }
        try {
            f0 f0VarK = graphRequest.k();
            try {
                JSONObject jSONObjectC = f0VarK.c();
                if (jSONObjectC == null) {
                    Objects.toString(f0VarK.b());
                    return;
                }
                if (j.a("true", jSONObjectC.optString(FirebaseAnalytics.Param.SUCCESS))) {
                    n0.f8195e.b(LoggingBehavior.APP_EVENTS, f17485f, "Successfully send UI component tree to server");
                    this.f17490d = str;
                }
                if (jSONObjectC.has("is_app_indexing_enabled")) {
                    com.facebook.appevents.codeless.a.n(jSONObjectC.getBoolean("is_app_indexing_enabled"));
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void h() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            final c cVar = new c();
            try {
                z.w().execute(new Runnable() { // from class: t3.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.i(this.f17480a, cVar);
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void l() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (((Activity) this.f17488b.get()) == null) {
                return;
            }
            try {
                Timer timer = this.f17489c;
                if (timer != null) {
                    timer.cancel();
                }
                this.f17489c = null;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
