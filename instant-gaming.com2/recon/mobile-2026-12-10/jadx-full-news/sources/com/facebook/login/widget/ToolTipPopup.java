package com.facebook.login.widget;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.login.a0;
import com.facebook.login.b0;
import com.facebook.login.z;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class ToolTipPopup {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f8622i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f8624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f8625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f8626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PopupWindow f8627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Style f8628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f8629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f8630h;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Style {
        BLUE,
        BLACK
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class b extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f8634a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f8635c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f8636e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ImageView f8637h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ ToolTipPopup f8638i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ToolTipPopup toolTipPopup, Context context) {
            super(context);
            k.f(context, "context");
            this.f8638i = toolTipPopup;
            LayoutInflater.from(context).inflate(b0.f8496a, this);
            View viewFindViewById = findViewById(a0.f8491e);
            k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.f8634a = (ImageView) viewFindViewById;
            View viewFindViewById2 = findViewById(a0.f8489c);
            k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.f8635c = (ImageView) viewFindViewById2;
            View viewFindViewById3 = findViewById(a0.f8487a);
            k.e(viewFindViewById3, "findViewById(R.id.com_facebook_body_frame)");
            this.f8636e = viewFindViewById3;
            View viewFindViewById4 = findViewById(a0.f8488b);
            k.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.f8637h = (ImageView) viewFindViewById4;
        }

        public final View a() {
            return this.f8636e;
        }

        public final ImageView b() {
            return this.f8635c;
        }

        public final ImageView c() {
            return this.f8634a;
        }

        public final ImageView d() {
            return this.f8637h;
        }

        public final void e() {
            this.f8634a.setVisibility(4);
            this.f8635c.setVisibility(0);
        }

        public final void f() {
            this.f8634a.setVisibility(0);
            this.f8635c.setVisibility(4);
        }
    }

    public ToolTipPopup(String text, View anchor) {
        k.f(text, "text");
        k.f(anchor, "anchor");
        this.f8623a = text;
        this.f8624b = new WeakReference(anchor);
        Context context = anchor.getContext();
        k.e(context, "anchor.context");
        this.f8625c = context;
        this.f8628f = Style.BLUE;
        this.f8629g = 6000L;
        this.f8630h = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.facebook.login.widget.h
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                ToolTipPopup.f(this.f8645a);
            }
        };
    }

    private final void e() {
        ViewTreeObserver viewTreeObserver;
        if (m4.a.c(this)) {
            return;
        }
        try {
            l();
            View view = (View) this.f8624b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(this.f8630h);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(ToolTipPopup this$0) {
        PopupWindow popupWindow;
        if (m4.a.c(ToolTipPopup.class)) {
            return;
        }
        try {
            k.f(this$0, "this$0");
            if (this$0.f8624b.get() == null || (popupWindow = this$0.f8627e) == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this$0.f8626d;
                if (bVar != null) {
                    bVar.e();
                    return;
                }
                return;
            }
            b bVar2 = this$0.f8626d;
            if (bVar2 != null) {
                bVar2.f();
            }
        } catch (Throwable th) {
            m4.a.b(th, ToolTipPopup.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ToolTipPopup this$0) {
        if (m4.a.c(ToolTipPopup.class)) {
            return;
        }
        try {
            k.f(this$0, "this$0");
            this$0.d();
        } catch (Throwable th) {
            m4.a.b(th, ToolTipPopup.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ToolTipPopup this$0, View view) {
        if (m4.a.c(ToolTipPopup.class)) {
            return;
        }
        try {
            k.f(this$0, "this$0");
            this$0.d();
        } catch (Throwable th) {
            m4.a.b(th, ToolTipPopup.class);
        }
    }

    private final void l() {
        ViewTreeObserver viewTreeObserver;
        if (m4.a.c(this)) {
            return;
        }
        try {
            View view = (View) this.f8624b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnScrollChangedListener(this.f8630h);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void m() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            PopupWindow popupWindow = this.f8627e;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this.f8626d;
                if (bVar != null) {
                    bVar.e();
                    return;
                }
                return;
            }
            b bVar2 = this.f8626d;
            if (bVar2 != null) {
                bVar2.f();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void d() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            l();
            PopupWindow popupWindow = this.f8627e;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void g(long j10) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            this.f8629g = j10;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void h(Style style) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            k.f(style, "style");
            this.f8628f = style;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void i() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (this.f8624b.get() != null) {
                b bVar = new b(this, this.f8625c);
                this.f8626d = bVar;
                View viewFindViewById = bVar.findViewById(a0.f8490d);
                k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewFindViewById).setText(this.f8623a);
                if (this.f8628f == Style.BLUE) {
                    bVar.a().setBackgroundResource(z.f8658g);
                    bVar.b().setImageResource(z.f8659h);
                    bVar.c().setImageResource(z.f8660i);
                    bVar.d().setImageResource(z.f8661j);
                } else {
                    bVar.a().setBackgroundResource(z.f8654c);
                    bVar.b().setImageResource(z.f8655d);
                    bVar.c().setImageResource(z.f8656e);
                    bVar.d().setImageResource(z.f8657f);
                }
                Context context = this.f8625c;
                k.d(context, "null cannot be cast to non-null type android.app.Activity");
                View decorView = ((Activity) context).getWindow().getDecorView();
                k.e(decorView, "window.decorView");
                int width = decorView.getWidth();
                int height = decorView.getHeight();
                e();
                bVar.measure(View.MeasureSpec.makeMeasureSpec(width, RecyclerView.UNDEFINED_DURATION), View.MeasureSpec.makeMeasureSpec(height, RecyclerView.UNDEFINED_DURATION));
                PopupWindow popupWindow = new PopupWindow(bVar, bVar.getMeasuredWidth(), bVar.getMeasuredHeight());
                this.f8627e = popupWindow;
                popupWindow.showAsDropDown((View) this.f8624b.get());
                m();
                if (this.f8629g > 0) {
                    bVar.postDelayed(new Runnable() { // from class: com.facebook.login.widget.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            ToolTipPopup.j(this.f8646a);
                        }
                    }, this.f8629g);
                }
                popupWindow.setTouchable(true);
                bVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.login.widget.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ToolTipPopup.k(this.f8647a, view);
                    }
                });
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
