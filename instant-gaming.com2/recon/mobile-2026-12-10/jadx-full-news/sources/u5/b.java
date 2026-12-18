package u5;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static TypedValue a(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean b(Context context, int i10, boolean z10) {
        TypedValue typedValueA = a(context, i10);
        if (typedValueA == null || typedValueA.type != 18) {
            return z10;
        }
        return typedValueA.data != 0;
    }

    public static int c(Context context, int i10, int i11) {
        TypedValue typedValueA = a(context, i10);
        return (int) ((typedValueA == null || typedValueA.type != 5) ? context.getResources().getDimension(i11) : typedValueA.getDimension(context.getResources().getDisplayMetrics()));
    }

    public static int d(Context context, int i10, int i11) {
        TypedValue typedValueA = a(context, i10);
        return (typedValueA == null || typedValueA.type != 16) ? i11 : typedValueA.data;
    }

    public static int e(Context context) {
        return c(context, k5.c.S, k5.e.M0);
    }

    public static int f(Context context, int i10, String str) {
        return g(context, i10, str).data;
    }

    public static TypedValue g(Context context, int i10, String str) {
        TypedValue typedValueA = a(context, i10);
        if (typedValueA != null) {
            return typedValueA;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i10)));
    }

    public static TypedValue h(View view, int i10) {
        return g(view.getContext(), i10, view.getClass().getCanonicalName());
    }
}
