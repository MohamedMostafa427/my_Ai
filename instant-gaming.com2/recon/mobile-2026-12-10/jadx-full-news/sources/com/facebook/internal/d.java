package com.facebook.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8081b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f8082a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public Uri a(String action, Bundle bundle) {
            kotlin.jvm.internal.k.f(action, "action");
            return w0.g(s0.b(), com.facebook.z.z() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    public d(String action, Bundle bundle) {
        kotlin.jvm.internal.k.f(action, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        GamingAction[] gamingActionArrValues = GamingAction.values();
        ArrayList arrayList = new ArrayList(gamingActionArrValues.length);
        for (GamingAction gamingAction : gamingActionArrValues) {
            arrayList.add(gamingAction.b());
        }
        this.f8082a = arrayList.contains(action) ? w0.g(s0.g(), "/dialog/" + action, bundle) : f8081b.a(action, bundle);
    }

    public final boolean a(Activity activity, String str) {
        if (m4.a.c(this)) {
            return false;
        }
        try {
            kotlin.jvm.internal.k.f(activity, "activity");
            s.c cVarA = new s.c.a(com.facebook.login.b.f8492a.b()).a();
            cVarA.f17216a.setPackage(str);
            try {
                cVarA.a(activity, this.f8082a);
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
            kotlin.jvm.internal.k.f(uri, "<set-?>");
            this.f8082a = uri;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
