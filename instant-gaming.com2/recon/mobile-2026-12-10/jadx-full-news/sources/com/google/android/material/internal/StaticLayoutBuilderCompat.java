package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class StaticLayoutBuilderCompat {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f9854o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f9855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f9856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9857c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9859e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9866l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private v f9868n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9858d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f9860f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9861g = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f9862h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f9863i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9864j = f9854o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f9865k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f9867m = null;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class StaticLayoutBuilderCompatException extends Exception {
    }

    private StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f9855a = charSequence;
        this.f9856b = textPaint;
        this.f9857c = i10;
        this.f9859e = charSequence.length();
    }

    public static StaticLayoutBuilderCompat b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        if (this.f9855a == null) {
            this.f9855a = "";
        }
        int iMax = Math.max(0, this.f9857c);
        CharSequence charSequenceEllipsize = this.f9855a;
        if (this.f9861g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f9856b, iMax, this.f9867m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f9859e);
        this.f9859e = iMin;
        if (this.f9866l && this.f9861g == 1) {
            this.f9860f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f9858d, iMin, this.f9856b, iMax);
        builderObtain.setAlignment(this.f9860f);
        builderObtain.setIncludePad(this.f9865k);
        builderObtain.setTextDirection(this.f9866l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f9867m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f9861g);
        float f10 = this.f9862h;
        if (f10 != 0.0f || this.f9863i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f9863i);
        }
        if (this.f9861g > 1) {
            builderObtain.setHyphenationFrequency(this.f9864j);
        }
        v vVar = this.f9868n;
        if (vVar != null) {
            vVar.a(builderObtain);
        }
        return builderObtain.build();
    }

    public StaticLayoutBuilderCompat c(Layout.Alignment alignment) {
        this.f9860f = alignment;
        return this;
    }

    public StaticLayoutBuilderCompat d(TextUtils.TruncateAt truncateAt) {
        this.f9867m = truncateAt;
        return this;
    }

    public StaticLayoutBuilderCompat e(int i10) {
        this.f9864j = i10;
        return this;
    }

    public StaticLayoutBuilderCompat f(boolean z10) {
        this.f9865k = z10;
        return this;
    }

    public StaticLayoutBuilderCompat g(boolean z10) {
        this.f9866l = z10;
        return this;
    }

    public StaticLayoutBuilderCompat h(float f10, float f11) {
        this.f9862h = f10;
        this.f9863i = f11;
        return this;
    }

    public StaticLayoutBuilderCompat i(int i10) {
        this.f9861g = i10;
        return this;
    }

    public StaticLayoutBuilderCompat j(v vVar) {
        this.f9868n = vVar;
        return this;
    }
}
