package androidx.credentials.playservices.controllers.identityauth;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class HiddenActivity extends Activity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2926e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ResultReceiver f2927a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2928c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    private final void a(String str) {
        PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("EXTRA_FLOW_PENDING_INTENT");
        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
        if (pendingIntent == null) {
            e(str);
            return;
        }
        try {
            this.f2928c = true;
            try {
                startIntentSenderForResult(pendingIntent.getIntentSender(), intExtra, null, 0, 0, 0, null);
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                d(str, e);
            }
        } catch (IntentSender.SendIntentException e11) {
            e = e11;
        }
    }

    private final void b(Bundle bundle) {
        if (bundle != null) {
            this.f2928c = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
    }

    private final void c(ResultReceiver resultReceiver, String str, String str2) {
        w0.a.f17895a.d(resultReceiver, str, str2);
        finish();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void d(String str, IntentSender.SendIntentException sendIntentException) {
        switch (str.hashCode()) {
            case -441061071:
                if (str.equals("BEGIN_SIGN_IN")) {
                    ResultReceiver resultReceiver = this.f2927a;
                    k.c(resultReceiver);
                    c(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + sendIntentException.getMessage());
                    break;
                }
                break;
            case 15545322:
                if (str.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                    ResultReceiver resultReceiver2 = this.f2927a;
                    k.c(resultReceiver2);
                    c(resultReceiver2, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + sendIntentException.getMessage());
                    break;
                }
                break;
            case 1246634622:
                if (str.equals("CREATE_PASSWORD")) {
                    ResultReceiver resultReceiver3 = this.f2927a;
                    k.c(resultReceiver3);
                    c(resultReceiver3, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + sendIntentException.getMessage());
                    break;
                }
                break;
            case 1980564212:
                if (str.equals("SIGN_IN_INTENT")) {
                    ResultReceiver resultReceiver4 = this.f2927a;
                    k.c(resultReceiver4);
                    c(resultReceiver4, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + sendIntentException.getMessage());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void e(String str) {
        switch (str.hashCode()) {
            case -441061071:
                if (str.equals("BEGIN_SIGN_IN")) {
                    ResultReceiver resultReceiver = this.f2927a;
                    k.c(resultReceiver);
                    c(resultReceiver, "GET_UNKNOWN", "internal error during the begin sign in operation");
                    break;
                }
                break;
            case 15545322:
                if (str.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                    ResultReceiver resultReceiver2 = this.f2927a;
                    k.c(resultReceiver2);
                    c(resultReceiver2, "CREATE_UNKNOWN", "internal error during public key credential creation");
                    break;
                }
                break;
            case 1246634622:
                if (str.equals("CREATE_PASSWORD")) {
                    ResultReceiver resultReceiver3 = this.f2927a;
                    k.c(resultReceiver3);
                    c(resultReceiver3, "CREATE_UNKNOWN", "internal error during password creation");
                    break;
                }
                break;
            case 1980564212:
                if (str.equals("SIGN_IN_INTENT")) {
                    ResultReceiver resultReceiver4 = this.f2927a;
                    k.c(resultReceiver4);
                    c(resultReceiver4, "GET_UNKNOWN", "internal error during the sign-in intent operation");
                    break;
                }
                break;
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        ResultReceiver resultReceiver = this.f2927a;
        if (resultReceiver != null) {
            w0.a.f17895a.e(resultReceiver, i10, i11, intent);
        }
        this.f2928c = false;
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("TYPE");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f2927a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        b(bundle);
        if (this.f2928c) {
            return;
        }
        if (stringExtra == null) {
            finish();
        } else {
            a(stringExtra);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        k.f(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f2928c);
        super.onSaveInstanceState(outState);
    }
}
