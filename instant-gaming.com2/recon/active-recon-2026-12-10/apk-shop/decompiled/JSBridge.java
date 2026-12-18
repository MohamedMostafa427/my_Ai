package Model.Web;

import Model.AppReviewManager;
import Model.Enum.LoginMethod;
import Model.FlowType;
import a.o;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import c.i0;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class JSBridge {
    private final Activity activity;
    private final i0 contentManager;
    private final b.f coreWebMessager;
    private final Supplier<String> currentUrlProvider;
    private final o urlValidator;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17a;

        static {
            int[] iArr = new int[JSUserData.UserDataType.values().length];
            f17a = iArr;
            try {
                iArr[JSUserData.UserDataType.NATIVE_SHARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17a[JSUserData.UserDataType.CONSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17a[JSUserData.UserDataType.USER_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17a[JSUserData.UserDataType.ASK_REVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17a[JSUserData.UserDataType.LOGIN_GOOGLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17a[JSUserData.UserDataType.LOGIN_FACEBOOK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17a[JSUserData.UserDataType.TWO_FA_ACTIVATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public JSBridge(Context context, Activity activity, b.f fVar, Supplier<String> supplier) {
        this.activity = activity;
        this.coreWebMessager = fVar;
        this.contentManager = new i0(context);
        this.currentUrlProvider = supplier;
        this.urlValidator = new o(context);
    }

    public static /* synthetic */ void a(JSBridge jSBridge, JSUserData jSUserData) {
        if (jSBridge.urlValidator.e(jSBridge.currentUrlProvider.get())) {
            jSBridge.processSentData(jSUserData);
        }
    }

    private String getLoginRedirectUrl(JSUserData jSUserData) {
        HashMap<String, String> map;
        String str = jSUserData.redirectUrl;
        return ((str == null || str.isEmpty()) && (map = jSUserData.data) != null) ? map.get("redirect_url") : str;
    }

    private void processSentData(JSUserData jSUserData) {
        if (jSUserData == null) {
            return;
        }
        switch (a.f17a[jSUserData.dataType().ordinal()]) {
            case 1:
                nativeShare(jSUserData.data);
                return;
            case 2:
                processConsent(jSUserData.data);
                break;
            case 3:
                break;
            case 4:
                processReviewData(jSUserData.data);
                return;
            case 5:
                this.coreWebMessager.a(LoginMethod.GOOGLE, FlowType.LOGIN, getLoginRedirectUrl(jSUserData));
                return;
            case 6:
                this.coreWebMessager.a(LoginMethod.FACEBOOK, FlowType.LOGIN, getLoginRedirectUrl(jSUserData));
                return;
            case 7:
                HashMap<String, String> map = jSUserData.data;
                String str = map == null ? null : map.get("type");
                if (str != null && str.equalsIgnoreCase("fb")) {
                    this.coreWebMessager.i(LoginMethod.FACEBOOK, FlowType.TWOFA);
                    return;
                } else {
                    if (str == null || !str.equalsIgnoreCase("google")) {
                        return;
                    }
                    this.coreWebMessager.i(LoginMethod.GOOGLE, FlowType.TWOFA);
                    return;
                }
            default:
                return;
        }
        processUserData(jSUserData.data);
    }

    public void nativeShare(HashMap<String, String> map) {
        String str = map.get("title");
        if (str == null) {
            str = "";
        }
        String str2 = map.get(ImagesContract.URL);
        if (str2 != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.SUBJECT", str);
            intent.putExtra("android.intent.extra.TEXT", str2);
            this.activity.startActivity(Intent.createChooser(intent, str));
        }
    }

    public void processConsent(HashMap<String, String> map) {
        String str = map.get("analytics");
        if (str == null) {
            FirebaseAnalytics.getInstance(this.activity).setAnalyticsCollectionEnabled(false);
        } else {
            FirebaseAnalytics.getInstance(this.activity).setAnalyticsCollectionEnabled(Boolean.parseBoolean(str));
        }
    }

    public void processReviewData(HashMap<String, String> map) {
        String str = map.get("event_type_identifier");
        if (str == null || str.isEmpty()) {
            return;
        }
        new AppReviewManager(this.activity).showRateApp();
    }

    public void processUserData(HashMap<String, String> map) {
        String str = map.get("user_id");
        String str2 = map.get("usid");
        String str3 = map.get("lang");
        if (str != null) {
            this.contentManager.r(str);
        }
        if (str2 != null && !str2.isEmpty()) {
            this.contentManager.o(str2);
        }
        if (str3 == null || str3.isEmpty()) {
            return;
        }
        this.contentManager.s(str3);
    }

    @JavascriptInterface
    public void sendMessage(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        final JSUserData jSUserData = (JSUserData) new Gson().fromJson(str, JSUserData.class);
        this.activity.runOnUiThread(new Runnable() { // from class: Model.Web.g
            @Override // java.lang.Runnable
            public final void run() {
                JSBridge.a(this.f45a, jSUserData);
            }
        });
    }
}
