package com.facebook.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8089b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f8090a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public Uri a(String action, Bundle bundle) {
            kotlin.jvm.internal.j.f(action, "action");
            return y0.g(t0.b(), com.facebook.z.z() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    public d(String action, Bundle bundle) {
        kotlin.jvm.internal.j.f(action, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        GamingAction[] gamingActionArrValues = GamingAction.values();
        ArrayList arrayList = new ArrayList(gamingActionArrValues.length);
        for (GamingAction gamingAction : gamingActionArrValues) {
            arrayList.add(gamingAction.b());
        }
        this.f8090a = arrayList.contains(action) ? y0.g(t0.g(), "/dialog/" + action, bundle) : f8089b.a(action, bundle);
    }

    public final boolean a(Activity activity, String str) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            kotlin.jvm.internal.j.f(activity, "activity");
            s.c cVarA = new s.c.a(com.facebook.login.b.f8506a.b()).a();
            cVarA.f17232a.setPackage(str);
            try {
                cVarA.a(activity, this.f8090a);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
            return false;
        }
    }

    protected final void b(Uri uri) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(uri, "<set-?>");
            this.f8090a = uri;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
