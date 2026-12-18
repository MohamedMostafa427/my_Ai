package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import java.util.Set;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class BoltsMeasurementEventListener extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static BoltsMeasurementEventListener f7910c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7909b = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7911d = "com.parse.bolts.measurement_event";

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BoltsMeasurementEventListener a(Context context) {
            kotlin.jvm.internal.j.f(context, "context");
            if (BoltsMeasurementEventListener.a() != null) {
                return BoltsMeasurementEventListener.a();
            }
            BoltsMeasurementEventListener boltsMeasurementEventListener = new BoltsMeasurementEventListener(context, null);
            BoltsMeasurementEventListener.b(boltsMeasurementEventListener);
            BoltsMeasurementEventListener.c(boltsMeasurementEventListener);
            return BoltsMeasurementEventListener.a();
        }

        private a() {
        }
    }

    public /* synthetic */ BoltsMeasurementEventListener(Context context, kotlin.jvm.internal.f fVar) {
        this(context);
    }

    public static final /* synthetic */ BoltsMeasurementEventListener a() {
        if (m4.a.c(BoltsMeasurementEventListener.class)) {
            return null;
        }
        try {
            return f7910c;
        } catch (Throwable th) {
            m4.a.b(th, BoltsMeasurementEventListener.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        if (m4.a.c(BoltsMeasurementEventListener.class)) {
            return;
        }
        try {
            boltsMeasurementEventListener.e();
        } catch (Throwable th) {
            m4.a.b(th, BoltsMeasurementEventListener.class);
        }
    }

    public static final /* synthetic */ void c(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        if (m4.a.c(BoltsMeasurementEventListener.class)) {
            return;
        }
        try {
            f7910c = boltsMeasurementEventListener;
        } catch (Throwable th) {
            m4.a.b(th, BoltsMeasurementEventListener.class);
        }
    }

    private final void d() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            q1.a aVarB = q1.a.b(this.f7912a);
            kotlin.jvm.internal.j.e(aVarB, "getInstance(applicationContext)");
            aVarB.e(this);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void e() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            q1.a aVarB = q1.a.b(this.f7912a);
            kotlin.jvm.internal.j.e(aVarB, "getInstance(applicationContext)");
            aVarB.c(this, new IntentFilter(f7911d));
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void finalize() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            d();
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            com.facebook.appevents.f fVar = new com.facebook.appevents.f(context);
            StringBuilder sb = new StringBuilder();
            sb.append("bf_");
            sb.append(intent != null ? intent.getStringExtra("event_name") : null);
            String string = sb.toString();
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
            Bundle bundle = new Bundle();
            Set<String> setKeySet = bundleExtra != null ? bundleExtra.keySet() : null;
            if (setKeySet != null) {
                for (String key : setKeySet) {
                    kotlin.jvm.internal.j.e(key, "key");
                    bundle.putString(new Regex("[ -]*$").d(new Regex("^[ -]*").d(new Regex("[^0-9a-zA-Z _-]").d(key, "-"), ""), ""), (String) bundleExtra.get(key));
                }
            }
            fVar.d(string, bundle);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private BoltsMeasurementEventListener(Context context) {
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.j.e(applicationContext, "context.applicationContext");
        this.f7912a = applicationContext;
    }
}
