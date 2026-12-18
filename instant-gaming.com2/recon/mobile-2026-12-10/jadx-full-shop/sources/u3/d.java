package u3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.facebook.internal.y0;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f17622a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17623b = d.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WeakReference f17624c = new WeakReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f17625d;

    private d() {
    }

    public static final View a(View view) {
        if (m4.a.c(d.class)) {
            return null;
        }
        while (view != null) {
            try {
                if (!f17622a.q(view)) {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                } else {
                    return view;
                }
            } catch (Throwable th) {
                m4.a.b(th, d.class);
            }
        }
        return null;
    }

    public static final List b(View view) {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    arrayList.add(((ViewGroup) view).getChildAt(i10));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    public static final int c(View view) {
        if (m4.a.c(d.class)) {
            return 0;
        }
        try {
            j.f(view, "view");
            int i10 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i10 |= 32;
            }
            if (o(view)) {
                i10 |= UserVerificationMethods.USER_VERIFY_NONE;
            }
            if (view instanceof TextView) {
                int i11 = i10 | 1025;
                if (view instanceof Button) {
                    i11 = i10 | 1029;
                    if (view instanceof Switch) {
                        i11 = i10 | 9221;
                    } else if (view instanceof CheckBox) {
                        i11 = 33797 | i10;
                    }
                }
                return view instanceof EditText ? i11 | 2048 : i11;
            }
            if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                if (view instanceof RatingBar) {
                    return 65536 | i10;
                }
                if (view instanceof RadioGroup) {
                    return i10 | 16384;
                }
                return ((view instanceof ViewGroup) && f17622a.p(view, (View) f17624c.get())) ? i10 | 64 : i10;
            }
            return i10 | BlockstoreClient.MAX_SIZE;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return 0;
        }
    }

    public static final JSONObject d(View view) {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            j.f(view, "view");
            if (j.a(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
                f17624c = new WeakReference(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                s(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                List listB = b(view);
                int size = listB.size();
                for (int i10 = 0; i10 < size; i10++) {
                    jSONArray.put(d((View) listB.get(i10)));
                }
                jSONObject.put("childviews", jSONArray);
            } catch (JSONException unused) {
            }
            return jSONObject;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    private final JSONObject e(View view) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("top", view.getTop());
                jSONObject.put("left", view.getLeft());
                jSONObject.put("width", view.getWidth());
                jSONObject.put("height", view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
                return jSONObject;
            } catch (JSONException unused) {
                return jSONObject;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final Class f(String str) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    public static final View.OnClickListener g(View view) {
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            Field declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(view);
            if (obj == null) {
                return null;
            }
            Field declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            j.d(obj2, "null cannot be cast to non-null type android.view.View.OnClickListener");
            return (View.OnClickListener) obj2;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    public static final View.OnTouchListener h(View view) {
        try {
            if (m4.a.c(d.class)) {
                return null;
            }
            try {
                Field declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(view);
                if (obj == null) {
                    return null;
                }
                Field declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(obj);
                j.d(obj2, "null cannot be cast to non-null type android.view.View.OnTouchListener");
                return (View.OnTouchListener) obj2;
            } catch (ClassNotFoundException e10) {
                y0.k0(f17623b, e10);
                return null;
            } catch (IllegalAccessException e11) {
                y0.k0(f17623b, e11);
                return null;
            } catch (NoSuchFieldException e12) {
                y0.k0(f17623b, e12);
                return null;
            }
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    public static final String i(View view) {
        CharSequence hint;
        String string;
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            if (view instanceof EditText) {
                hint = ((EditText) view).getHint();
            } else {
                hint = view instanceof TextView ? ((TextView) view).getHint() : null;
            }
            return (hint == null || (string = hint.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    public static final ViewGroup j(View view) {
        if (m4.a.c(d.class) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0102 A[EDGE_INSN: B:43:0x0102->B:44:0x0103 BREAK  A[LOOP:0: B:33:0x00d6->B:39:0x00f0]] */
    public static final String k(View view) {
        CharSequence charSequenceValueOf;
        Object selectedItem;
        String string;
        if (m4.a.c(d.class)) {
            return null;
        }
        try {
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner)) {
                    if (!(view instanceof DatePicker)) {
                        if (!(view instanceof TimePicker)) {
                            if (!(view instanceof RadioGroup)) {
                                if (!(view instanceof RatingBar)) {
                                    charSequenceValueOf = null;
                                    break;
                                }
                                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
                            } else {
                                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                                int childCount = ((RadioGroup) view).getChildCount();
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= childCount) {
                                        charSequenceValueOf = null;
                                        break;
                                    }
                                    View childAt = ((RadioGroup) view).getChildAt(i10);
                                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                                        charSequenceValueOf = ((RadioButton) childAt).getText();
                                        break;
                                    }
                                    i10++;
                                }
                            }
                        } else {
                            Integer currentHour = ((TimePicker) view).getCurrentHour();
                            j.e(currentHour, "view.currentHour");
                            int iIntValue = currentHour.intValue();
                            Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                            j.e(currentMinute, "view.currentMinute");
                            int iIntValue2 = currentMinute.intValue();
                            n nVar = n.f15029a;
                            charSequenceValueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)}, 2));
                            j.e(charSequenceValueOf, "format(format, *args)");
                        }
                    } else {
                        int year = ((DatePicker) view).getYear();
                        int month = ((DatePicker) view).getMonth();
                        int dayOfMonth = ((DatePicker) view).getDayOfMonth();
                        n nVar2 = n.f15029a;
                        charSequenceValueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(year), Integer.valueOf(month), Integer.valueOf(dayOfMonth)}, 3));
                        j.e(charSequenceValueOf, "format(format, *args)");
                    }
                } else {
                    if (((Spinner) view).getCount() <= 0 || (selectedItem = ((Spinner) view).getSelectedItem()) == null) {
                        charSequenceValueOf = null;
                        break;
                    }
                    charSequenceValueOf = selectedItem.toString();
                }
            } else {
                charSequenceValueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    charSequenceValueOf = ((Switch) view).isChecked() ? "1" : "0";
                }
            }
            return (charSequenceValueOf == null || (string = charSequenceValueOf.toString()) == null) ? "" : string;
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return null;
        }
    }

    private final View l(float[] fArr, View view) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            n();
            Method method = f17625d;
            if (method != null && view != null) {
                try {
                    if (method == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    Object objInvoke = method.invoke(null, fArr, view);
                    j.d(objInvoke, "null cannot be cast to non-null type android.view.View");
                    View view2 = (View) objInvoke;
                    if (view2.getId() > 0) {
                        Object parent = view2.getParent();
                        j.d(parent, "null cannot be cast to non-null type android.view.View");
                        return (View) parent;
                    }
                } catch (IllegalAccessException e10) {
                    y0.k0(f17623b, e10);
                } catch (InvocationTargetException e11) {
                    y0.k0(f17623b, e11);
                }
            }
            return null;
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final float[] m(View view) {
        if (m4.a.c(this)) {
            return null;
        }
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return new float[]{iArr[0], iArr[1]};
        } catch (Throwable th) {
            m4.a.b(th, this);
            return null;
        }
    }

    private final void n() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (f17625d != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                f17625d = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException e10) {
                y0.k0(f17623b, e10);
            } catch (NoSuchMethodException e11) {
                y0.k0(f17623b, e11);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private static final boolean o(View view) {
        if (m4.a.c(d.class)) {
            return false;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof AdapterView) {
                return true;
            }
            d dVar = f17622a;
            Class clsF = dVar.f("android.support.v4.view.NestedScrollingChild");
            if (clsF != null && clsF.isInstance(parent)) {
                return true;
            }
            Class clsF2 = dVar.f("androidx.core.view.NestedScrollingChild");
            return clsF2 != null && clsF2.isInstance(parent);
        } catch (Throwable th) {
            m4.a.b(th, d.class);
            return false;
        }
    }

    private final boolean q(View view) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            return j.a(view.getClass().getName(), "com.facebook.react.ReactRootView");
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    public static final void r(View view, View.OnClickListener onClickListener) {
        Field declaredField;
        Field declaredField2;
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(view, "view");
            Object obj = null;
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                    }
                } catch (Exception unused2) {
                    return;
                }
            } catch (ClassNotFoundException | NoSuchFieldException unused3) {
                declaredField = null;
            }
            if (declaredField == null || declaredField2 == null) {
                view.setOnClickListener(onClickListener);
                return;
            }
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            try {
                declaredField.setAccessible(true);
                obj = declaredField.get(view);
            } catch (IllegalAccessException unused4) {
            }
            if (obj == null) {
                view.setOnClickListener(onClickListener);
            } else {
                declaredField2.set(obj, onClickListener);
            }
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public static final void s(View view, JSONObject json) {
        if (m4.a.c(d.class)) {
            return;
        }
        try {
            j.f(view, "view");
            j.f(json, "json");
            try {
                String strK = k(view);
                String strI = i(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                json.put("classname", view.getClass().getCanonicalName());
                json.put("classtypebitmask", c(view));
                json.put("id", view.getId());
                if (b.g(view)) {
                    json.put("text", "");
                    json.put("is_user_input", true);
                } else {
                    json.put("text", y0.k(y0.I0(strK), ""));
                }
                json.put("hint", y0.k(y0.I0(strI), ""));
                if (tag != null) {
                    json.put("tag", y0.k(y0.I0(tag.toString()), ""));
                }
                if (contentDescription != null) {
                    json.put("description", y0.k(y0.I0(contentDescription.toString()), ""));
                }
                json.put("dimension", f17622a.e(view));
            } catch (JSONException e10) {
                y0.k0(f17623b, e10);
            }
        } catch (Throwable th) {
            m4.a.b(th, d.class);
        }
    }

    public final boolean p(View view, View view2) {
        View viewL;
        if (m4.a.c(this)) {
            return false;
        }
        try {
            j.f(view, "view");
            return j.a(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") && (viewL = l(m(view), view2)) != null && viewL.getId() == view.getId();
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }
}
