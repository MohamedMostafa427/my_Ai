package com.facebook.login;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceAuthDialog extends androidx.fragment.app.j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f8363p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f8364q = "device/login";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f8365r = "device/login_status";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f8366s = 1349174;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f8367a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f8368c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f8369e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DeviceAuthMethodHandler f8370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f8371i = new AtomicBoolean();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile com.facebook.d0 f8372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile ScheduledFuture f8373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile RequestState f8374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8375m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8376n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LoginClient.Request f8377o;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class RequestState implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8379a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8380c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f8381e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f8382h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f8383i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f8378j = new b(null);
        public static final Parcelable.Creator<RequestState> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public RequestState createFromParcel(Parcel parcel) {
                kotlin.jvm.internal.j.f(parcel, "parcel");
                return new RequestState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public RequestState[] newArray(int i10) {
                return new RequestState[i10];
            }
        }

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class b {
            public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
                this();
            }

            private b() {
            }
        }

        public RequestState() {
        }

        public final String a() {
            return this.f8379a;
        }

        public final long b() {
            return this.f8382h;
        }

        public final String c() {
            return this.f8381e;
        }

        public final String d() {
            return this.f8380c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final void e(long j10) {
            this.f8382h = j10;
        }

        public final void f(long j10) {
            this.f8383i = j10;
        }

        public final void g(String str) {
            this.f8381e = str;
        }

        public final void h(String str) {
            this.f8380c = str;
            kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
            String str2 = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.j.e(str2, "format(locale, format, *args)");
            this.f8379a = str2;
        }

        public final boolean i() {
            return this.f8383i != 0 && (new Date().getTime() - this.f8383i) - (this.f8382h * 1000) < 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            kotlin.jvm.internal.j.f(dest, "dest");
            dest.writeString(this.f8379a);
            dest.writeString(this.f8380c);
            dest.writeString(this.f8381e);
            dest.writeLong(this.f8382h);
            dest.writeLong(this.f8383i);
        }

        protected RequestState(Parcel parcel) {
            kotlin.jvm.internal.j.f(parcel, "parcel");
            this.f8379a = parcel.readString();
            this.f8380c = parcel.readString();
            this.f8381e = parcel.readString();
            this.f8382h = parcel.readLong();
            this.f8383i = parcel.readLong();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final b b(JSONObject jSONObject) throws JSONException {
            String strOptString;
            JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                String permission = jSONObjectOptJSONObject.optString("permission");
                kotlin.jvm.internal.j.e(permission, "permission");
                if (permission.length() != 0 && !kotlin.jvm.internal.j.a(permission, "installed") && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                arrayList2.add(permission);
                            }
                        } else if (strOptString.equals("granted")) {
                            arrayList.add(permission);
                        }
                    } else if (strOptString.equals("expired")) {
                        arrayList3.add(permission);
                    }
                }
            }
            return new b(arrayList, arrayList2, arrayList3);
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f8384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f8385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f8386c;

        public b(List grantedPermissions, List declinedPermissions, List expiredPermissions) {
            kotlin.jvm.internal.j.f(grantedPermissions, "grantedPermissions");
            kotlin.jvm.internal.j.f(declinedPermissions, "declinedPermissions");
            kotlin.jvm.internal.j.f(expiredPermissions, "expiredPermissions");
            this.f8384a = grantedPermissions;
            this.f8385b = declinedPermissions;
            this.f8386c = expiredPermissions;
        }

        public final List a() {
            return this.f8385b;
        }

        public final List b() {
            return this.f8386c;
        }

        public final List c() {
            return this.f8384a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c extends Dialog {
        c(androidx.fragment.app.p pVar, int i10) {
            super(pVar, i10);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (DeviceAuthDialog.this.z()) {
                super.onBackPressed();
            }
        }
    }

    private final void C(final String str, long j10, Long l10) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = null;
        Date date2 = j10 != 0 ? new Date(new Date().getTime() + (j10 * 1000)) : null;
        if ((l10 == null || l10.longValue() != 0) && l10 != null) {
            date = new Date(l10.longValue() * 1000);
        }
        final Date date3 = date;
        final Date date4 = date2;
        GraphRequest graphRequestX = GraphRequest.f7260n.x(new AccessToken(str, com.facebook.z.n(), "0", null, null, null, null, date2, null, date3, null, 1024, null), "me", new GraphRequest.b() { // from class: com.facebook.login.g
            @Override // com.facebook.GraphRequest.b
            public final void a(com.facebook.f0 f0Var) {
                DeviceAuthDialog.D(this.f8556a, str, date4, date3, f0Var);
            }
        });
        graphRequestX.F(HttpMethod.GET);
        graphRequestX.G(bundle);
        graphRequestX.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(DeviceAuthDialog this$0, String accessToken, Date date, Date date2, com.facebook.f0 response) {
        JSONException jSONException;
        EnumSet enumSetX;
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(accessToken, "$accessToken");
        kotlin.jvm.internal.j.f(response, "response");
        if (this$0.f8371i.get()) {
            return;
        }
        FacebookRequestError facebookRequestErrorB = response.b();
        if (facebookRequestErrorB != null) {
            FacebookException facebookExceptionE = facebookRequestErrorB.e();
            if (facebookExceptionE == null) {
                facebookExceptionE = new FacebookException();
            }
            this$0.B(facebookExceptionE);
            return;
        }
        try {
            JSONObject jSONObjectC = response.c();
            if (jSONObjectC == null) {
                try {
                    jSONObjectC = new JSONObject();
                } catch (JSONException e10) {
                    jSONException = e10;
                    this$0.B(new FacebookException(jSONException));
                    return;
                }
            }
            String string = jSONObjectC.getString("id");
            kotlin.jvm.internal.j.e(string, "jsonObject.getString(\"id\")");
            b bVarB = f8363p.b(jSONObjectC);
            String string2 = jSONObjectC.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            kotlin.jvm.internal.j.e(string2, "jsonObject.getString(\"name\")");
            RequestState requestState = this$0.f8374l;
            if (requestState != null) {
                g4.a.a(requestState.d());
            }
            com.facebook.internal.s sVarF = FetchedAppSettingsManager.f(com.facebook.z.n());
            if (!kotlin.jvm.internal.j.a((sVarF == null || (enumSetX = sVarF.x()) == null) ? null : Boolean.valueOf(enumSetX.contains(SmartLoginOption.RequireConfirm)), Boolean.TRUE) || this$0.f8376n) {
                this$0.t(string, bVarB, accessToken, date, date2);
            } else {
                this$0.f8376n = true;
                this$0.F(string, bVarB, accessToken, string2, date, date2);
            }
        } catch (JSONException e11) {
            jSONException = e11;
        }
    }

    private final void E() {
        RequestState requestState = this.f8374l;
        if (requestState != null) {
            requestState.f(new Date().getTime());
        }
        this.f8372j = w().l();
    }

    private final void F(final String str, final b bVar, final String str2, String str3, final Date date, final Date date2) {
        String string = getResources().getString(f4.e.f13328g);
        kotlin.jvm.internal.j.e(string, "resources.getString(R.st…login_confirmation_title)");
        String string2 = getResources().getString(f4.e.f13327f);
        kotlin.jvm.internal.j.e(string2, "resources.getString(R.st…confirmation_continue_as)");
        String string3 = getResources().getString(f4.e.f13326e);
        kotlin.jvm.internal.j.e(string3, "resources.getString(R.st…ogin_confirmation_cancel)");
        kotlin.jvm.internal.n nVar = kotlin.jvm.internal.n.f15029a;
        String str4 = String.format(string2, Arrays.copyOf(new Object[]{str3}, 1));
        kotlin.jvm.internal.j.e(str4, "format(format, *args)");
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(string).setCancelable(true).setNegativeButton(str4, new DialogInterface.OnClickListener() { // from class: com.facebook.login.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                DeviceAuthDialog.G(this.f8560a, str, bVar, str2, date, date2, dialogInterface, i10);
            }
        }).setPositiveButton(string3, new DialogInterface.OnClickListener() { // from class: com.facebook.login.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                DeviceAuthDialog.H(this.f8566a, dialogInterface, i10);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(DeviceAuthDialog this$0, String userId, b permissions, String accessToken, Date date, Date date2, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(userId, "$userId");
        kotlin.jvm.internal.j.f(permissions, "$permissions");
        kotlin.jvm.internal.j.f(accessToken, "$accessToken");
        this$0.t(userId, permissions, accessToken, date, date2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(DeviceAuthDialog this$0, DialogInterface dialogInterface, int i10) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        View viewX = this$0.x(false);
        Dialog dialog = this$0.getDialog();
        if (dialog != null) {
            dialog.setContentView(viewX);
        }
        LoginClient.Request request = this$0.f8377o;
        if (request != null) {
            this$0.L(request);
        }
    }

    private final void I() {
        RequestState requestState = this.f8374l;
        Long lValueOf = requestState != null ? Long.valueOf(requestState.b()) : null;
        if (lValueOf != null) {
            this.f8373k = DeviceAuthMethodHandler.f8388i.a().schedule(new Runnable() { // from class: com.facebook.login.d
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceAuthDialog.J(this.f8520a);
                }
            }, lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(DeviceAuthDialog this$0) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.E();
    }

    private final void K(RequestState requestState) {
        this.f8374l = requestState;
        TextView textView = this.f8368c;
        View view = null;
        if (textView == null) {
            kotlin.jvm.internal.j.u("confirmationCode");
            textView = null;
        }
        textView.setText(requestState.d());
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), g4.a.c(requestState.a()));
        TextView textView2 = this.f8369e;
        if (textView2 == null) {
            kotlin.jvm.internal.j.u("instructions");
            textView2 = null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.f8368c;
        if (textView3 == null) {
            kotlin.jvm.internal.j.u("confirmationCode");
            textView3 = null;
        }
        textView3.setVisibility(0);
        View view2 = this.f8367a;
        if (view2 == null) {
            kotlin.jvm.internal.j.u("progressBar");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        if (!this.f8376n && g4.a.f(requestState.d())) {
            new com.facebook.appevents.f(getContext()).f("fb_smart_login_service");
        }
        if (requestState.i()) {
            I();
        } else {
            E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(DeviceAuthDialog this$0, com.facebook.f0 response) {
        FacebookException facebookException;
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(response, "response");
        if (this$0.f8375m) {
            return;
        }
        if (response.b() != null) {
            FacebookRequestError facebookRequestErrorB = response.b();
            if (facebookRequestErrorB == null || (facebookException = facebookRequestErrorB.e()) == null) {
                facebookException = new FacebookException();
            }
            this$0.B(facebookException);
            return;
        }
        JSONObject jSONObjectC = response.c();
        if (jSONObjectC == null) {
            jSONObjectC = new JSONObject();
        }
        RequestState requestState = new RequestState();
        try {
            requestState.h(jSONObjectC.getString("user_code"));
            requestState.g(jSONObjectC.getString("code"));
            requestState.e(jSONObjectC.getLong("interval"));
            this$0.K(requestState);
        } catch (JSONException e10) {
            this$0.B(new FacebookException(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(DeviceAuthDialog this$0, com.facebook.f0 response) {
        FacebookException facebookException;
        kotlin.jvm.internal.j.f(this$0, "this$0");
        kotlin.jvm.internal.j.f(response, "response");
        if (this$0.f8371i.get()) {
            return;
        }
        FacebookRequestError facebookRequestErrorB = response.b();
        if (facebookRequestErrorB == null) {
            try {
                JSONObject jSONObjectC = response.c();
                if (jSONObjectC == null) {
                    jSONObjectC = new JSONObject();
                }
                String string = jSONObjectC.getString("access_token");
                kotlin.jvm.internal.j.e(string, "resultObject.getString(\"access_token\")");
                this$0.C(string, jSONObjectC.getLong("expires_in"), Long.valueOf(jSONObjectC.optLong("data_access_expiration_time")));
                return;
            } catch (JSONException e10) {
                this$0.B(new FacebookException(e10));
                return;
            }
        }
        int iG = facebookRequestErrorB.g();
        if (iG == f8366s || iG == 1349172) {
            this$0.I();
            return;
        }
        if (iG == 1349152) {
            RequestState requestState = this$0.f8374l;
            if (requestState != null) {
                g4.a.a(requestState.d());
            }
            LoginClient.Request request = this$0.f8377o;
            if (request != null) {
                this$0.L(request);
                return;
            } else {
                this$0.A();
                return;
            }
        }
        if (iG == 1349173) {
            this$0.A();
            return;
        }
        FacebookRequestError facebookRequestErrorB2 = response.b();
        if (facebookRequestErrorB2 == null || (facebookException = facebookRequestErrorB2.e()) == null) {
            facebookException = new FacebookException();
        }
        this$0.B(facebookException);
    }

    private final void t(String str, b bVar, String str2, Date date, Date date2) {
        DeviceAuthMethodHandler deviceAuthMethodHandler = this.f8370h;
        if (deviceAuthMethodHandler != null) {
            deviceAuthMethodHandler.u(str2, com.facebook.z.n(), str, bVar.c(), bVar.a(), bVar.b(), AccessTokenSource.DEVICE_AUTH, date, null, date2);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private final GraphRequest w() {
        Bundle bundle = new Bundle();
        RequestState requestState = this.f8374l;
        bundle.putString("code", requestState != null ? requestState.c() : null);
        bundle.putString("access_token", u());
        return GraphRequest.f7260n.B(null, f8365r, bundle, new GraphRequest.b() { // from class: com.facebook.login.e
            @Override // com.facebook.GraphRequest.b
            public final void a(com.facebook.f0 f0Var) {
                DeviceAuthDialog.r(this.f8522a, f0Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(DeviceAuthDialog this$0, View view) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        this$0.A();
    }

    protected void A() {
        if (this.f8371i.compareAndSet(false, true)) {
            RequestState requestState = this.f8374l;
            if (requestState != null) {
                g4.a.a(requestState.d());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.f8370h;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.s();
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    protected void B(FacebookException ex) {
        kotlin.jvm.internal.j.f(ex, "ex");
        if (this.f8371i.compareAndSet(false, true)) {
            RequestState requestState = this.f8374l;
            if (requestState != null) {
                g4.a.a(requestState.d());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.f8370h;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.t(ex);
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public void L(LoginClient.Request request) {
        kotlin.jvm.internal.j.f(request, "request");
        this.f8377o = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request.q()));
        y0.s0(bundle, "redirect_uri", request.j());
        y0.s0(bundle, "target_user_id", request.i());
        bundle.putString("access_token", u());
        Map mapS = s();
        bundle.putString("device_info", g4.a.d(mapS != null ? kotlin.collections.w.t(mapS) : null));
        GraphRequest.f7260n.B(null, f8364q, bundle, new GraphRequest.b() { // from class: com.facebook.login.f
            @Override // com.facebook.GraphRequest.b
            public final void a(com.facebook.f0 f0Var) {
                DeviceAuthDialog.M(this.f8555a, f0Var);
            }
        }).l();
    }

    @Override // androidx.fragment.app.j
    public Dialog onCreateDialog(Bundle bundle) {
        c cVar = new c(requireActivity(), f4.f.f13330b);
        cVar.setContentView(x(g4.a.e() && !this.f8376n));
        return cVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        RequestState requestState;
        LoginClient loginClientP;
        kotlin.jvm.internal.j.f(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        androidx.fragment.app.p pVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.d(pVarRequireActivity, "null cannot be cast to non-null type com.facebook.FacebookActivity");
        LoginFragment loginFragment = (LoginFragment) ((FacebookActivity) pVarRequireActivity).F();
        this.f8370h = (DeviceAuthMethodHandler) ((loginFragment == null || (loginClientP = loginFragment.p()) == null) ? null : loginClientP.k());
        if (bundle != null && (requestState = (RequestState) bundle.getParcelable("request_state")) != null) {
            K(requestState);
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f8375m = true;
        this.f8371i.set(true);
        super.onDestroyView();
        com.facebook.d0 d0Var = this.f8372j;
        if (d0Var != null) {
            d0Var.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.f8373k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // androidx.fragment.app.j, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.j.f(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.f8375m) {
            return;
        }
        A();
    }

    @Override // androidx.fragment.app.j, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.j.f(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f8374l != null) {
            outState.putParcelable("request_state", this.f8374l);
        }
    }

    public Map s() {
        return null;
    }

    public String u() {
        return z0.b() + '|' + z0.c();
    }

    protected int v(boolean z10) {
        return z10 ? f4.d.f13321d : f4.d.f13319b;
    }

    protected View x(boolean z10) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        kotlin.jvm.internal.j.e(layoutInflater, "requireActivity().layoutInflater");
        TextView textView = null;
        View viewInflate = layoutInflater.inflate(v(z10), (ViewGroup) null);
        kotlin.jvm.internal.j.e(viewInflate, "inflater.inflate(getLayo…esId(isSmartLogin), null)");
        View viewFindViewById = viewInflate.findViewById(f4.c.f13317f);
        kotlin.jvm.internal.j.e(viewFindViewById, "view.findViewById(R.id.progress_bar)");
        this.f8367a = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(f4.c.f13316e);
        kotlin.jvm.internal.j.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f8368c = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(f4.c.f13312a);
        kotlin.jvm.internal.j.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.Button");
        ((Button) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.login.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceAuthDialog.y(this.f8511a, view);
            }
        });
        View viewFindViewById4 = viewInflate.findViewById(f4.c.f13313b);
        kotlin.jvm.internal.j.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.f8369e = (TextView) viewFindViewById4;
        String string = getString(f4.e.f13322a);
        kotlin.jvm.internal.j.e(string, "getString(R.string.com_f…device_auth_instructions)");
        TextView textView2 = this.f8369e;
        if (textView2 == null) {
            kotlin.jvm.internal.j.u("instructions");
        } else {
            textView = textView2;
        }
        textView.setText(Html.fromHtml(string, 0));
        return viewInflate;
    }

    protected boolean z() {
        return true;
    }
}
