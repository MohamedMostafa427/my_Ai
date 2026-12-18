package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends WebDialog {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f8201u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f8202v = o.class.getName();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f8203t;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final o a(Context context, String url, String expectedRedirectUrl) {
            kotlin.jvm.internal.j.f(context, "context");
            kotlin.jvm.internal.j.f(url, "url");
            kotlin.jvm.internal.j.f(expectedRedirectUrl, "expectedRedirectUrl");
            WebDialog.s(context);
            return new o(context, url, expectedRedirectUrl, null);
        }

        private a() {
        }
    }

    public /* synthetic */ o(Context context, String str, String str2, kotlin.jvm.internal.f fVar) {
        this(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(o this$0) {
        kotlin.jvm.internal.j.f(this$0, "this$0");
        super.cancel();
    }

    @Override // com.facebook.internal.WebDialog, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView webViewR = r();
        if (!u() || t() || webViewR == null || !webViewR.isShown()) {
            super.cancel();
            return;
        }
        if (this.f8203t) {
            return;
        }
        this.f8203t = true;
        webViewR.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facebook.internal.n
            @Override // java.lang.Runnable
            public final void run() {
                o.F(this.f8194a);
            }
        }, 1500L);
    }

    @Override // com.facebook.internal.WebDialog
    public Bundle w(String str) {
        Bundle bundleQ0 = y0.q0(Uri.parse(str).getQuery());
        String string = bundleQ0.getString("bridge_args");
        bundleQ0.remove("bridge_args");
        if (string != null && string.length() != 0) {
            try {
                bundleQ0.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", c.a(new JSONObject(string)));
            } catch (JSONException e10) {
                y0.m0(f8202v, "Unable to parse bridge_args JSON", e10);
            }
        }
        String string2 = bundleQ0.getString("method_results");
        bundleQ0.remove("method_results");
        if (string2 != null && string2.length() != 0) {
            try {
                bundleQ0.putBundle("com.facebook.platform.protocol.RESULT_ARGS", c.a(new JSONObject(string2)));
            } catch (JSONException e11) {
                y0.m0(f8202v, "Unable to parse bridge_args JSON", e11);
            }
        }
        bundleQ0.remove("version");
        bundleQ0.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", q0.z());
        return bundleQ0;
    }

    private o(Context context, String str, String str2) {
        super(context, str);
        A(str2);
    }
}
