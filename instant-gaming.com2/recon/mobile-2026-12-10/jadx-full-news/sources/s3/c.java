package s3;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f17281a = new c();

    private c() {
    }

    public static final List a(View view) {
        if (m4.a.c(c.class)) {
            return null;
        }
        try {
            k.f(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupJ = u3.d.j(view);
            if (viewGroupJ != null) {
                for (View view2 : u3.d.b(viewGroupJ)) {
                    if (view != view2) {
                        arrayList.addAll(f17281a.c(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return null;
        }
    }

    public static final List b(View view) {
        if (m4.a.c(c.class)) {
            return null;
        }
        try {
            k.f(view, "view");
            ArrayList arrayList = new ArrayList();
            arrayList.add(u3.d.i(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            int i10 = 0;
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    k.e(resourceName, "resourceName");
                    String[] strArr = (String[]) new Regex("/").e(resourceName, 0).toArray(new String[0]);
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) obj;
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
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
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it = u3.d.b(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(c((View) it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final boolean d(String str, List list) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.text.f.R(str, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final boolean e(List indicators, List keys) {
        if (m4.a.c(c.class)) {
            return false;
        }
        try {
            k.f(indicators, "indicators");
            k.f(keys, "keys");
            Iterator it = indicators.iterator();
            while (it.hasNext()) {
                if (f17281a.d((String) it.next(), keys)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return false;
        }
    }

    public static final boolean f(String text, String rule) {
        if (m4.a.c(c.class)) {
            return false;
        }
        try {
            k.f(text, "text");
            k.f(rule, "rule");
            return new Regex(rule).c(text);
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return false;
        }
    }
}
