package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f10016d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u5.d f10019g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f10013a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u5.f f10014b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10017e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f10018f = new WeakReference(null);

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    class a extends u5.f {
        a() {
        }

        @Override // u5.f
        public void a(int i10) {
            w.this.f10017e = true;
            b bVar = (b) w.this.f10018f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // u5.f
        public void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            w.this.f10017e = true;
            b bVar = (b) w.this.f10018f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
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
        return Math.abs(this.f10013a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f10013a.measureText(charSequence, 0, charSequence.length());
    }

    private void i(String str) {
        this.f10015c = d(str);
        this.f10016d = c(str);
        this.f10017e = false;
    }

    public u5.d e() {
        return this.f10019g;
    }

    public float f(String str) {
        if (!this.f10017e) {
            return this.f10016d;
        }
        i(str);
        return this.f10016d;
    }

    public TextPaint g() {
        return this.f10013a;
    }

    public float h(String str) {
        if (!this.f10017e) {
            return this.f10015c;
        }
        i(str);
        return this.f10015c;
    }

    public void j(b bVar) {
        this.f10018f = new WeakReference(bVar);
    }

    public void k(u5.d dVar, Context context) {
        if (this.f10019g != dVar) {
            this.f10019g = dVar;
            if (dVar != null) {
                dVar.q(context, this.f10013a, this.f10014b);
                b bVar = (b) this.f10018f.get();
                if (bVar != null) {
                    this.f10013a.drawableState = bVar.getState();
                }
                dVar.p(context, this.f10013a, this.f10014b);
                this.f10017e = true;
            }
            b bVar2 = (b) this.f10018f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void l(boolean z10) {
        this.f10017e = z10;
    }

    public void m(boolean z10) {
        this.f10017e = z10;
    }

    public void n(Context context) {
        this.f10019g.p(context, this.f10013a, this.f10014b);
    }
}
