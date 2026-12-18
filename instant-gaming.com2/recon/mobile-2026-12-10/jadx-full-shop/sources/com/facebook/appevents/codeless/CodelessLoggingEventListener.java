package com.facebook.appevents.codeless;

import a4.i;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.codeless.CodelessLoggingEventListener;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.z;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class CodelessLoggingEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CodelessLoggingEventListener f7504a = new CodelessLoggingEventListener();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class AutoLoggingOnItemClickListener implements AdapterView.OnItemClickListener {
        private AdapterView.OnItemClickListener existingOnItemClickListener;
        private WeakReference<AdapterView<?>> hostView;
        private EventBinding mapping;
        private WeakReference<View> rootView;
        private boolean supportCodelessLogging;

        public AutoLoggingOnItemClickListener(EventBinding mapping, View rootView, AdapterView<?> hostView) {
            j.f(mapping, "mapping");
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            this.mapping = mapping;
            this.hostView = new WeakReference<>(hostView);
            this.rootView = new WeakReference<>(rootView);
            this.existingOnItemClickListener = hostView.getOnItemClickListener();
            this.supportCodelessLogging = true;
        }

        public final boolean getSupportCodelessLogging() {
            return this.supportCodelessLogging;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            j.f(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.existingOnItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i10, j10);
            }
            View view2 = this.rootView.get();
            AdapterView<?> adapterView2 = this.hostView.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            CodelessLoggingEventListener.d(this.mapping, view2, adapterView2);
        }

        public final void setSupportCodelessLogging(boolean z10) {
            this.supportCodelessLogging = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private EventBinding f7505a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference f7506c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private WeakReference f7507e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private View.OnClickListener f7508h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7509i;

        public a(EventBinding mapping, View rootView, View hostView) {
            j.f(mapping, "mapping");
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            this.f7505a = mapping;
            this.f7506c = new WeakReference(hostView);
            this.f7507e = new WeakReference(rootView);
            this.f7508h = u3.d.g(hostView);
            this.f7509i = true;
        }

        public final boolean a() {
            return this.f7509i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                if (m4.a.c(this)) {
                    return;
                }
                try {
                    j.f(view, "view");
                    View.OnClickListener onClickListener = this.f7508h;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    View view2 = (View) this.f7507e.get();
                    View view3 = (View) this.f7506c.get();
                    if (view2 == null || view3 == null) {
                        return;
                    }
                    CodelessLoggingEventListener.d(this.f7505a, view2, view3);
                    return;
                } catch (Throwable th) {
                    m4.a.b(th, this);
                    return;
                }
                m4.a.b(th, this);
            } catch (Throwable th2) {
                m4.a.b(th2, this);
            }
        }
    }

    private CodelessLoggingEventListener() {
    }

    public static final a b(EventBinding mapping, View rootView, View hostView) {
        if (m4.a.c(CodelessLoggingEventListener.class)) {
            return null;
        }
        try {
            j.f(mapping, "mapping");
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th) {
            m4.a.b(th, CodelessLoggingEventListener.class);
            return null;
        }
    }

    public static final AutoLoggingOnItemClickListener c(EventBinding mapping, View rootView, AdapterView hostView) {
        if (m4.a.c(CodelessLoggingEventListener.class)) {
            return null;
        }
        try {
            j.f(mapping, "mapping");
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            return new AutoLoggingOnItemClickListener(mapping, rootView, hostView);
        } catch (Throwable th) {
            m4.a.b(th, CodelessLoggingEventListener.class);
            return null;
        }
    }

    public static final void d(EventBinding mapping, View rootView, View hostView) {
        if (m4.a.c(CodelessLoggingEventListener.class)) {
            return;
        }
        try {
            j.f(mapping, "mapping");
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            final String strB = mapping.b();
            final Bundle bundleB = b.f7518f.b(mapping, rootView, hostView);
            f7504a.f(bundleB);
            z.w().execute(new Runnable() { // from class: t3.a
                @Override // java.lang.Runnable
                public final void run() {
                    CodelessLoggingEventListener.e(strB, bundleB);
                }
            });
        } catch (Throwable th) {
            m4.a.b(th, CodelessLoggingEventListener.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(String eventName, Bundle parameters) {
        if (m4.a.c(CodelessLoggingEventListener.class)) {
            return;
        }
        try {
            j.f(eventName, "$eventName");
            j.f(parameters, "$parameters");
            AppEventsLogger.f7321b.f(z.m()).b(eventName, parameters);
        } catch (Throwable th) {
            m4.a.b(th, CodelessLoggingEventListener.class);
        }
    }

    public final void f(Bundle parameters) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            j.f(parameters, "parameters");
            String string = parameters.getString("_valueToSum");
            if (string != null) {
                parameters.putDouble("_valueToSum", i.f(string));
            }
            parameters.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
