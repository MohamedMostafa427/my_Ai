package o0;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Spannable {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f15913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f15914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f15915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f15916d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f15917e;

        /* JADX INFO: renamed from: o0.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static class C0208a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f15918a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f15920c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f15921d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f15919b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0208a(TextPaint textPaint) {
                this.f15918a = textPaint;
            }

            public a a() {
                return new a(this.f15918a, this.f15919b, this.f15920c, this.f15921d);
            }

            public C0208a b(int i10) {
                this.f15920c = i10;
                return this;
            }

            public C0208a c(int i10) {
                this.f15921d = i10;
                return this;
            }

            public C0208a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f15919b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f15917e = j.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f15917e = null;
            }
            this.f15913a = textPaint;
            this.f15914b = textDirectionHeuristic;
            this.f15915c = i10;
            this.f15916d = i11;
        }

        public boolean a(a aVar) {
            if (this.f15915c != aVar.b() || this.f15916d != aVar.c() || this.f15913a.getTextSize() != aVar.e().getTextSize() || this.f15913a.getTextScaleX() != aVar.e().getTextScaleX() || this.f15913a.getTextSkewX() != aVar.e().getTextSkewX() || this.f15913a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f15913a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f15913a.getFlags() != aVar.e().getFlags() || !this.f15913a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f15913a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f15913a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f15915c;
        }

        public int c() {
            return this.f15916d;
        }

        public TextDirectionHeuristic d() {
            return this.f15914b;
        }

        public TextPaint e() {
            return this.f15913a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f15914b == aVar.d();
        }

        public int hashCode() {
            return p0.b.b(Float.valueOf(this.f15913a.getTextSize()), Float.valueOf(this.f15913a.getTextScaleX()), Float.valueOf(this.f15913a.getTextSkewX()), Float.valueOf(this.f15913a.getLetterSpacing()), Integer.valueOf(this.f15913a.getFlags()), this.f15913a.getTextLocales(), this.f15913a.getTypeface(), Boolean.valueOf(this.f15913a.isElegantTextHeight()), this.f15914b, Integer.valueOf(this.f15915c), Integer.valueOf(this.f15916d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f15913a.getTextSize());
            sb.append(", textScaleX=" + this.f15913a.getTextScaleX());
            sb.append(", textSkewX=" + this.f15913a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f15913a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f15913a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f15913a.getTextLocales());
            sb.append(", typeface=" + this.f15913a.getTypeface());
            sb.append(", variationSettings=" + this.f15913a.getFontVariationSettings());
            sb.append(", textDir=" + this.f15914b);
            sb.append(", breakStrategy=" + this.f15915c);
            sb.append(", hyphenationFrequency=" + this.f15916d);
            sb.append("}");
            return sb.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f15913a = params.getTextPaint();
            this.f15914b = params.getTextDirection();
            this.f15915c = params.getBreakStrategy();
            this.f15916d = params.getHyphenationFrequency();
            this.f15917e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
