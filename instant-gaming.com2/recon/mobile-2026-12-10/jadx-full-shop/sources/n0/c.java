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
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f15641b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0201c f15642a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final c a(Activity activity) {
            j.f(activity, "<this>");
            c cVar = new c(activity, null);
            cVar.b();
            return cVar;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: n0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class C0201c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f15647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f15649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f15650d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f15651e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f15652f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f15653g;

        public C0201c(Activity activity) {
            j.f(activity, "activity");
            this.f15647a = activity;
            this.f15653g = new d() { // from class: n0.d
            };
        }

        public final Activity a() {
            return this.f15647a;
        }

        public void b() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.f15647a.getTheme();
            if (theme.resolveAttribute(n0.a.f15639d, typedValue, true)) {
                this.f15649c = Integer.valueOf(typedValue.resourceId);
                this.f15650d = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(n0.a.f15638c, typedValue, true)) {
                this.f15651e = k.a.b(this.f15647a, typedValue.resourceId);
            }
            if (theme.resolveAttribute(n0.a.f15637b, typedValue, true)) {
                this.f15652f = typedValue.resourceId == n0.b.f15640a;
            }
            j.c(theme);
            c(theme, typedValue);
        }

        protected final void c(Resources.Theme currentTheme, TypedValue typedValue) {
            j.f(currentTheme, "currentTheme");
            j.f(typedValue, "typedValue");
            if (currentTheme.resolveAttribute(n0.a.f15636a, typedValue, true)) {
                int i10 = typedValue.resourceId;
                this.f15648b = i10;
                if (i10 != 0) {
                    this.f15647a.setTheme(i10);
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public interface d {
    }

    public /* synthetic */ c(Activity activity, kotlin.jvm.internal.f fVar) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.f15642a.b();
    }

    public static final c c(Activity activity) {
        return f15641b.a(activity);
    }

    private c(Activity activity) {
        this.f15642a = Build.VERSION.SDK_INT >= 31 ? new b(activity) : new C0201c(activity);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends C0201c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f15643h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ViewGroup.OnHierarchyChangeListener f15644i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity) {
            super(activity);
            j.f(activity, "activity");
            this.f15643h = true;
            this.f15644i = new a(activity);
        }

        @Override // n0.c.C0201c
        public void b() {
            Resources.Theme theme = a().getTheme();
            j.e(theme, "getTheme(...)");
            c(theme, new TypedValue());
            if (Build.VERSION.SDK_INT < 33) {
                View decorView = a().getWindow().getDecorView();
                j.d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) decorView).setOnHierarchyChangeListener(this.f15644i);
            }
        }

        public final boolean d(SplashScreenView child) {
            j.f(child, "child");
            WindowInsets windowInsetsBuild = e.a().build();
            j.e(windowInsetsBuild, "build(...)");
            Rect rect = new Rect(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION, Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER);
            return (windowInsetsBuild == child.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        public final void e(boolean z10) {
            this.f15643h = z10;
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a implements ViewGroup.OnHierarchyChangeListener {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Activity f15646c;

            a(Activity activity) {
                this.f15646c = activity;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                if (h.a(view2)) {
                    b bVar = b.this;
                    bVar.e(bVar.d(i.a(view2)));
                    View decorView = this.f15646c.getWindow().getDecorView();
                    j.d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) decorView).setOnHierarchyChangeListener(null);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
            }
        }
    }
}
