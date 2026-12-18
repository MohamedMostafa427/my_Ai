package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.o0;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import q0.f1;
import q0.h0;
import q0.h1;
import q0.x1;
import q0.y0;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class AppCompatDelegateImpl extends androidx.appcompat.app.f implements androidx.appcompat.view.menu.e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final androidx.collection.t f584n0 = new androidx.collection.t();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final boolean f585o0 = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int[] f586p0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final boolean f587q0 = !"robolectric".equals(Build.FINGERPRINT);
    PopupWindow A;
    Runnable B;
    f1 C;
    private boolean D;
    private boolean E;
    ViewGroup F;
    private TextView G;
    private View H;
    private boolean I;
    private boolean J;
    boolean K;
    boolean L;
    boolean M;
    boolean N;
    boolean O;
    private boolean P;
    private PanelFeatureState[] Q;
    private PanelFeatureState R;
    private boolean S;
    private boolean T;
    private boolean U;
    boolean V;
    private Configuration W;
    private int X;
    private int Y;
    private int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f588a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private o f589b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private o f590c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    boolean f591d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    int f592e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Runnable f593f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f594g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Rect f595h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Rect f596i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private androidx.appcompat.app.p f597j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private androidx.appcompat.app.r f598k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private OnBackInvokedDispatcher f599l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private OnBackInvokedCallback f600m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Object f601n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Context f602o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Window f603p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private m f604q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final androidx.appcompat.app.d f605r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    androidx.appcompat.app.a f606s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    MenuInflater f607t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CharSequence f608u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.appcompat.widget.u f609v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private g f610w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private r f611x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.appcompat.view.b f612y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ActionBarContextView f613z;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected static final class PanelFeatureState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f618e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f619f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f620g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f621h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f622i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f623j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        ListMenuPresenter f624k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f625l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f626m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f627n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f628o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f629p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f630q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f631r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f632s;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f633a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            boolean f634c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Bundle f635e;

            /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
            class a implements Parcelable.ClassLoaderCreator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }
            }

            SavedState() {
            }

            static SavedState a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f633a = parcel.readInt();
                boolean z10 = parcel.readInt() == 1;
                savedState.f634c = z10;
                if (z10) {
                    savedState.f635e = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f633a);
                parcel.writeInt(this.f634c ? 1 : 0);
                if (this.f634c) {
                    parcel.writeBundle(this.f635e);
                }
            }
        }

        PanelFeatureState(int i10) {
            this.f614a = i10;
        }

        androidx.appcompat.view.menu.l a(androidx.appcompat.view.menu.k.a aVar) {
            if (this.f623j == null) {
                return null;
            }
            if (this.f624k == null) {
                ListMenuPresenter listMenuPresenter = new ListMenuPresenter(this.f625l, j.g.f13941l);
                this.f624k = listMenuPresenter;
                listMenuPresenter.setCallback(aVar);
                this.f623j.b(this.f624k);
            }
            return this.f624k.getMenuView(this.f620g);
        }

        public boolean b() {
            if (this.f621h == null) {
                return false;
            }
            return this.f622i != null || this.f624k.getAdapter().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            ListMenuPresenter listMenuPresenter;
            androidx.appcompat.view.menu.e eVar2 = this.f623j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.R(this.f624k);
            }
            this.f623j = eVar;
            if (eVar == null || (listMenuPresenter = this.f624k) == null) {
                return;
            }
            eVar.b(listMenuPresenter);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(j.a.f13832a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(j.a.I, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(j.i.f13971f, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f625l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(j.j.A0);
            this.f615b = typedArrayObtainStyledAttributes.getResourceId(j.j.D0, 0);
            this.f619f = typedArrayObtainStyledAttributes.getResourceId(j.j.C0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f592e0 & 1) != 0) {
                appCompatDelegateImpl.g0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f592e0 & BlockstoreClient.MAX_SIZE) != 0) {
                appCompatDelegateImpl2.g0(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f591d0 = false;
            appCompatDelegateImpl3.f592e0 = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class b implements h0 {
        b() {
        }

        @Override // q0.h0
        public x1 a(View view, x1 x1Var) {
            int iL = x1Var.l();
            int iD1 = AppCompatDelegateImpl.this.d1(x1Var, null);
            if (iL != iD1) {
                x1Var = x1Var.q(x1Var.j(), iD1, x1Var.k(), x1Var.i());
            }
            return y0.V(view, x1Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class d implements Runnable {

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends h1 {
            a() {
            }

            @Override // q0.g1
            public void b(View view) {
                AppCompatDelegateImpl.this.f613z.setAlpha(1.0f);
                AppCompatDelegateImpl.this.C.g(null);
                AppCompatDelegateImpl.this.C = null;
            }

            @Override // q0.h1, q0.g1
            public void c(View view) {
                AppCompatDelegateImpl.this.f613z.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.A.showAtLocation(appCompatDelegateImpl.f613z, 55, 0, 0);
            AppCompatDelegateImpl.this.h0();
            if (!AppCompatDelegateImpl.this.S0()) {
                AppCompatDelegateImpl.this.f613z.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f613z.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f613z.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.C = y0.e(appCompatDelegateImpl2.f613z).b(1.0f);
                AppCompatDelegateImpl.this.C.g(new a());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class e extends h1 {
        e() {
        }

        @Override // q0.g1
        public void b(View view) {
            AppCompatDelegateImpl.this.f613z.setAlpha(1.0f);
            AppCompatDelegateImpl.this.C.g(null);
            AppCompatDelegateImpl.this.C = null;
        }

        @Override // q0.h1, q0.g1
        public void c(View view) {
            AppCompatDelegateImpl.this.f613z.setVisibility(0);
            if (AppCompatDelegateImpl.this.f613z.getParent() instanceof View) {
                y0.g0((View) AppCompatDelegateImpl.this.f613z.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    interface f {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class g implements androidx.appcompat.view.menu.k.a {
        g() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean a(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackT0 = AppCompatDelegateImpl.this.t0();
            if (callbackT0 == null) {
                return true;
            }
            callbackT0.onMenuOpened(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
            AppCompatDelegateImpl.this.X(eVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class h implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f643a;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends h1 {
            a() {
            }

            @Override // q0.g1
            public void b(View view) {
                AppCompatDelegateImpl.this.f613z.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.A;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f613z.getParent() instanceof View) {
                    y0.g0((View) AppCompatDelegateImpl.this.f613z.getParent());
                }
                AppCompatDelegateImpl.this.f613z.killMode();
                AppCompatDelegateImpl.this.C.g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.C = null;
                y0.g0(appCompatDelegateImpl2.F);
            }
        }

        public h(androidx.appcompat.view.b.a aVar) {
            this.f643a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f643a.a(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.A != null) {
                appCompatDelegateImpl.f603p.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.B);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f613z != null) {
                appCompatDelegateImpl2.h0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.C = y0.e(appCompatDelegateImpl3.f613z).b(0.0f);
                AppCompatDelegateImpl.this.C.g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.d dVar = appCompatDelegateImpl4.f605r;
            if (dVar != null) {
                dVar.d(appCompatDelegateImpl4.f612y);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f612y = null;
            y0.g0(appCompatDelegateImpl5.F);
            AppCompatDelegateImpl.this.b1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f643a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            y0.g0(AppCompatDelegateImpl.this.F);
            return this.f643a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f643a.d(bVar, menuItem);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class i {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static l0.i b(Configuration configuration) {
            return l0.i.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(l0.i iVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(iVar.g()));
        }

        static void d(Configuration configuration, l0.i iVar) {
            configuration.setLocales(LocaleList.forLanguageTags(iVar.g()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class k {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static class l {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.m
                public final void onBackInvoked() {
                    appCompatDelegateImpl.B0();
                }
            };
            androidx.appcompat.app.i.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.i.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.h.a(obj2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class m extends androidx.appcompat.view.i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f f646c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f647e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f648h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f649i;

        m(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f648h = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f648h = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f647e = true;
                callback.onContentChanged();
            } finally {
                this.f647e = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f649i = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f649i = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f648h) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.E0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(f fVar) {
            this.f646c = fVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(AppCompatDelegateImpl.this.f602o, callback);
            androidx.appcompat.view.b bVarV0 = AppCompatDelegateImpl.this.V0(aVar);
            if (bVarV0 != null) {
                return aVar.e(bVarV0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f647e) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            f fVar = this.f646c;
            return (fVar == null || (viewOnCreatePanelView = fVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            AppCompatDelegateImpl.this.H0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f649i) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                AppCompatDelegateImpl.this.I0(i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i10 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.f0(true);
            }
            f fVar = this.f646c;
            boolean zOnPreparePanel = fVar != null && fVar.a(i10);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            }
            if (eVar != null) {
                eVar.f0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
            androidx.appcompat.view.menu.e eVar;
            PanelFeatureState panelFeatureStateR0 = AppCompatDelegateImpl.this.r0(0, true);
            if (panelFeatureStateR0 == null || (eVar = panelFeatureStateR0.f623j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (AppCompatDelegateImpl.this.z0() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class n extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f651c;

        n(Context context) {
            super();
            this.f651c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.o
        public int c() {
            return i.a(this.f651c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.o
        public void d() {
            AppCompatDelegateImpl.this.R();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    abstract class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f653a;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.this.d();
            }
        }

        o() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f653a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f602o.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f653a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f653a == null) {
                this.f653a = new a();
            }
            AppCompatDelegateImpl.this.f602o.registerReceiver(this.f653a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class p extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v f656c;

        p(v vVar) {
            super();
            this.f656c = vVar;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.o
        public int c() {
            return this.f656c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.o
        public void d() {
            AppCompatDelegateImpl.this.R();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private class q extends ContentFrameLayout {
        public q(Context context) {
            super(context);
        }

        private boolean a(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.f0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.Z(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(k.a.b(getContext(), i10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class r implements androidx.appcompat.view.menu.k.a {
        r() {
        }

        @Override // androidx.appcompat.view.menu.k.a
        public boolean a(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackT0;
            if (eVar != eVar.F()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.K || (callbackT0 = appCompatDelegateImpl.t0()) == null || AppCompatDelegateImpl.this.V) {
                return true;
            }
            callbackT0.onMenuOpened(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.k.a
        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z10) {
            androidx.appcompat.view.menu.e eVarF = eVar.F();
            boolean z11 = eVarF != eVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z11) {
                eVar = eVarF;
            }
            PanelFeatureState panelFeatureStateK0 = appCompatDelegateImpl.k0(eVar);
            if (panelFeatureStateK0 != null) {
                if (!z11) {
                    AppCompatDelegateImpl.this.a0(panelFeatureStateK0, z10);
                } else {
                    AppCompatDelegateImpl.this.W(panelFeatureStateK0.f614a, panelFeatureStateK0, eVarF);
                    AppCompatDelegateImpl.this.a0(panelFeatureStateK0, true);
                }
            }
        }
    }

    AppCompatDelegateImpl(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean D0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateR0 = r0(i10, true);
        if (panelFeatureStateR0.f628o) {
            return false;
        }
        return N0(panelFeatureStateR0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean G0(int i10, KeyEvent keyEvent) {
        boolean zN0;
        AudioManager audioManager;
        androidx.appcompat.widget.u uVar;
        if (this.f612y != null) {
            return false;
        }
        boolean zHideOverflowMenu = true;
        PanelFeatureState panelFeatureStateR0 = r0(i10, true);
        if (i10 != 0 || (uVar = this.f609v) == null || !uVar.canShowOverflowMenu() || ViewConfiguration.get(this.f602o).hasPermanentMenuKey()) {
            boolean z10 = panelFeatureStateR0.f628o;
            if (z10 || panelFeatureStateR0.f627n) {
                a0(panelFeatureStateR0, true);
                zHideOverflowMenu = z10;
            } else if (panelFeatureStateR0.f626m) {
                if (panelFeatureStateR0.f631r) {
                    panelFeatureStateR0.f626m = false;
                    zN0 = N0(panelFeatureStateR0, keyEvent);
                } else {
                    zN0 = true;
                }
                if (zN0) {
                    K0(panelFeatureStateR0, keyEvent);
                } else {
                    zHideOverflowMenu = false;
                }
            } else {
                zHideOverflowMenu = false;
            }
        } else if (this.f609v.isOverflowMenuShowing()) {
            zHideOverflowMenu = this.f609v.hideOverflowMenu();
        } else if (this.V || !N0(panelFeatureStateR0, keyEvent)) {
            zHideOverflowMenu = false;
        } else {
            zHideOverflowMenu = this.f609v.showOverflowMenu();
        }
        if (zHideOverflowMenu && (audioManager = (AudioManager) this.f602o.getApplicationContext().getSystemService("audio")) != null) {
            audioManager.playSoundEffect(0);
        }
        return zHideOverflowMenu;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void K0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.f628o || this.V) {
            return;
        }
        if (panelFeatureState.f614a == 0 && (this.f602o.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackT0 = t0();
        if (callbackT0 != null && !callbackT0.onMenuOpened(panelFeatureState.f614a, panelFeatureState.f623j)) {
            a0(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f602o.getSystemService("window");
        if (windowManager != null && N0(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.f620g;
            if (viewGroup != null && !panelFeatureState.f630q) {
                View view = panelFeatureState.f622i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                panelFeatureState.f627n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.f617d, panelFeatureState.f618e, 1002, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.f616c;
                layoutParams2.windowAnimations = panelFeatureState.f619f;
                windowManager.addView(panelFeatureState.f620g, layoutParams2);
                panelFeatureState.f628o = true;
                if (panelFeatureState.f614a == 0) {
                    b1();
                }
            }
            if (viewGroup == null) {
                if (!w0(panelFeatureState) || panelFeatureState.f620g == null) {
                    return;
                }
            } else if (panelFeatureState.f630q && viewGroup.getChildCount() > 0) {
                panelFeatureState.f620g.removeAllViews();
            }
            if (!v0(panelFeatureState) || !panelFeatureState.b()) {
                panelFeatureState.f630q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.f621h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            panelFeatureState.f620g.setBackgroundResource(panelFeatureState.f615b);
            ViewParent parent = panelFeatureState.f621h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(panelFeatureState.f621h);
            }
            panelFeatureState.f620g.addView(panelFeatureState.f621h, layoutParams3);
            if (!panelFeatureState.f621h.hasFocus()) {
                panelFeatureState.f621h.requestFocus();
            }
            i10 = -2;
            panelFeatureState.f627n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.f617d, panelFeatureState.f618e, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.f616c;
            layoutParams4.windowAnimations = panelFeatureState.f619f;
            windowManager.addView(panelFeatureState.f620g, layoutParams4);
            panelFeatureState.f628o = true;
            if (panelFeatureState.f614a == 0) {
                b1();
            }
        }
    }

    private boolean M0(PanelFeatureState panelFeatureState, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f626m || N0(panelFeatureState, keyEvent)) && (eVar = panelFeatureState.f623j) != null) {
            zPerformShortcut = eVar.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.f609v == null) {
            a0(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    private boolean N0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        androidx.appcompat.widget.u uVar;
        androidx.appcompat.widget.u uVar2;
        androidx.appcompat.widget.u uVar3;
        if (this.V) {
            return false;
        }
        if (panelFeatureState.f626m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.R;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            a0(panelFeatureState2, false);
        }
        Window.Callback callbackT0 = t0();
        if (callbackT0 != null) {
            panelFeatureState.f622i = callbackT0.onCreatePanelView(panelFeatureState.f614a);
        }
        int i10 = panelFeatureState.f614a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (uVar3 = this.f609v) != null) {
            uVar3.setMenuPrepared();
        }
        if (panelFeatureState.f622i == null && (!z10 || !(L0() instanceof t))) {
            androidx.appcompat.view.menu.e eVar = panelFeatureState.f623j;
            if (eVar == null || panelFeatureState.f631r) {
                if (eVar == null && (!x0(panelFeatureState) || panelFeatureState.f623j == null)) {
                    return false;
                }
                if (z10 && this.f609v != null) {
                    if (this.f610w == null) {
                        this.f610w = new g();
                    }
                    this.f609v.setMenu(panelFeatureState.f623j, this.f610w);
                }
                panelFeatureState.f623j.i0();
                if (!callbackT0.onCreatePanelMenu(panelFeatureState.f614a, panelFeatureState.f623j)) {
                    panelFeatureState.c(null);
                    if (z10 && (uVar = this.f609v) != null) {
                        uVar.setMenu(null, this.f610w);
                    }
                    return false;
                }
                panelFeatureState.f631r = false;
            }
            panelFeatureState.f623j.i0();
            Bundle bundle = panelFeatureState.f632s;
            if (bundle != null) {
                panelFeatureState.f623j.S(bundle);
                panelFeatureState.f632s = null;
            }
            if (!callbackT0.onPreparePanel(0, panelFeatureState.f622i, panelFeatureState.f623j)) {
                if (z10 && (uVar2 = this.f609v) != null) {
                    uVar2.setMenu(null, this.f610w);
                }
                panelFeatureState.f623j.h0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f629p = z11;
            panelFeatureState.f623j.setQwertyMode(z11);
            panelFeatureState.f623j.h0();
        }
        panelFeatureState.f626m = true;
        panelFeatureState.f627n = false;
        this.R = panelFeatureState;
        return true;
    }

    private void O0(boolean z10) {
        androidx.appcompat.widget.u uVar = this.f609v;
        if (uVar == null || !uVar.canShowOverflowMenu() || (ViewConfiguration.get(this.f602o).hasPermanentMenuKey() && !this.f609v.isOverflowMenuShowPending())) {
            PanelFeatureState panelFeatureStateR0 = r0(0, true);
            panelFeatureStateR0.f630q = true;
            a0(panelFeatureStateR0, false);
            K0(panelFeatureStateR0, null);
            return;
        }
        Window.Callback callbackT0 = t0();
        if (this.f609v.isOverflowMenuShowing() && z10) {
            this.f609v.hideOverflowMenu();
            if (this.V) {
                return;
            }
            callbackT0.onPanelClosed(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, r0(0, true).f623j);
            return;
        }
        if (callbackT0 == null || this.V) {
            return;
        }
        if (this.f591d0 && (this.f592e0 & 1) != 0) {
            this.f603p.getDecorView().removeCallbacks(this.f593f0);
            this.f593f0.run();
        }
        PanelFeatureState panelFeatureStateR1 = r0(0, true);
        androidx.appcompat.view.menu.e eVar = panelFeatureStateR1.f623j;
        if (eVar == null || panelFeatureStateR1.f631r || !callbackT0.onPreparePanel(0, panelFeatureStateR1.f622i, eVar)) {
            return;
        }
        callbackT0.onMenuOpened(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, panelFeatureStateR1.f623j);
        this.f609v.showOverflowMenu();
    }

    private boolean P(boolean z10) {
        return Q(z10, true);
    }

    private int P0(int i10) {
        if (i10 == 8) {
            return com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle;
        }
        return i10 == 9 ? com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu : i10;
    }

    private boolean Q(boolean z10, boolean z11) {
        if (this.V) {
            return false;
        }
        int iV = V();
        int iA0 = A0(this.f602o, iV);
        l0.i iVarU = Build.VERSION.SDK_INT < 33 ? U(this.f602o) : null;
        if (!z11 && iVarU != null) {
            iVarU = q0(this.f602o.getResources().getConfiguration());
        }
        boolean zA1 = a1(iA0, iVarU, z10);
        if (iV == 0) {
            p0(this.f602o).e();
        } else {
            o oVar = this.f589b0;
            if (oVar != null) {
                oVar.a();
            }
        }
        if (iV == 3) {
            o0(this.f602o).e();
            return zA1;
        }
        o oVar2 = this.f590c0;
        if (oVar2 != null) {
            oVar2.a();
        }
        return zA1;
    }

    private void S() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.F.findViewById(R.id.content);
        View decorView = this.f603p.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f602o.obtainStyledAttributes(j.j.A0);
        typedArrayObtainStyledAttributes.getValue(j.j.M0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(j.j.N0, contentFrameLayout.getMinWidthMinor());
        int i10 = j.j.K0;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            typedArrayObtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedWidthMajor());
        }
        int i11 = j.j.L0;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            typedArrayObtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedWidthMinor());
        }
        int i12 = j.j.I0;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            typedArrayObtainStyledAttributes.getValue(i12, contentFrameLayout.getFixedHeightMajor());
        }
        int i13 = j.j.J0;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            typedArrayObtainStyledAttributes.getValue(i13, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void T(Window window) {
        if (this.f603p != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof m) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        m mVar = new m(callback);
        this.f604q = mVar;
        window.setCallback(mVar);
        o0 o0VarU = o0.u(this.f602o, null, f586p0);
        Drawable drawableH = o0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        o0VarU.x();
        this.f603p = window;
        if (Build.VERSION.SDK_INT < 33 || this.f599l0 != null) {
            return;
        }
        J(null);
    }

    private boolean T0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f603p.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int V() {
        int i10 = this.X;
        return i10 != -100 ? i10 : androidx.appcompat.app.f.m();
    }

    private void X0() {
        if (this.E) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void Y() {
        o oVar = this.f589b0;
        if (oVar != null) {
            oVar.a();
        }
        o oVar2 = this.f590c0;
        if (oVar2 != null) {
            oVar2.a();
        }
    }

    private androidx.appcompat.app.c Y0() {
        for (Context baseContext = this.f602o; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z0(Configuration configuration) {
        Activity activity = (Activity) this.f601n;
        if (activity instanceof androidx.lifecycle.n) {
            if (((androidx.lifecycle.n) activity).getLifecycle().b().b(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.U || this.V) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    private boolean a1(int i10, l0.i iVar, boolean z10) {
        boolean z11;
        Configuration configurationB0 = b0(this.f602o, i10, iVar, null, false);
        int iN0 = n0(this.f602o);
        Configuration configuration = this.W;
        if (configuration == null) {
            configuration = this.f602o.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationB0.uiMode & 48;
        l0.i iVarQ0 = q0(configuration);
        l0.i iVarQ1 = iVar == null ? null : q0(configurationB0);
        int i13 = i11 != i12 ? UserVerificationMethods.USER_VERIFY_NONE : 0;
        if (iVarQ1 != null && !iVarQ0.equals(iVarQ1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iN0) & i13) != 0 && z10 && this.T && (f587q0 || this.U)) {
            Object obj = this.f601n;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0) {
                    ((Activity) this.f601n).getWindow().getDecorView().setLayoutDirection(configurationB0.getLayoutDirection());
                }
                androidx.core.app.b.v((Activity) this.f601n);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            c1(i12, iVarQ1, (i13 & iN0) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f601n;
            if (obj2 instanceof androidx.appcompat.app.c) {
                if ((i13 & UserVerificationMethods.USER_VERIFY_NONE) != 0) {
                    ((androidx.appcompat.app.c) obj2).K(i10);
                }
                if ((i13 & 4) != 0) {
                    ((androidx.appcompat.app.c) this.f601n).J(iVar);
                }
            }
        }
        if (iVarQ1 != null) {
            R0(q0(this.f602o.getResources().getConfiguration()));
        }
        return z12;
    }

    private Configuration b0(Context context, int i10, l0.i iVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (iVar != null) {
            Q0(configuration2, iVar);
        }
        return configuration2;
    }

    private ViewGroup c0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f602o.obtainStyledAttributes(j.j.A0);
        int i10 = j.j.F0;
        if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(j.j.O0, false)) {
            F(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i10, false)) {
            F(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(j.j.G0, false)) {
            F(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(j.j.H0, false)) {
            F(10);
        }
        this.N = typedArrayObtainStyledAttributes.getBoolean(j.j.B0, false);
        typedArrayObtainStyledAttributes.recycle();
        j0();
        this.f603p.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f602o);
        if (this.O) {
            viewGroup = this.M ? (ViewGroup) layoutInflaterFrom.inflate(j.g.f13946q, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(j.g.f13945p, (ViewGroup) null);
        } else if (this.N) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(j.g.f13937h, (ViewGroup) null);
            this.L = false;
            this.K = false;
        } else if (this.K) {
            TypedValue typedValue = new TypedValue();
            this.f602o.getTheme().resolveAttribute(j.a.f13837f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f602o, typedValue.resourceId) : this.f602o).inflate(j.g.f13947r, (ViewGroup) null);
            androidx.appcompat.widget.u uVar = (androidx.appcompat.widget.u) viewGroup.findViewById(j.f.f13920q);
            this.f609v = uVar;
            uVar.setWindowCallback(t0());
            if (this.L) {
                this.f609v.initFeature(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
            }
            if (this.I) {
                this.f609v.initFeature(2);
            }
            if (this.J) {
                this.f609v.initFeature(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.K + ", windowActionBarOverlay: " + this.L + ", android:windowIsFloating: " + this.N + ", windowActionModeOverlay: " + this.M + ", windowNoTitle: " + this.O + " }");
        }
        y0.u0(viewGroup, new b());
        if (this.f609v == null) {
            this.G = (TextView) viewGroup.findViewById(j.f.R);
        }
        v0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(j.f.f13905b);
        ViewGroup viewGroup2 = (ViewGroup) this.f603p.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f603p.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void c1(int i10, l0.i iVar, boolean z10, Configuration configuration) {
        Resources resources = this.f602o.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (iVar != null) {
            Q0(configuration2, iVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = this.Y;
        if (i11 != 0) {
            this.f602o.setTheme(i11);
            this.f602o.getTheme().applyStyle(this.Y, true);
        }
        if (z10 && (this.f601n instanceof Activity)) {
            Z0(configuration2);
        }
    }

    private void e1(View view) {
        view.setBackgroundColor((y0.J(view) & UserMetadata.MAX_INTERNAL_KEY_SIZE) != 0 ? d0.a.d(this.f602o, j.c.f13860b) : d0.a.d(this.f602o, j.c.f13859a));
    }

    private void i0() {
        if (this.E) {
            return;
        }
        this.F = c0();
        CharSequence charSequenceS0 = s0();
        if (!TextUtils.isEmpty(charSequenceS0)) {
            androidx.appcompat.widget.u uVar = this.f609v;
            if (uVar != null) {
                uVar.setWindowTitle(charSequenceS0);
            } else if (L0() != null) {
                L0().w(charSequenceS0);
            } else {
                TextView textView = this.G;
                if (textView != null) {
                    textView.setText(charSequenceS0);
                }
            }
        }
        S();
        J0(this.F);
        this.E = true;
        PanelFeatureState panelFeatureStateR0 = r0(0, false);
        if (this.V) {
            return;
        }
        if (panelFeatureStateR0 == null || panelFeatureStateR0.f623j == null) {
            y0(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle);
        }
    }

    private void j0() {
        if (this.f603p == null) {
            Object obj = this.f601n;
            if (obj instanceof Activity) {
                T(((Activity) obj).getWindow());
            }
        }
        if (this.f603p == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration l0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            j.a(configuration, configuration2, configuration3);
            int i14 = configuration.touchscreen;
            int i15 = configuration2.touchscreen;
            if (i14 != i15) {
                configuration3.touchscreen = i15;
            }
            int i16 = configuration.keyboard;
            int i17 = configuration2.keyboard;
            if (i16 != i17) {
                configuration3.keyboard = i17;
            }
            int i18 = configuration.keyboardHidden;
            int i19 = configuration2.keyboardHidden;
            if (i18 != i19) {
                configuration3.keyboardHidden = i19;
            }
            int i20 = configuration.navigation;
            int i21 = configuration2.navigation;
            if (i20 != i21) {
                configuration3.navigation = i21;
            }
            int i22 = configuration.navigationHidden;
            int i23 = configuration2.navigationHidden;
            if (i22 != i23) {
                configuration3.navigationHidden = i23;
            }
            int i24 = configuration.orientation;
            int i25 = configuration2.orientation;
            if (i24 != i25) {
                configuration3.orientation = i25;
            }
            int i26 = configuration.screenLayout & 15;
            int i27 = configuration2.screenLayout;
            if (i26 != (i27 & 15)) {
                configuration3.screenLayout |= i27 & 15;
            }
            int i28 = configuration.screenLayout & 192;
            int i29 = configuration2.screenLayout;
            if (i28 != (i29 & 192)) {
                configuration3.screenLayout |= i29 & 192;
            }
            int i30 = configuration.screenLayout & 48;
            int i31 = configuration2.screenLayout;
            if (i30 != (i31 & 48)) {
                configuration3.screenLayout |= i31 & 48;
            }
            int i32 = configuration.screenLayout & 768;
            int i33 = configuration2.screenLayout;
            if (i32 != (i33 & 768)) {
                configuration3.screenLayout |= i33 & 768;
            }
            k.a(configuration, configuration2, configuration3);
            int i34 = configuration.uiMode & 15;
            int i35 = configuration2.uiMode;
            if (i34 != (i35 & 15)) {
                configuration3.uiMode |= i35 & 15;
            }
            int i36 = configuration.uiMode & 48;
            int i37 = configuration2.uiMode;
            if (i36 != (i37 & 48)) {
                configuration3.uiMode |= i37 & 48;
            }
            int i38 = configuration.screenWidthDp;
            int i39 = configuration2.screenWidthDp;
            if (i38 != i39) {
                configuration3.screenWidthDp = i39;
            }
            int i40 = configuration.screenHeightDp;
            int i41 = configuration2.screenHeightDp;
            if (i40 != i41) {
                configuration3.screenHeightDp = i41;
            }
            int i42 = configuration.smallestScreenWidthDp;
            int i43 = configuration2.smallestScreenWidthDp;
            if (i42 != i43) {
                configuration3.smallestScreenWidthDp = i43;
            }
            int i44 = configuration.densityDpi;
            int i45 = configuration2.densityDpi;
            if (i44 != i45) {
                configuration3.densityDpi = i45;
            }
        }
        return configuration3;
    }

    private int n0(Context context) {
        if (!this.f588a0 && (this.f601n instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f601n.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.Z = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.Z = 0;
            }
        }
        this.f588a0 = true;
        return this.Z;
    }

    private o o0(Context context) {
        if (this.f590c0 == null) {
            this.f590c0 = new n(context);
        }
        return this.f590c0;
    }

    private o p0(Context context) {
        if (this.f589b0 == null) {
            this.f589b0 = new p(v.a(context));
        }
        return this.f589b0;
    }

    private void u0() {
        i0();
        if (this.K && this.f606s == null) {
            Object obj = this.f601n;
            if (obj instanceof Activity) {
                this.f606s = new w((Activity) this.f601n, this.L);
            } else if (obj instanceof Dialog) {
                this.f606s = new w((Dialog) this.f601n);
            }
            androidx.appcompat.app.a aVar = this.f606s;
            if (aVar != null) {
                aVar.q(this.f594g0);
            }
        }
    }

    private boolean v0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f622i;
        if (view != null) {
            panelFeatureState.f621h = view;
            return true;
        }
        if (panelFeatureState.f623j == null) {
            return false;
        }
        if (this.f611x == null) {
            this.f611x = new r();
        }
        View view2 = (View) panelFeatureState.a(this.f611x);
        panelFeatureState.f621h = view2;
        return view2 != null;
    }

    private boolean w0(PanelFeatureState panelFeatureState) {
        panelFeatureState.d(m0());
        panelFeatureState.f620g = new q(panelFeatureState.f625l);
        panelFeatureState.f616c = 81;
        return true;
    }

    private boolean x0(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.f602o;
        int i10 = panelFeatureState.f614a;
        if ((i10 == 0 || i10 == 108) && this.f609v != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(j.a.f13837f, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(j.a.f13838g, typedValue, true);
            } else {
                theme.resolveAttribute(j.a.f13838g, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.W(this);
        panelFeatureState.c(eVar);
        return true;
    }

    private void y0(int i10) {
        this.f592e0 = (1 << i10) | this.f592e0;
        if (this.f591d0) {
            return;
        }
        y0.b0(this.f603p.getDecorView(), this.f593f0);
        this.f591d0 = true;
    }

    int A0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return p0(context).c();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return o0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    @Override // androidx.appcompat.app.f
    public void B() {
        Q(true, false);
    }

    boolean B0() {
        boolean z10 = this.S;
        this.S = false;
        PanelFeatureState panelFeatureStateR0 = r0(0, false);
        if (panelFeatureStateR0 != null && panelFeatureStateR0.f628o) {
            if (!z10) {
                a0(panelFeatureStateR0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f612y;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarR = r();
        return aVarR != null && aVarR.g();
    }

    @Override // androidx.appcompat.app.f
    public void C() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.v(false);
        }
    }

    boolean C0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.S = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
            D0(0, keyEvent);
            return true;
        }
        return false;
    }

    boolean E0(int i10, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null && aVarR.n(i10, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.R;
        if (panelFeatureState != null && M0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.R;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f627n = true;
            }
            return true;
        }
        if (this.R == null) {
            PanelFeatureState panelFeatureStateR0 = r0(0, true);
            N0(panelFeatureStateR0, keyEvent);
            boolean zM0 = M0(panelFeatureStateR0, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateR0.f626m = false;
            if (zM0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean F(int i10) {
        int iP0 = P0(i10);
        if (this.O && iP0 == 108) {
            return false;
        }
        if (this.K && iP0 == 1) {
            this.K = false;
        }
        if (iP0 == 1) {
            X0();
            this.O = true;
            return true;
        }
        if (iP0 == 2) {
            X0();
            this.I = true;
            return true;
        }
        if (iP0 == 5) {
            X0();
            this.J = true;
            return true;
        }
        if (iP0 == 10) {
            X0();
            this.M = true;
            return true;
        }
        if (iP0 == 108) {
            X0();
            this.K = true;
            return true;
        }
        if (iP0 != 109) {
            return this.f603p.requestFeature(iP0);
        }
        X0();
        this.L = true;
        return true;
    }

    boolean F0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                G0(0, keyEvent);
                return true;
            }
        } else if (B0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void G(int i10) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f602o).inflate(i10, viewGroup);
        this.f604q.c(this.f603p.getCallback());
    }

    @Override // androidx.appcompat.app.f
    public void H(View view) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f604q.c(this.f603p.getCallback());
    }

    void H0(int i10) {
        androidx.appcompat.app.a aVarR;
        if (i10 != 108 || (aVarR = r()) == null) {
            return;
        }
        aVarR.h(true);
    }

    @Override // androidx.appcompat.app.f
    public void I(View view, ViewGroup.LayoutParams layoutParams) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f604q.c(this.f603p.getCallback());
    }

    void I0(int i10) {
        if (i10 == 108) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR != null) {
                aVarR.h(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            PanelFeatureState panelFeatureStateR0 = r0(i10, true);
            if (panelFeatureStateR0.f628o) {
                a0(panelFeatureStateR0, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.f
    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.J(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f599l0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f600m0) != null) {
            l.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f600m0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f601n;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f599l0 = onBackInvokedDispatcher;
            } else {
                this.f599l0 = l.a((Activity) this.f601n);
            }
        } else {
            this.f599l0 = onBackInvokedDispatcher;
        }
        b1();
    }

    @Override // androidx.appcompat.app.f
    public void K(Toolbar toolbar) {
        if (this.f601n instanceof Activity) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR instanceof w) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f607t = null;
            if (aVarR != null) {
                aVarR.m();
            }
            this.f606s = null;
            if (toolbar != null) {
                t tVar = new t(toolbar, s0(), this.f604q);
                this.f606s = tVar;
                this.f604q.e(tVar.f703c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f604q.e(null);
            }
            t();
        }
    }

    @Override // androidx.appcompat.app.f
    public void L(int i10) {
        this.Y = i10;
    }

    final androidx.appcompat.app.a L0() {
        return this.f606s;
    }

    @Override // androidx.appcompat.app.f
    public final void M(CharSequence charSequence) {
        this.f608u = charSequence;
        androidx.appcompat.widget.u uVar = this.f609v;
        if (uVar != null) {
            uVar.setWindowTitle(charSequence);
            return;
        }
        if (L0() != null) {
            L0().w(charSequence);
            return;
        }
        TextView textView = this.G;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void Q0(Configuration configuration, l0.i iVar) {
        j.d(configuration, iVar);
    }

    public boolean R() {
        return P(true);
    }

    void R0(l0.i iVar) {
        j.c(iVar);
    }

    final boolean S0() {
        ViewGroup viewGroup;
        return this.E && (viewGroup = this.F) != null && viewGroup.isLaidOut();
    }

    l0.i U(Context context) {
        l0.i iVarQ;
        if (Build.VERSION.SDK_INT >= 33 || (iVarQ = androidx.appcompat.app.f.q()) == null) {
            return null;
        }
        l0.i iVarQ0 = q0(context.getApplicationContext().getResources().getConfiguration());
        l0.i iVarB = s.b(iVarQ, iVarQ0);
        return iVarB.e() ? iVarQ0 : iVarB;
    }

    boolean U0() {
        if (this.f599l0 == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateR0 = r0(0, false);
        return (panelFeatureStateR0 != null && panelFeatureStateR0.f628o) || this.f612y != null;
    }

    public androidx.appcompat.view.b V0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f612y;
        if (bVar != null) {
            bVar.c();
        }
        h hVar = new h(aVar);
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            androidx.appcompat.view.b bVarX = aVarR.x(hVar);
            this.f612y = bVarX;
            if (bVarX != null && (dVar = this.f605r) != null) {
                dVar.c(bVarX);
            }
        }
        if (this.f612y == null) {
            this.f612y = W0(hVar);
        }
        b1();
        return this.f612y;
    }

    void W(int i10, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i10 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.Q;
                if (i10 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i10];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f623j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f628o) && !this.V) {
            this.f604q.d(this.f603p.getCallback(), i10, menu);
        }
    }

    androidx.appcompat.view.b W0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarF;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        h0();
        androidx.appcompat.view.b bVar = this.f612y;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof h)) {
            aVar = new h(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.f605r;
        if (dVar3 == null || this.V) {
            bVarF = null;
        } else {
            try {
                bVarF = dVar3.f(aVar);
            } catch (AbstractMethodError unused) {
                bVarF = null;
            }
        }
        if (bVarF != null) {
            this.f612y = bVarF;
        } else {
            if (this.f613z == null) {
                if (this.N) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f602o.getTheme();
                    theme.resolveAttribute(j.a.f13837f, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f602o.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f602o, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f602o;
                    }
                    this.f613z = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, j.a.f13840i);
                    this.A = popupWindow;
                    androidx.core.widget.l.b(popupWindow, 2);
                    this.A.setContentView(this.f613z);
                    this.A.setWidth(-1);
                    dVar.getTheme().resolveAttribute(j.a.f13833b, typedValue, true);
                    this.f613z.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.A.setHeight(-2);
                    this.B = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.F.findViewById(j.f.f13911h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m0()));
                        this.f613z = (ActionBarContextView) viewStubCompat.inflate();
                    }
                }
            }
            if (this.f613z != null) {
                h0();
                this.f613z.killMode();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.f613z.getContext(), this.f613z, aVar, this.A == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.f613z.initForMode(eVar);
                    this.f612y = eVar;
                    if (S0()) {
                        this.f613z.setAlpha(0.0f);
                        f1 f1VarB = y0.e(this.f613z).b(1.0f);
                        this.C = f1VarB;
                        f1VarB.g(new e());
                    } else {
                        this.f613z.setAlpha(1.0f);
                        this.f613z.setVisibility(0);
                        if (this.f613z.getParent() instanceof View) {
                            y0.g0((View) this.f613z.getParent());
                        }
                    }
                    if (this.A != null) {
                        this.f603p.getDecorView().post(this.B);
                    }
                } else {
                    this.f612y = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f612y;
        if (bVar2 != null && (dVar2 = this.f605r) != null) {
            dVar2.c(bVar2);
        }
        b1();
        return this.f612y;
    }

    void X(androidx.appcompat.view.menu.e eVar) {
        if (this.P) {
            return;
        }
        this.P = true;
        this.f609v.dismissPopups();
        Window.Callback callbackT0 = t0();
        if (callbackT0 != null && !this.V) {
            callbackT0.onPanelClosed(com.karumi.dexter.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, eVar);
        }
        this.P = false;
    }

    void Z(int i10) {
        a0(r0(i10, true), true);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateK0;
        Window.Callback callbackT0 = t0();
        if (callbackT0 == null || this.V || (panelFeatureStateK0 = k0(eVar.F())) == null) {
            return false;
        }
        return callbackT0.onMenuItemSelected(panelFeatureStateK0.f614a, menuItem);
    }

    void a0(PanelFeatureState panelFeatureState, boolean z10) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.u uVar;
        if (z10 && panelFeatureState.f614a == 0 && (uVar = this.f609v) != null && uVar.isOverflowMenuShowing()) {
            X(panelFeatureState.f623j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f602o.getSystemService("window");
        if (windowManager != null && panelFeatureState.f628o && (viewGroup = panelFeatureState.f620g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                W(panelFeatureState.f614a, panelFeatureState, null);
            }
        }
        panelFeatureState.f626m = false;
        panelFeatureState.f627n = false;
        panelFeatureState.f628o = false;
        panelFeatureState.f621h = null;
        panelFeatureState.f630q = true;
        if (this.R == panelFeatureState) {
            this.R = null;
        }
        if (panelFeatureState.f614a == 0) {
            b1();
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        O0(true);
    }

    void b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zU0 = U0();
            if (zU0 && this.f600m0 == null) {
                this.f600m0 = l.b(this.f599l0, this);
            } else {
                if (zU0 || (onBackInvokedCallback = this.f600m0) == null) {
                    return;
                }
                l.c(this.f599l0, onBackInvokedCallback);
                this.f600m0 = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View d0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        if (this.f597j0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f602o.obtainStyledAttributes(j.j.A0);
            String string = typedArrayObtainStyledAttributes.getString(j.j.E0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f597j0 = new androidx.appcompat.app.p();
            } else {
                try {
                    this.f597j0 = (androidx.appcompat.app.p) this.f602o.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.f597j0 = new androidx.appcompat.app.p();
                }
            }
        }
        boolean z11 = f585o0;
        boolean zT0 = false;
        if (z11) {
            if (this.f598k0 == null) {
                this.f598k0 = new androidx.appcompat.app.r();
            }
            if (this.f598k0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zT0 = T0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zT0 = true;
                }
                z10 = zT0;
            }
        } else {
            z10 = zT0;
        }
        return this.f597j0.r(view, str, context, attributeSet, z10, z11, true, u0.c());
    }

    final int d1(x1 x1Var, Rect rect) {
        int iL;
        boolean z10;
        boolean z11;
        if (x1Var != null) {
            iL = x1Var.l();
        } else {
            iL = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.f613z;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f613z.getLayoutParams();
            boolean z12 = true;
            if (this.f613z.isShown()) {
                if (this.f595h0 == null) {
                    this.f595h0 = new Rect();
                    this.f596i0 = new Rect();
                }
                Rect rect2 = this.f595h0;
                Rect rect3 = this.f596i0;
                if (x1Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(x1Var.j(), x1Var.l(), x1Var.k(), x1Var.i());
                }
                v0.a(this.F, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                x1 x1VarE = y0.E(this.F);
                int iJ = x1VarE == null ? 0 : x1VarE.j();
                int iK = x1VarE == null ? 0 : x1VarE.k();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.H != null) {
                    View view = this.H;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iJ || marginLayoutParams2.rightMargin != iK) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iJ;
                            marginLayoutParams2.rightMargin = iK;
                            this.H.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f602o);
                    this.H = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iJ;
                    layoutParams.rightMargin = iK;
                    this.F.addView(this.H, -1, layoutParams);
                }
                View view3 = this.H;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    e1(this.H);
                }
                if (!this.M && z12) {
                    iL = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.f613z.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.H;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iL;
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        i0();
        ((ViewGroup) this.F.findViewById(R.id.content)).addView(view, layoutParams);
        this.f604q.c(this.f603p.getCallback());
    }

    void e0() {
        androidx.appcompat.view.menu.e eVar;
        androidx.appcompat.widget.u uVar = this.f609v;
        if (uVar != null) {
            uVar.dismissPopups();
        }
        if (this.A != null) {
            this.f603p.getDecorView().removeCallbacks(this.B);
            if (this.A.isShowing()) {
                try {
                    this.A.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.A = null;
        }
        h0();
        PanelFeatureState panelFeatureStateR0 = r0(0, false);
        if (panelFeatureStateR0 == null || (eVar = panelFeatureStateR0.f623j) == null) {
            return;
        }
        eVar.close();
    }

    boolean f0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f601n;
        if (((obj instanceof q0.t.a) || (obj instanceof androidx.appcompat.app.o)) && (decorView = this.f603p.getDecorView()) != null && q0.t.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f604q.b(this.f603p.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? C0(keyCode, keyEvent) : F0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.f
    public Context g(Context context) {
        Context context2;
        this.T = true;
        int iA0 = A0(context, V());
        if (androidx.appcompat.app.f.u(context)) {
            androidx.appcompat.app.f.O(context);
        }
        l0.i iVarU = U(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(b0(context2, iA0, iVarU, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(b0(context2, iA0, iVarU, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f587q0) {
            return super.g(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationB0 = b0(context2, iA0, iVarU, !configuration2.equals(configuration3) ? l0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, j.i.f13972g);
        dVar.a(configurationB0);
        try {
            if (context2.getTheme() != null) {
                f0.h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(dVar);
    }

    void g0(int i10) {
        PanelFeatureState panelFeatureStateR0;
        PanelFeatureState panelFeatureStateR1 = r0(i10, true);
        if (panelFeatureStateR1.f623j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateR1.f623j.U(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateR1.f632s = bundle;
            }
            panelFeatureStateR1.f623j.i0();
            panelFeatureStateR1.f623j.clear();
        }
        panelFeatureStateR1.f631r = true;
        panelFeatureStateR1.f630q = true;
        if ((i10 != 108 && i10 != 0) || this.f609v == null || (panelFeatureStateR0 = r0(0, false)) == null) {
            return;
        }
        panelFeatureStateR0.f626m = false;
        N0(panelFeatureStateR0, null);
    }

    void h0() {
        f1 f1Var = this.C;
        if (f1Var != null) {
            f1Var.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public View j(int i10) {
        i0();
        return this.f603p.findViewById(i10);
    }

    PanelFeatureState k0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.Q;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
            if (panelFeatureState != null && panelFeatureState.f623j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public Context l() {
        return this.f602o;
    }

    final Context m0() {
        androidx.appcompat.app.a aVarR = r();
        Context contextJ = aVarR != null ? aVarR.j() : null;
        return contextJ == null ? this.f602o : contextJ;
    }

    @Override // androidx.appcompat.app.f
    public int n() {
        return this.X;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return d0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater p() {
        if (this.f607t == null) {
            u0();
            androidx.appcompat.app.a aVar = this.f606s;
            this.f607t = new androidx.appcompat.view.g(aVar != null ? aVar.j() : this.f602o);
        }
        return this.f607t;
    }

    l0.i q0(Configuration configuration) {
        return j.b(configuration);
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.app.a r() {
        u0();
        return this.f606s;
    }

    protected PanelFeatureState r0(int i10, boolean z10) {
        PanelFeatureState[] panelFeatureStateArr = this.Q;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i10) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i10 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.Q = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i10);
        panelFeatureStateArr[i10] = panelFeatureState2;
        return panelFeatureState2;
    }

    @Override // androidx.appcompat.app.f
    public void s() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f602o);
        if (layoutInflaterFrom.getFactory() == null) {
            q0.u.a(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    final CharSequence s0() {
        Object obj = this.f601n;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f608u;
    }

    @Override // androidx.appcompat.app.f
    public void t() {
        if (L0() == null || r().k()) {
            return;
        }
        y0(0);
    }

    final Window.Callback t0() {
        return this.f603p.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void v(Configuration configuration) {
        androidx.appcompat.app.a aVarR;
        if (this.K && this.E && (aVarR = r()) != null) {
            aVarR.l(configuration);
        }
        androidx.appcompat.widget.g.b().g(this.f602o);
        this.W = new Configuration(this.f602o.getResources().getConfiguration());
        Q(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void w(Bundle bundle) {
        String strC;
        this.T = true;
        P(false);
        j0();
        Object obj = this.f601n;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.k.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarL0 = L0();
                if (aVarL0 == null) {
                    this.f594g0 = true;
                } else {
                    aVarL0.q(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.W = new Configuration(this.f602o.getResources().getConfiguration());
        this.U = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    public void x() {
        if (this.f601n instanceof Activity) {
            androidx.appcompat.app.f.D(this);
        }
        if (this.f591d0) {
            this.f603p.getDecorView().removeCallbacks(this.f593f0);
        }
        this.V = true;
        if (this.X != -100) {
            Object obj = this.f601n;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f584n0.put(this.f601n.getClass().getName(), Integer.valueOf(this.X));
            } else {
                f584n0.remove(this.f601n.getClass().getName());
            }
        } else {
            f584n0.remove(this.f601n.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.f606s;
        if (aVar != null) {
            aVar.m();
        }
        Y();
    }

    @Override // androidx.appcompat.app.f
    public void y(Bundle bundle) {
        i0();
    }

    @Override // androidx.appcompat.app.f
    public void z() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.v(true);
        }
    }

    public boolean z0() {
        return this.D;
    }

    AppCompatDelegateImpl(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        androidx.appcompat.app.c cVarY0;
        this.C = null;
        this.D = true;
        this.X = -100;
        this.f593f0 = new a();
        this.f602o = context;
        this.f605r = dVar;
        this.f601n = obj;
        if (this.X == -100 && (obj instanceof Dialog) && (cVarY0 = Y0()) != null) {
            this.X = cVarY0.F().n();
        }
        if (this.X == -100) {
            androidx.collection.t tVar = f584n0;
            Integer num = (Integer) tVar.get(obj.getClass().getName());
            if (num != null) {
                this.X = num.intValue();
                tVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            T(window);
        }
        androidx.appcompat.widget.g.h();
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.e0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.f
    public void A(Bundle bundle) {
    }

    void J0(ViewGroup viewGroup) {
    }
}
