package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class StaticLayoutBuilderCompat {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f9868o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f9869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f9870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9871c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9873e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9880l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private v f9882n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9872d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f9874f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9875g = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f9876h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f9877i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9878j = f9868o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9879k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f9881m = null;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class StaticLayoutBuilderCompatException extends Exception {
    }

    private StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f9869a = charSequence;
        this.f9870b = textPaint;
        this.f9871c = i10;
        this.f9873e = charSequence.length();
    }

    public static StaticLayoutBuilderCompat b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        if (this.f9869a == null) {
            this.f9869a = "";
        }
        int iMax = Math.max(0, this.f9871c);
        CharSequence charSequenceEllipsize = this.f9869a;
        if (this.f9875g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f9870b, iMax, this.f9881m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f9873e);
        this.f9873e = iMin;
        if (this.f9880l && this.f9875g == 1) {
            this.f9874f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f9872d, iMin, this.f9870b, iMax);
        builderObtain.setAlignment(this.f9874f);
        builderObtain.setIncludePad(this.f9879k);
        builderObtain.setTextDirection(this.f9880l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f9881m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f9875g);
        float f10 = this.f9876h;
        if (f10 != 0.0f || this.f9877i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f9877i);
        }
        if (this.f9875g > 1) {
            builderObtain.setHyphenationFrequency(this.f9878j);
        }
        v vVar = this.f9882n;
        if (vVar != null) {
            vVar.a(builderObtain);
        }
        return builderObtain.build();
    }

    public StaticLayoutBuilderCompat c(Layout.Alignment alignment) {
        this.f9874f = alignment;
        return this;
    }

    public StaticLayoutBuilderCompat d(TextUtils.TruncateAt truncateAt) {
        this.f9881m = truncateAt;
        return this;
    }

    public StaticLayoutBuilderCompat e(int i10) {
        this.f9878j = i10;
        return this;
    }

    public StaticLayoutBuilderCompat f(boolean z10) {
        this.f9879k = z10;
        return this;
    }

    public StaticLayoutBuilderCompat g(boolean z10) {
        this.f9880l = z10;
        return this;
    }

    public StaticLayoutBuilderCompat h(float f10, float f11) {
        this.f9876h = f10;
        this.f9877i = f11;
        return this;
    }

    public StaticLayoutBuilderCompat i(int i10) {
        this.f9875g = i10;
        return this;
    }

    public StaticLayoutBuilderCompat j(v vVar) {
        this.f9882n = vVar;
        return this;
    }
}
