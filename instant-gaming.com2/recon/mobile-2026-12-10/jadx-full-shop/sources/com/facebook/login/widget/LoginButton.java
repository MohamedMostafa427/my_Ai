package com.facebook.login.widget;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.FacebookButtonBase;
import com.facebook.Profile;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.s;
import com.facebook.internal.y0;
import com.facebook.k;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginTargetApp;
import com.facebook.login.c0;
import com.facebook.login.d0;
import com.facebook.login.e0;
import com.facebook.login.t;
import com.facebook.m;
import com.facebook.o;
import com.facebook.z;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class LoginButton extends FacebookButtonBase {
    private static final int MAX_BUTTON_TRANSPARENCY = 255;
    private static final int MIN_BUTTON_TRANSPARENCY = 0;
    private k accessTokenTracker;
    private h.b androidXLoginCaller;
    private m callbackManager;
    private boolean confirmLogout;
    private Float customButtonRadius;
    private int customButtonTransparency;
    private final String loggerID;
    private z7.f loginManagerLazy;
    private String loginText;
    private String logoutText;
    private final b properties;
    private boolean toolTipChecked;
    private long toolTipDisplayTime;
    private ToolTipMode toolTipMode;
    private ToolTipPopup toolTipPopup;
    private ToolTipPopup.Style toolTipStyle;
    public static final a Companion = new a(null);
    private static final String TAG = LoginButton.class.getName();

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.facebook.login.widget.LoginButton$ToolTipMode, still in use, count: 1, list:
      (r0v0 com.facebook.login.widget.LoginButton$ToolTipMode) from 0x0032: SPUT (r0v0 com.facebook.login.widget.LoginButton$ToolTipMode) (LINE:51) com.facebook.login.widget.LoginButton.ToolTipMode.c com.facebook.login.widget.LoginButton$ToolTipMode
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class ToolTipMode {
        AUTOMATIC("automatic", 0),
        DISPLAY_ALWAYS("display_always", 1),
        NEVER_DISPLAY("never_display", 2);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ToolTipMode f8618c = new ToolTipMode("automatic", 0);
        private final int intValue;
        private final String stringValue;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8617a = new a(null);

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            public final ToolTipMode a(int i10) {
                for (ToolTipMode toolTipMode : ToolTipMode.values()) {
                    if (toolTipMode.c() == i10) {
                        return toolTipMode;
                    }
                }
                return null;
            }

            public final ToolTipMode b() {
                return ToolTipMode.f8618c;
            }

            private a() {
            }
        }

        static {
        }

        private ToolTipMode(String str, int i10) {
            super(str, i);
            this.stringValue = str;
            this.intValue = i10;
        }

        public static ToolTipMode valueOf(String str) {
            return (ToolTipMode) Enum.valueOf(ToolTipMode.class, str);
        }

        public static ToolTipMode[] values() {
            return (ToolTipMode[]) f8622j.clone();
        }

        public final int c() {
            return this.intValue;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DefaultAudience f8623a = DefaultAudience.FRIENDS;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f8624b = kotlin.collections.k.l();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LoginBehavior f8625c = LoginBehavior.NATIVE_WITH_FALLBACK;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f8626d = "rerequest";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private LoginTargetApp f8627e = LoginTargetApp.FACEBOOK;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8628f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f8629g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f8630h;

        public final void a() {
            this.f8624b = kotlin.collections.k.l();
        }

        public final String b() {
            return this.f8626d;
        }

        public final DefaultAudience c() {
            return this.f8623a;
        }

        public final LoginBehavior d() {
            return this.f8625c;
        }

        public final LoginTargetApp e() {
            return this.f8627e;
        }

        public final String f() {
            return this.f8629g;
        }

        public final List g() {
            return this.f8624b;
        }

        public final boolean h() {
            return this.f8630h;
        }

        public final boolean i() {
            return this.f8628f;
        }

        public final void j(String str) {
            kotlin.jvm.internal.j.f(str, "<set-?>");
            this.f8626d = str;
        }

        public final void k(DefaultAudience defaultAudience) {
            kotlin.jvm.internal.j.f(defaultAudience, "<set-?>");
            this.f8623a = defaultAudience;
        }

        public final void l(LoginBehavior loginBehavior) {
            kotlin.jvm.internal.j.f(loginBehavior, "<set-?>");
            this.f8625c = loginBehavior;
        }

        public final void m(LoginTargetApp loginTargetApp) {
            kotlin.jvm.internal.j.f(loginTargetApp, "<set-?>");
            this.f8627e = loginTargetApp;
        }

        public final void n(String str) {
            this.f8629g = str;
        }

        public final void o(List list) {
            kotlin.jvm.internal.j.f(list, "<set-?>");
            this.f8624b = list;
        }

        public final void p(boolean z10) {
            this.f8630h = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    protected class c implements View.OnClickListener {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(t loginManager, DialogInterface dialogInterface, int i10) {
            if (m4.a.c(c.class)) {
                return;
            }
            try {
                kotlin.jvm.internal.j.f(loginManager, "$loginManager");
                loginManager.u();
            } catch (Throwable th) {
                m4.a.b(th, c.class);
            }
        }

        protected t b() {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                t tVarC = t.f8587j.c();
                tVarC.C(LoginButton.this.getDefaultAudience());
                tVarC.F(LoginButton.this.getLoginBehavior());
                tVarC.G(c());
                tVarC.B(LoginButton.this.getAuthType());
                tVarC.E(d());
                tVarC.J(LoginButton.this.getShouldSkipAccountDeduplication());
                tVarC.H(LoginButton.this.getMessengerPageId());
                tVarC.I(LoginButton.this.getResetMessengerState());
                return tVarC;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        }

        protected final LoginTargetApp c() {
            if (m4.a.c(this)) {
                return null;
            }
            try {
                return LoginTargetApp.FACEBOOK;
            } catch (Throwable th) {
                m4.a.b(th, this);
                return null;
            }
        }

        protected final boolean d() {
            m4.a.c(this);
            return false;
        }

        protected final void e() {
            if (m4.a.c(this)) {
                return;
            }
            try {
                t tVarB = b();
                h.b bVar = LoginButton.this.androidXLoginCaller;
                if (bVar != null) {
                    i.a aVarA = bVar.a();
                    kotlin.jvm.internal.j.d(aVarA, "null cannot be cast to non-null type com.facebook.login.LoginManager.FacebookLoginActivityResultContract");
                    t.c cVar = (t.c) aVarA;
                    m callbackManager = LoginButton.this.getCallbackManager();
                    if (callbackManager == null) {
                        callbackManager = new CallbackManagerImpl();
                    }
                    cVar.f(callbackManager);
                    bVar.b(LoginButton.this.getProperties().g());
                    return;
                }
                if (LoginButton.this.getFragment() != null) {
                    Fragment fragment = LoginButton.this.getFragment();
                    if (fragment != null) {
                        LoginButton loginButton = LoginButton.this;
                        tVarB.r(fragment, loginButton.getProperties().g(), loginButton.getLoggerID());
                        return;
                    }
                    return;
                }
                if (LoginButton.this.getNativeFragment() == null) {
                    tVarB.p(LoginButton.this.getActivity(), LoginButton.this.getProperties().g(), LoginButton.this.getLoggerID());
                    return;
                }
                android.app.Fragment nativeFragment = LoginButton.this.getNativeFragment();
                if (nativeFragment != null) {
                    LoginButton loginButton2 = LoginButton.this;
                    tVarB.q(nativeFragment, loginButton2.getProperties().g(), loginButton2.getLoggerID());
                }
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }

        protected final void f(Context context) {
            String string;
            if (m4.a.c(this)) {
                return;
            }
            try {
                kotlin.jvm.internal.j.f(context, "context");
                final t tVarB = b();
                if (!LoginButton.this.confirmLogout) {
                    tVarB.u();
                    return;
                }
                String string2 = LoginButton.this.getResources().getString(c0.f8515d);
                kotlin.jvm.internal.j.e(string2, "resources.getString(R.st…loginview_log_out_action)");
                String string3 = LoginButton.this.getResources().getString(c0.f8512a);
                kotlin.jvm.internal.j.e(string3, "resources.getString(R.st…_loginview_cancel_action)");
                Profile profileB = Profile.f7302l.b();
                if ((profileB != null ? profileB.c() : null) != null) {
                    n nVar = n.f15029a;
                    String string4 = LoginButton.this.getResources().getString(c0.f8517f);
                    kotlin.jvm.internal.j.e(string4, "resources.getString(R.st…k_loginview_logged_in_as)");
                    string = String.format(string4, Arrays.copyOf(new Object[]{profileB.c()}, 1));
                    kotlin.jvm.internal.j.e(string, "format(format, *args)");
                } else {
                    string = LoginButton.this.getResources().getString(c0.f8518g);
                    kotlin.jvm.internal.j.e(string, "{\n          resources.ge…using_facebook)\n        }");
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setMessage(string).setCancelable(true).setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: com.facebook.login.widget.f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        LoginButton.c.g(tVarB, dialogInterface, i10);
                    }
                }).setNegativeButton(string3, (DialogInterface.OnClickListener) null);
                builder.create().show();
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    if (m4.a.c(this)) {
                        return;
                    }
                    try {
                        kotlin.jvm.internal.j.f(v10, "v");
                        LoginButton.this.callExternalOnClickListener(v10);
                        AccessToken.c cVar = AccessToken.f7143p;
                        AccessToken accessTokenE = cVar.e();
                        boolean zG = cVar.g();
                        if (zG) {
                            Context context = LoginButton.this.getContext();
                            kotlin.jvm.internal.j.e(context, "context");
                            f(context);
                        } else {
                            e();
                        }
                        com.facebook.appevents.f fVar = new com.facebook.appevents.f(LoginButton.this.getContext());
                        Bundle bundle = new Bundle();
                        bundle.putInt("logging_in", accessTokenE != null ? 0 : 1);
                        bundle.putInt("access_token_expired", zG ? 1 : 0);
                        fVar.g("fb_login_view_usage", bundle);
                    } catch (Throwable th) {
                        m4.a.b(th, this);
                    }
                } catch (Throwable th2) {
                    m4.a.b(th2, this);
                }
            } catch (Throwable th3) {
                m4.a.b(th3, this);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8632a;

        static {
            int[] iArr = new int[ToolTipMode.values().length];
            try {
                iArr[ToolTipMode.AUTOMATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToolTipMode.DISPLAY_ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToolTipMode.NEVER_DISPLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8632a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class e extends k {
        e() {
        }

        @Override // com.facebook.k
        protected void d(AccessToken accessToken, AccessToken accessToken2) {
            LoginButton.this.setButtonText();
            LoginButton.this.setButtonIcon();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected LoginButton(Context context, AttributeSet attributeSet, int i10, int i11, String analyticsButtonCreatedEventName, String analyticsButtonTappedEventName) {
        super(context, attributeSet, i10, i11, analyticsButtonCreatedEventName, analyticsButtonTappedEventName);
        kotlin.jvm.internal.j.f(context, "context");
        kotlin.jvm.internal.j.f(analyticsButtonCreatedEventName, "analyticsButtonCreatedEventName");
        kotlin.jvm.internal.j.f(analyticsButtonTappedEventName, "analyticsButtonTappedEventName");
        this.properties = new b();
        this.toolTipStyle = ToolTipPopup.Style.BLUE;
        this.toolTipMode = ToolTipMode.f8617a.b();
        this.toolTipDisplayTime = 6000L;
        this.loginManagerLazy = kotlin.a.b(new m8.a() { // from class: com.facebook.login.widget.LoginButton$loginManagerLazy$1
            @Override // m8.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final t invoke() {
                return t.f8587j.c();
            }
        });
        this.customButtonTransparency = 255;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.j.e(string, "randomUUID().toString()");
        this.loggerID = string;
    }

    private final void checkToolTipSettings() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            int i10 = d.f8632a[this.toolTipMode.ordinal()];
            if (i10 == 1) {
                final String strK = y0.K(getContext());
                z.w().execute(new Runnable() { // from class: com.facebook.login.widget.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        LoginButton.checkToolTipSettings$lambda$3(strK, this);
                    }
                });
            } else {
                if (i10 != 2) {
                    return;
                }
                String string = getResources().getString(c0.f8519h);
                kotlin.jvm.internal.j.e(string, "resources.getString(R.st…facebook_tooltip_default)");
                displayToolTip(string);
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkToolTipSettings$lambda$3(String appId, final LoginButton this$0) {
        kotlin.jvm.internal.j.f(appId, "$appId");
        kotlin.jvm.internal.j.f(this$0, "this$0");
        final s sVarV = FetchedAppSettingsManager.v(appId, false);
        this$0.getActivity().runOnUiThread(new Runnable() { // from class: com.facebook.login.widget.c
            @Override // java.lang.Runnable
            public final void run() {
                LoginButton.checkToolTipSettings$lambda$3$lambda$2(this.f8653a, sVarV);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkToolTipSettings$lambda$3$lambda$2(LoginButton this$0, s sVar) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.showToolTipPerSettings(sVar);
    }

    private final void displayToolTip(String str) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            ToolTipPopup toolTipPopup = new ToolTipPopup(str, this);
            toolTipPopup.h(this.toolTipStyle);
            toolTipPopup.g(this.toolTipDisplayTime);
            toolTipPopup.i();
            this.toolTipPopup = toolTipPopup;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final int measureButtonWidth(String str) {
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            return getCompoundPaddingLeft() + getCompoundDrawablePadding() + measureTextWidth(str) + getCompoundPaddingRight();
        } catch (Throwable th) {
            m4.a.b(th, this);
            return 0;
        }
    }

    private final void showToolTipPerSettings(s sVar) {
        if (m4.a.c(this) || sVar == null) {
            return;
        }
        try {
            if (sVar.m() && getVisibility() == 0) {
                displayToolTip(sVar.l());
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void clearPermissions() {
        this.properties.a();
    }

    @Override // com.facebook.FacebookButtonBase
    protected void configureButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            super.configureButton(context, attributeSet, i10, i11);
            setInternalOnClickListener(getNewLoginClickListener());
            parseLoginButtonAttributes(context, attributeSet, i10, i11);
            if (isInEditMode()) {
                setBackgroundColor(f0.h.d(getResources(), f4.a.f13309a, null));
                setLoginText("Continue with Facebook");
            } else {
                this.accessTokenTracker = new e();
            }
            setButtonText();
            setButtonRadius();
            setButtonTransparency();
            setButtonIcon();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void dismissToolTip() {
        ToolTipPopup toolTipPopup = this.toolTipPopup;
        if (toolTipPopup != null) {
            toolTipPopup.d();
        }
        this.toolTipPopup = null;
    }

    public final String getAuthType() {
        return this.properties.b();
    }

    public final m getCallbackManager() {
        return this.callbackManager;
    }

    public final DefaultAudience getDefaultAudience() {
        return this.properties.c();
    }

    @Override // com.facebook.FacebookButtonBase
    protected int getDefaultRequestCode() {
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            return CallbackManagerImpl.RequestCodeOffset.Login.b();
        } catch (Throwable th) {
            m4.a.b(th, this);
            return 0;
        }
    }

    @Override // com.facebook.FacebookButtonBase
    protected int getDefaultStyleResource() {
        return d0.f8521a;
    }

    public final String getLoggerID() {
        return this.loggerID;
    }

    public final LoginBehavior getLoginBehavior() {
        return this.properties.d();
    }

    protected final int getLoginButtonContinueLabel() {
        return c0.f8514c;
    }

    protected final int getLoginButtonWidth(int i10) {
        if (m4.a.c(this)) {
            return 0;
        }
        try {
            Resources resources = getResources();
            String string = this.loginText;
            if (string == null) {
                string = resources.getString(c0.f8514c);
                int iMeasureButtonWidth = measureButtonWidth(string);
                if (View.resolveSize(iMeasureButtonWidth, i10) < iMeasureButtonWidth) {
                    string = resources.getString(c0.f8513b);
                }
            }
            return measureButtonWidth(string);
        } catch (Throwable th) {
            m4.a.b(th, this);
            return 0;
        }
    }

    protected final z7.f getLoginManagerLazy() {
        return this.loginManagerLazy;
    }

    public final LoginTargetApp getLoginTargetApp() {
        return this.properties.e();
    }

    public final String getLoginText() {
        return this.loginText;
    }

    public final String getLogoutText() {
        return this.logoutText;
    }

    public final String getMessengerPageId() {
        return this.properties.f();
    }

    protected c getNewLoginClickListener() {
        return new c();
    }

    public final List<String> getPermissions() {
        return this.properties.g();
    }

    protected final b getProperties() {
        return this.properties;
    }

    public final boolean getResetMessengerState() {
        return this.properties.h();
    }

    public final boolean getShouldSkipAccountDeduplication() {
        return this.properties.i();
    }

    public final long getToolTipDisplayTime() {
        return this.toolTipDisplayTime;
    }

    public final ToolTipMode getToolTipMode() {
        return this.toolTipMode;
    }

    public final ToolTipPopup.Style getToolTipStyle() {
        return this.toolTipStyle;
    }

    @Override // com.facebook.FacebookButtonBase, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (getContext() instanceof h.d) {
                Object context = getContext();
                kotlin.jvm.internal.j.d(context, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
                this.androidXLoginCaller = ((h.d) context).getActivityResultRegistry().m("facebook-login", ((t) this.loginManagerLazy.getValue()).i(this.callbackManager, this.loggerID), new h.a() { // from class: com.facebook.login.widget.e
                    @Override // h.a
                    public final void a(Object obj) {
                        LoginButton.onAttachedToWindow$lambda$0((m.a) obj);
                    }
                });
            }
            k kVar = this.accessTokenTracker;
            if (kVar == null || !kVar.c()) {
                return;
            }
            kVar.e();
            setButtonText();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            super.onDetachedFromWindow();
            h.b bVar = this.androidXLoginCaller;
            if (bVar != null) {
                bVar.d();
            }
            k kVar = this.accessTokenTracker;
            if (kVar != null) {
                kVar.f();
            }
            dismissToolTip();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // com.facebook.FacebookButtonBase, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(canvas, "canvas");
            super.onDraw(canvas);
            if (this.toolTipChecked || isInEditMode()) {
                return;
            }
            this.toolTipChecked = true;
            checkToolTipSettings();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            super.onLayout(z10, i10, i11, i12, i13);
            try {
                setButtonText();
            } catch (Throwable th) {
                th = th;
                m4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            int compoundPaddingTop = getCompoundPaddingTop() + ((int) Math.ceil(Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom))) + getCompoundPaddingBottom();
            Resources resources = getResources();
            int loginButtonWidth = getLoginButtonWidth(i10);
            String string = this.logoutText;
            if (string == null) {
                string = resources.getString(c0.f8516e);
                kotlin.jvm.internal.j.e(string, "resources.getString(R.st…loginview_log_out_button)");
            }
            setMeasuredDimension(View.resolveSize(Math.max(loginButtonWidth, measureButtonWidth(string)), i10), compoundPaddingTop);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onVisibilityChanged(View changedView, int i10) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(changedView, "changedView");
            super.onVisibilityChanged(changedView, i10);
            if (i10 != 0) {
                dismissToolTip();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    protected final void parseLoginButtonAttributes(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(context, "context");
            ToolTipMode.a aVar = ToolTipMode.f8617a;
            this.toolTipMode = aVar.b();
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, e0.W, i10, i11);
            kotlin.jvm.internal.j.e(typedArrayObtainStyledAttributes, "context\n            .the…efStyleAttr, defStyleRes)");
            try {
                this.confirmLogout = typedArrayObtainStyledAttributes.getBoolean(e0.X, true);
                setLoginText(typedArrayObtainStyledAttributes.getString(e0.f8524a0));
                setLogoutText(typedArrayObtainStyledAttributes.getString(e0.f8526b0));
                ToolTipMode toolTipModeA = aVar.a(typedArrayObtainStyledAttributes.getInt(e0.f8528c0, aVar.b().c()));
                if (toolTipModeA == null) {
                    toolTipModeA = aVar.b();
                }
                this.toolTipMode = toolTipModeA;
                int i12 = e0.Y;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    this.customButtonRadius = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(i12, 0.0f));
                }
                int integer = typedArrayObtainStyledAttributes.getInteger(e0.Z, 255);
                this.customButtonTransparency = integer;
                int iMax = Math.max(0, integer);
                this.customButtonTransparency = iMax;
                this.customButtonTransparency = Math.min(255, iMax);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void registerCallback(m callbackManager, o callback) {
        kotlin.jvm.internal.j.f(callbackManager, "callbackManager");
        kotlin.jvm.internal.j.f(callback, "callback");
        ((t) this.loginManagerLazy.getValue()).y(callbackManager, callback);
        if (this.callbackManager == null) {
            this.callbackManager = callbackManager;
        }
    }

    public final void setAuthType(String value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.properties.j(value);
    }

    protected final void setButtonIcon() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            setCompoundDrawablesWithIntrinsicBounds(k.a.b(getContext(), f4.b.f13310a), (Drawable) null, (Drawable) null, (Drawable) null);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @TargetApi(29)
    protected final void setButtonRadius() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Float f10 = this.customButtonRadius;
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                Drawable background = getBackground();
                if (Build.VERSION.SDK_INT >= 29 && (background instanceof StateListDrawable)) {
                    int stateCount = ((StateListDrawable) background).getStateCount();
                    for (int i10 = 0; i10 < stateCount; i10++) {
                        Drawable stateDrawable = ((StateListDrawable) background).getStateDrawable(i10);
                        GradientDrawable gradientDrawable = stateDrawable instanceof GradientDrawable ? (GradientDrawable) stateDrawable : null;
                        if (gradientDrawable != null) {
                            gradientDrawable.setCornerRadius(fFloatValue);
                        }
                    }
                }
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setCornerRadius(fFloatValue);
                }
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    protected final void setButtonText() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            Resources resources = getResources();
            if (!isInEditMode() && AccessToken.f7143p.g()) {
                String string = this.logoutText;
                if (string == null) {
                    string = resources.getString(c0.f8516e);
                }
                setText(string);
                return;
            }
            String str = this.loginText;
            if (str != null) {
                setText(str);
                return;
            }
            String string2 = resources.getString(getLoginButtonContinueLabel());
            kotlin.jvm.internal.j.e(string2, "resources.getString(loginButtonContinueLabel)");
            int width = getWidth();
            if (width != 0 && measureButtonWidth(string2) > width) {
                string2 = resources.getString(c0.f8513b);
                kotlin.jvm.internal.j.e(string2, "resources.getString(R.st…_loginview_log_in_button)");
            }
            setText(string2);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    protected final void setButtonTransparency() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            getBackground().setAlpha(this.customButtonTransparency);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void setDefaultAudience(DefaultAudience value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.properties.k(value);
    }

    public final void setLoginBehavior(LoginBehavior value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.properties.l(value);
    }

    protected final void setLoginManagerLazy(z7.f fVar) {
        kotlin.jvm.internal.j.f(fVar, "<set-?>");
        this.loginManagerLazy = fVar;
    }

    public final void setLoginTargetApp(LoginTargetApp value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.properties.m(value);
    }

    public final void setLoginText(String str) {
        this.loginText = str;
        setButtonText();
    }

    public final void setLogoutText(String str) {
        this.logoutText = str;
        setButtonText();
    }

    public final void setMessengerPageId(String str) {
        this.properties.n(str);
    }

    public final void setPermissions(String... permissions) {
        kotlin.jvm.internal.j.f(permissions, "permissions");
        this.properties.o(kotlin.collections.k.q(Arrays.copyOf(permissions, permissions.length)));
    }

    public final void setPublishPermissions(List<String> permissions) {
        kotlin.jvm.internal.j.f(permissions, "permissions");
        this.properties.o(permissions);
    }

    public final void setReadPermissions(List<String> permissions) {
        kotlin.jvm.internal.j.f(permissions, "permissions");
        this.properties.o(permissions);
    }

    public final void setResetMessengerState(boolean z10) {
        this.properties.p(z10);
    }

    public final void setToolTipDisplayTime(long j10) {
        this.toolTipDisplayTime = j10;
    }

    public final void setToolTipMode(ToolTipMode toolTipMode) {
        kotlin.jvm.internal.j.f(toolTipMode, "<set-?>");
        this.toolTipMode = toolTipMode;
    }

    public final void setToolTipStyle(ToolTipPopup.Style style) {
        kotlin.jvm.internal.j.f(style, "<set-?>");
        this.toolTipStyle = style;
    }

    public final void unregisterCallback(m callbackManager) {
        kotlin.jvm.internal.j.f(callbackManager, "callbackManager");
        ((t) this.loginManagerLazy.getValue()).N(callbackManager);
    }

    public final void setPermissions(List<String> value) {
        kotlin.jvm.internal.j.f(value, "value");
        this.properties.o(value);
    }

    public final void setPublishPermissions(String... permissions) {
        kotlin.jvm.internal.j.f(permissions, "permissions");
        this.properties.o(kotlin.collections.k.q(Arrays.copyOf(permissions, permissions.length)));
    }

    public final void setReadPermissions(String... permissions) {
        kotlin.jvm.internal.j.f(permissions, "permissions");
        this.properties.o(kotlin.collections.k.q(Arrays.copyOf(permissions, permissions.length)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(Context context) {
        this(context, null, 0, 0, "fb_login_button_create", "fb_login_button_did_tap");
        kotlin.jvm.internal.j.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, "fb_login_button_create", "fb_login_button_did_tap");
        kotlin.jvm.internal.j.f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginButton(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, "fb_login_button_create", "fb_login_button_did_tap");
        kotlin.jvm.internal.j.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$0(m.a aVar) {
    }
}
