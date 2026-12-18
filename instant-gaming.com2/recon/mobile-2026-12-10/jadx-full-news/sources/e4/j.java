package e4;

import android.os.Bundle;
import android.view.View;
import com.facebook.GraphRequest;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.w0;
import com.facebook.z;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f13107i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Set f13108j = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.OnClickListener f13109a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f13110c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f13111e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f13112h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str, String str2, float[] fArr) {
            if (e.f(str)) {
                new com.facebook.appevents.f(z.m()).e(str, str2);
            } else if (e.e(str)) {
                h(str, str2, fArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean f(String str, final String str2) {
            final String strD = b.d(str);
            if (strD == null) {
                return false;
            }
            if (k.a(strD, "other")) {
                return true;
            }
            w0.E0(new Runnable() { // from class: e4.i
                @Override // java.lang.Runnable
                public final void run() {
                    j.a.g(strD, str2);
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(String queriedEvent, String buttonText) {
            k.f(queriedEvent, "$queriedEvent");
            k.f(buttonText, "$buttonText");
            j.f13107i.e(queriedEvent, buttonText, new float[0]);
        }

        private final void h(String str, String str2, float[] fArr) {
            Bundle bundle = new Bundle();
            try {
                bundle.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder();
                for (float f10 : fArr) {
                    sb.append(f10);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle.putString("metadata", jSONObject.toString());
                GraphRequest.c cVar = GraphRequest.f7247n;
                o oVar = o.f15013a;
                String str3 = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{z.n()}, 1));
                k.e(str3, "format(locale, format, *args)");
                GraphRequest graphRequestA = cVar.A(null, str3, null, null);
                graphRequestA.G(bundle);
                graphRequestA.k();
            } catch (JSONException unused) {
            }
        }

        public final void d(View hostView, View rootView, String activityName) {
            k.f(hostView, "hostView");
            k.f(rootView, "rootView");
            k.f(activityName, "activityName");
            int iHashCode = hostView.hashCode();
            if (j.b().contains(Integer.valueOf(iHashCode))) {
                return;
            }
            u3.d.r(hostView, new j(hostView, rootView, activityName, null));
            j.b().add(Integer.valueOf(iHashCode));
        }

        private a() {
        }
    }

    public /* synthetic */ j(View view, View view2, String str, kotlin.jvm.internal.f fVar) {
        this(view, view2, str);
    }

    public static final /* synthetic */ Set b() {
        if (m4.a.c(j.class)) {
            return null;
        }
        try {
            return f13108j;
        } catch (Throwable th) {
            m4.a.b(th, j.class);
            return null;
        }
    }

    private final void c(final String str, final String str2, final JSONObject jSONObject) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            w0.E0(new Runnable() { // from class: e4.h
                @Override // java.lang.Runnable
                public final void run() {
                    j.d(jSONObject, str2, this, str);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(JSONObject viewData, String buttonText, j this$0, String pathID) {
        String[] strArrQ;
        if (m4.a.c(j.class)) {
            return;
        }
        try {
            k.f(viewData, "$viewData");
            k.f(buttonText, "$buttonText");
            k.f(this$0, "this$0");
            k.f(pathID, "$pathID");
            try {
                String lowerCase = w0.v(z.m()).toLowerCase();
                k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                float[] fArrA = e4.a.a(viewData, lowerCase);
                String strC = e4.a.c(buttonText, this$0.f13112h, lowerCase);
                if (fArrA != null && (strArrQ = ModelManager.q(ModelManager.Task.MTML_APP_EVENT_PREDICTION, new float[][]{fArrA}, new String[]{strC})) != null) {
                    String str = strArrQ[0];
                    b.a(pathID, str);
                    if (k.a(str, "other")) {
                        return;
                    }
                    f13107i.e(str, buttonText, fArrA);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, j.class);
        }
    }

    private final void e() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            View view = (View) this.f13110c.get();
            View view2 = (View) this.f13111e.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strD = c.d(view2);
                String strB = b.b(view2, strD);
                if (strB != null && !f13107i.f(strB, strD)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", c.b(view, view2));
                    jSONObject.put("screenname", this.f13112h);
                    c(strB, strD, jSONObject);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (m4.a.c(this)) {
                return;
            }
            try {
                k.f(view, "view");
                View.OnClickListener onClickListener = this.f13109a;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                e();
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            m4.a.b(th2, this);
        }
    }

    private j(View view, View view2, String str) {
        this.f13109a = u3.d.g(view);
        this.f13110c = new WeakReference(view2);
        this.f13111e = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        k.e(lowerCase, "this as java.lang.String).toLowerCase()");
        this.f13112h = kotlin.text.f.H(lowerCase, "activity", "", false, 4, null);
    }
}
