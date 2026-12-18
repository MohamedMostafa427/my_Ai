package com.facebook.appevents.codeless;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.appevents.codeless.internal.EventBinding;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7534a = new c();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EventBinding f7535a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference f7536c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WeakReference f7537e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final View.OnTouchListener f7538h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7539i;

        public a(EventBinding mapping, View rootView, View hostView) {
            j.f(mapping, "mapping");
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            this.f7535a = mapping;
            this.f7536c = new WeakReference(hostView);
            this.f7537e = new WeakReference(rootView);
            this.f7538h = u3.d.h(hostView);
            this.f7539i = true;
        }

        public final boolean a() {
            return this.f7539i;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            j.f(view, "view");
            j.f(motionEvent, "motionEvent");
            View view2 = (View) this.f7537e.get();
            View view3 = (View) this.f7536c.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                CodelessLoggingEventListener.d(this.f7535a, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.f7538h;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    private c() {
    }

    public static final a a(EventBinding mapping, View rootView, View hostView) {
        if (m4.a.c(c.class)) {
            return null;
        }
        try {
            j.f(mapping, "mapping");
            j.f(rootView, "rootView");
            j.f(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return null;
        }
    }
}
