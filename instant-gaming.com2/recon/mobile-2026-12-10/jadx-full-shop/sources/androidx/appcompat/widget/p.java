package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f1266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f1267b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {
        static TextClassifier a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    p(TextView textView) {
        this.f1266a = (TextView) p0.g.g(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1267b;
        return textClassifier == null ? a.a(this.f1266a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f1267b = textClassifier;
    }
}
