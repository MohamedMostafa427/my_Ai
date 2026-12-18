package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f10002d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u5.d f10005g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f9999a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u5.f f10000b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10003e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f10004f = new WeakReference(null);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a extends u5.f {
        a() {
        }

        @Override // u5.f
        public void a(int i10) {
            w.this.f10003e = true;
            b bVar = (b) w.this.f10004f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // u5.f
        public void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            w.this.f10003e = true;
            b bVar = (b) w.this.f10004f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public w(b bVar) {
        j(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f9999a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f9999a.measureText(charSequence, 0, charSequence.length());
    }

    private void i(String str) {
        this.f10001c = d(str);
        this.f10002d = c(str);
        this.f10003e = false;
    }

    public u5.d e() {
        return this.f10005g;
    }

    public float f(String str) {
        if (!this.f10003e) {
            return this.f10002d;
        }
        i(str);
        return this.f10002d;
    }

    public TextPaint g() {
        return this.f9999a;
    }

    public float h(String str) {
        if (!this.f10003e) {
            return this.f10001c;
        }
        i(str);
        return this.f10001c;
    }

    public void j(b bVar) {
        this.f10004f = new WeakReference(bVar);
    }

    public void k(u5.d dVar, Context context) {
        if (this.f10005g != dVar) {
            this.f10005g = dVar;
            if (dVar != null) {
                dVar.q(context, this.f9999a, this.f10000b);
                b bVar = (b) this.f10004f.get();
                if (bVar != null) {
                    this.f9999a.drawableState = bVar.getState();
                }
                dVar.p(context, this.f9999a, this.f10000b);
                this.f10003e = true;
            }
            b bVar2 = (b) this.f10004f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void l(boolean z10) {
        this.f10003e = z10;
    }

    public void m(boolean z10) {
        this.f10003e = z10;
    }

    public void n(Context context) {
        this.f10005g.p(context, this.f9999a, this.f10000b);
    }
}
