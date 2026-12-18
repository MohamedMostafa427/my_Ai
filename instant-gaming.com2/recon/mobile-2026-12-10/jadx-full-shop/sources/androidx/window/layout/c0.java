package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f5338a = new c0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5339b;

    static {
        String simpleName = c0.class.getSimpleName();
        kotlin.jvm.internal.j.e(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        f5339b = simpleName;
    }

    private c0() {
    }

    private final DisplayCutout e(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (a0.a(obj)) {
                return b0.a(obj);
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return null;
    }

    private final int f(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final void h(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }

    public y a(Activity activity) {
        Rect rectC;
        kotlin.jvm.internal.j.f(activity, "activity");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            rectC = d.f5340a.a(activity);
        } else if (i10 >= 29) {
            rectC = d(activity);
        } else {
            rectC = i10 >= 28 ? c(activity) : b(activity);
        }
        return new y(rectC);
    }

    public final Rect b(Activity activity) {
        kotlin.jvm.internal.j.f(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!a.f5337a.a(activity)) {
            kotlin.jvm.internal.j.e(defaultDisplay, "defaultDisplay");
            Point pointG = g(defaultDisplay);
            int iF = f(activity);
            int i10 = rect.bottom;
            if (i10 + iF == pointG.y) {
                rect.bottom = i10 + iF;
                return rect;
            }
            int i11 = rect.right;
            if (i11 + iF == pointG.x) {
                rect.right = i11 + iF;
            }
        }
        return rect;
    }

    public final Rect c(Activity activity) {
        DisplayCutout displayCutoutE;
        kotlin.jvm.internal.j.f(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (a.f5337a.a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                if (objInvoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException unused) {
            h(activity, rect);
        } catch (NoSuchFieldException unused2) {
            h(activity, rect);
        } catch (NoSuchMethodException unused3) {
            h(activity, rect);
        } catch (InvocationTargetException unused4) {
            h(activity, rect);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        e eVar = e.f5341a;
        kotlin.jvm.internal.j.e(currentDisplay, "currentDisplay");
        eVar.a(currentDisplay, point);
        a aVar = a.f5337a;
        if (!aVar.a(activity)) {
            int iF = f(activity);
            int i10 = rect.bottom;
            if (i10 + iF == point.y) {
                rect.bottom = i10 + iF;
            } else {
                int i11 = rect.right;
                if (i11 + iF == point.x) {
                    rect.right = i11 + iF;
                } else if (rect.left == iF) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !aVar.a(activity) && (displayCutoutE = e(currentDisplay)) != null) {
            int i12 = rect.left;
            j jVar = j.f5342a;
            if (i12 == jVar.b(displayCutoutE)) {
                rect.left = 0;
            }
            if (point.x - rect.right == jVar.c(displayCutoutE)) {
                rect.right += jVar.c(displayCutoutE);
            }
            if (rect.top == jVar.d(displayCutoutE)) {
                rect.top = 0;
            }
            if (point.y - rect.bottom == jVar.a(displayCutoutE)) {
                rect.bottom += jVar.a(displayCutoutE);
            }
        }
        return rect;
    }

    public final Rect d(Activity activity) {
        kotlin.jvm.internal.j.f(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            if (objInvoke != null) {
                return new Rect((Rect) objInvoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException unused) {
            return c(activity);
        } catch (NoSuchFieldException unused2) {
            return c(activity);
        } catch (NoSuchMethodException unused3) {
            return c(activity);
        } catch (InvocationTargetException unused4) {
            return c(activity);
        }
    }

    public final Point g(Display display) {
        kotlin.jvm.internal.j.f(display, "display");
        Point point = new Point();
        e.f5341a.a(display, point);
        return point;
    }
}
