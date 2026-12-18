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

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class ToolTipPopup {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f8636i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f8638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f8639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f8640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PopupWindow f8641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Style f8642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f8643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f8644h;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum Style {
        BLUE,
        BLACK
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private final class b extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f8648a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f8649c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f8650e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ImageView f8651h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ ToolTipPopup f8652i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ToolTipPopup toolTipPopup, Context context) {
            super(context);
            kotlin.jvm.internal.j.f(context, "context");
            this.f8652i = toolTipPopup;
            LayoutInflater.from(context).inflate(b0.f8510a, this);
            View viewFindViewById = findViewById(a0.f8505e);
            kotlin.jvm.internal.j.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.f8648a = (ImageView) viewFindViewById;
            View viewFindViewById2 = findViewById(a0.f8503c);
            kotlin.jvm.internal.j.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.f8649c = (ImageView) viewFindViewById2;
            View viewFindViewById3 = findViewById(a0.f8501a);
            kotlin.jvm.internal.j.e(viewFindViewById3, "findViewById(R.id.com_facebook_body_frame)");
            this.f8650e = viewFindViewById3;
            View viewFindViewById4 = findViewById(a0.f8502b);
            kotlin.jvm.internal.j.d(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.f8651h = (ImageView) viewFindViewById4;
        }

        public final View a() {
            return this.f8650e;
        }

        public final ImageView b() {
            return this.f8649c;
        }

        public final ImageView c() {
            return this.f8648a;
        }

        public final ImageView d() {
            return this.f8651h;
        }

        public final void e() {
            this.f8648a.setVisibility(4);
            this.f8649c.setVisibility(0);
        }

        public final void f() {
            this.f8648a.setVisibility(0);
            this.f8649c.setVisibility(4);
        }
    }

    public ToolTipPopup(String text, View anchor) {
        kotlin.jvm.internal.j.f(text, "text");
        kotlin.jvm.internal.j.f(anchor, "anchor");
        this.f8637a = text;
        this.f8638b = new WeakReference(anchor);
        Context context = anchor.getContext();
        kotlin.jvm.internal.j.e(context, "anchor.context");
        this.f8639c = context;
        this.f8642f = Style.BLUE;
        this.f8643g = 6000L;
        this.f8644h = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.facebook.login.widget.h
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                ToolTipPopup.f(this.f8659a);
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
            View view = (View) this.f8638b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(this.f8644h);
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
            kotlin.jvm.internal.j.f(this$0, "this$0");
            if (this$0.f8638b.get() == null || (popupWindow = this$0.f8641e) == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this$0.f8640d;
                if (bVar != null) {
                    bVar.e();
                    return;
                }
                return;
            }
            b bVar2 = this$0.f8640d;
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
            kotlin.jvm.internal.j.f(this$0, "this$0");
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
            kotlin.jvm.internal.j.f(this$0, "this$0");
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
            View view = (View) this.f8638b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnScrollChangedListener(this.f8644h);
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    private final void m() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            PopupWindow popupWindow = this.f8641e;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this.f8640d;
                if (bVar != null) {
                    bVar.e();
                    return;
                }
                return;
            }
            b bVar2 = this.f8640d;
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
            PopupWindow popupWindow = this.f8641e;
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
            this.f8643g = j10;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void h(Style style) {
        if (m4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.j.f(style, "style");
            this.f8642f = style;
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }

    public final void i() {
        if (m4.a.c(this)) {
            return;
        }
        try {
            if (this.f8638b.get() != null) {
                b bVar = new b(this, this.f8639c);
                this.f8640d = bVar;
                View viewFindViewById = bVar.findViewById(a0.f8504d);
                kotlin.jvm.internal.j.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewFindViewById).setText(this.f8637a);
                if (this.f8642f == Style.BLUE) {
                    bVar.a().setBackgroundResource(z.f8672g);
                    bVar.b().setImageResource(z.f8673h);
                    bVar.c().setImageResource(z.f8674i);
                    bVar.d().setImageResource(z.f8675j);
                } else {
                    bVar.a().setBackgroundResource(z.f8668c);
                    bVar.b().setImageResource(z.f8669d);
                    bVar.c().setImageResource(z.f8670e);
                    bVar.d().setImageResource(z.f8671f);
                }
                Context context = this.f8639c;
                kotlin.jvm.internal.j.d(context, "null cannot be cast to non-null type android.app.Activity");
                View decorView = ((Activity) context).getWindow().getDecorView();
                kotlin.jvm.internal.j.e(decorView, "window.decorView");
                int width = decorView.getWidth();
                int height = decorView.getHeight();
                e();
                bVar.measure(View.MeasureSpec.makeMeasureSpec(width, RecyclerView.UNDEFINED_DURATION), View.MeasureSpec.makeMeasureSpec(height, RecyclerView.UNDEFINED_DURATION));
                PopupWindow popupWindow = new PopupWindow(bVar, bVar.getMeasuredWidth(), bVar.getMeasuredHeight());
                this.f8641e = popupWindow;
                popupWindow.showAsDropDown((View) this.f8638b.get());
                m();
                if (this.f8643g > 0) {
                    bVar.postDelayed(new Runnable() { // from class: com.facebook.login.widget.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            ToolTipPopup.j(this.f8660a);
                        }
                    }, this.f8643g);
                }
                popupWindow.setTouchable(true);
                bVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.login.widget.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ToolTipPopup.k(this.f8661a, view);
                    }
                });
            }
        } catch (Throwable th) {
            m4.a.b(th, this);
        }
    }
}
