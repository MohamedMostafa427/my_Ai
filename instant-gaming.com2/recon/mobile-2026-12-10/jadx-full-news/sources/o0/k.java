package o0;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Spannable {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f15897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f15898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f15899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f15900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f15901e;

        /* JADX INFO: renamed from: o0.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static class C0207a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f15902a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f15904c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f15905d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f15903b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0207a(TextPaint textPaint) {
                this.f15902a = textPaint;
            }

            public a a() {
                return new a(this.f15902a, this.f15903b, this.f15904c, this.f15905d);
            }

            public C0207a b(int i10) {
                this.f15904c = i10;
                return this;
            }

            public C0207a c(int i10) {
                this.f15905d = i10;
                return this;
            }

            public C0207a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f15903b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f15901e = j.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f15901e = null;
            }
            this.f15897a = textPaint;
            this.f15898b = textDirectionHeuristic;
            this.f15899c = i10;
            this.f15900d = i11;
        }

        public boolean a(a aVar) {
            if (this.f15899c != aVar.b() || this.f15900d != aVar.c() || this.f15897a.getTextSize() != aVar.e().getTextSize() || this.f15897a.getTextScaleX() != aVar.e().getTextScaleX() || this.f15897a.getTextSkewX() != aVar.e().getTextSkewX() || this.f15897a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f15897a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f15897a.getFlags() != aVar.e().getFlags() || !this.f15897a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f15897a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f15897a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f15899c;
        }

        public int c() {
            return this.f15900d;
        }

        public TextDirectionHeuristic d() {
            return this.f15898b;
        }

        public TextPaint e() {
            return this.f15897a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f15898b == aVar.d();
        }

        public int hashCode() {
            return p0.b.b(Float.valueOf(this.f15897a.getTextSize()), Float.valueOf(this.f15897a.getTextScaleX()), Float.valueOf(this.f15897a.getTextSkewX()), Float.valueOf(this.f15897a.getLetterSpacing()), Integer.valueOf(this.f15897a.getFlags()), this.f15897a.getTextLocales(), this.f15897a.getTypeface(), Boolean.valueOf(this.f15897a.isElegantTextHeight()), this.f15898b, Integer.valueOf(this.f15899c), Integer.valueOf(this.f15900d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f15897a.getTextSize());
            sb.append(", textScaleX=" + this.f15897a.getTextScaleX());
            sb.append(", textSkewX=" + this.f15897a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f15897a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f15897a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f15897a.getTextLocales());
            sb.append(", typeface=" + this.f15897a.getTypeface());
            sb.append(", variationSettings=" + this.f15897a.getFontVariationSettings());
            sb.append(", textDir=" + this.f15898b);
            sb.append(", breakStrategy=" + this.f15899c);
            sb.append(", hyphenationFrequency=" + this.f15900d);
            sb.append("}");
            return sb.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f15897a = params.getTextPaint();
            this.f15898b = params.getTextDirection();
            this.f15899c = params.getBreakStrategy();
            this.f15900d = params.getHyphenationFrequency();
            this.f15901e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
