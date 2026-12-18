package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f1271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f1272b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a {
        static TextClassifier a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    p(TextView textView) {
        this.f1271a = (TextView) p0.g.g(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1272b;
        return textClassifier == null ? a.a(this.f1271a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f1272b = textClassifier;
    }
}
