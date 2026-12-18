package n0;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.window.SplashScreenView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f15625b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0200c f15626a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final c a(Activity activity) {
            k.f(activity, "<this>");
            c cVar = new c(activity, null);
            cVar.b();
            return cVar;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: n0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class C0200c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f15631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f15633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f15634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f15635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f15636f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f15637g;

        public C0200c(Activity activity) {
            k.f(activity, "activity");
            this.f15631a = activity;
            this.f15637g = new d() { // from class: n0.d
            };
        }

        public final Activity a() {
            return this.f15631a;
        }

        public void b() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.f15631a.getTheme();
            if (theme.resolveAttribute(n0.a.f15623d, typedValue, true)) {
                this.f15633c = Integer.valueOf(typedValue.resourceId);
                this.f15634d = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(n0.a.f15622c, typedValue, true)) {
                this.f15635e = k.a.b(this.f15631a, typedValue.resourceId);
            }
            if (theme.resolveAttribute(n0.a.f15621b, typedValue, true)) {
                this.f15636f = typedValue.resourceId == n0.b.f15624a;
            }
            k.c(theme);
            c(theme, typedValue);
        }

        protected final void c(Resources.Theme currentTheme, TypedValue typedValue) {
            k.f(currentTheme, "currentTheme");
            k.f(typedValue, "typedValue");
            if (currentTheme.resolveAttribute(n0.a.f15620a, typedValue, true)) {
                int i10 = typedValue.resourceId;
                this.f15632b = i10;
                if (i10 != 0) {
                    this.f15631a.setTheme(i10);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface d {
    }

    public /* synthetic */ c(Activity activity, kotlin.jvm.internal.f fVar) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.f15626a.b();
    }

    public static final c c(Activity activity) {
        return f15625b.a(activity);
    }

    private c(Activity activity) {
        this.f15626a = Build.VERSION.SDK_INT >= 31 ? new b(activity) : new C0200c(activity);
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends C0200c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f15627h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ViewGroup.OnHierarchyChangeListener f15628i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity) {
            super(activity);
            k.f(activity, "activity");
            this.f15627h = true;
            this.f15628i = new a(activity);
        }

        @Override // n0.c.C0200c
        public void b() {
            Resources.Theme theme = a().getTheme();
            k.e(theme, "getTheme(...)");
            c(theme, new TypedValue());
            if (Build.VERSION.SDK_INT < 33) {
                View decorView = a().getWindow().getDecorView();
                k.d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f15628i);
            }
        }

        public final boolean d(SplashScreenView child) {
            k.f(child, "child");
            WindowInsets windowInsetsBuild = e.a().build();
            k.e(windowInsetsBuild, "build(...)");
            Rect rect = new Rect(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION, Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER);
            return (windowInsetsBuild == child.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        public final void e(boolean z10) {
            this.f15627h = z10;
        }

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements ViewGroup.OnHierarchyChangeListener {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Activity f15630c;

            a(Activity activity) {
                this.f15630c = activity;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                if (h.a(view2)) {
                    b bVar = b.this;
                    bVar.e(bVar.d(i.a(view2)));
                    View decorView = this.f15630c.getWindow().getDecorView();
                    k.d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
            }
        }
    }
}
