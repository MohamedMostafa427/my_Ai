package e4;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f13106a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f13107b = k.o(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class);

    private c() {
    }

    public static final List a(View view) {
        if (m4.a.c(c.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(view, "view");
            ArrayList arrayList = new ArrayList();
            Iterator it = f13107b.iterator();
            while (it.hasNext()) {
                if (((Class) it.next()).isInstance(view)) {
                    return arrayList;
                }
            }
            if (view.isClickable()) {
                arrayList.add(view);
            }
            Iterator it2 = u3.d.b(view).iterator();
            while (it2.hasNext()) {
                arrayList.addAll(a((View) it2.next()));
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return null;
        }
    }

    public static final JSONObject b(View view, View clickedView) {
        if (m4.a.c(c.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(clickedView, "clickedView");
            JSONObject jSONObject = new JSONObject();
            if (view == clickedView) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            e(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator it = u3.d.b(view).iterator();
            while (it.hasNext()) {
                jSONArray.put(b((View) it.next(), clickedView));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return null;
        }
    }

    private final List c(View view) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (View view2 : u3.d.b(view)) {
                String strK = u3.d.k(view2);
                if (strK.length() > 0) {
                    arrayList.add(strK);
                }
                arrayList.addAll(c(view2));
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final String d(View hostView) {
        if (m4.a.c(c.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.j.f(hostView, "hostView");
            String strK = u3.d.k(hostView);
            if (strK.length() > 0) {
                return strK;
            }
            String strJoin = TextUtils.join(" ", f13106a.c(hostView));
            kotlin.jvm.internal.j.e(strJoin, "join(\" \", childrenText)");
            return strJoin;
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return null;
        }
    }

    public static final void e(View view, JSONObject json) {
        if (m4.a.c(c.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(view, "view");
            kotlin.jvm.internal.j.f(json, "json");
            try {
                String strK = u3.d.k(view);
                String strI = u3.d.i(view);
                json.put("classname", view.getClass().getSimpleName());
                json.put("classtypebitmask", u3.d.c(view));
                if (strK.length() > 0) {
                    json.put("text", strK);
                }
                if (strI.length() > 0) {
                    json.put("hint", strI);
                }
                if (view instanceof EditText) {
                    json.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            m4.a.b(th, c.class);
        }
    }
}
