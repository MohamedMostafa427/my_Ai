package com.facebook.appevents.codeless;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.appevents.codeless.internal.EventBinding;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7521a = new c();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EventBinding f7522a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference f7523c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final WeakReference f7524e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final View.OnTouchListener f7525h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7526i;

        public a(EventBinding mapping, View rootView, View hostView) {
            k.f(mapping, "mapping");
            k.f(rootView, "rootView");
            k.f(hostView, "hostView");
            this.f7522a = mapping;
            this.f7523c = new WeakReference(hostView);
            this.f7524e = new WeakReference(rootView);
            this.f7525h = u3.d.h(hostView);
            this.f7526i = true;
        }

        public final boolean a() {
            return this.f7526i;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            k.f(view, "view");
            k.f(motionEvent, "motionEvent");
            View view2 = (View) this.f7524e.get();
            View view3 = (View) this.f7523c.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                CodelessLoggingEventListener.d(this.f7522a, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.f7525h;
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
            k.f(mapping, "mapping");
            k.f(rootView, "rootView");
            k.f(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th) {
            m4.a.b(th, c.class);
            return null;
        }
    }
}
