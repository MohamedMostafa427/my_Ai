package r0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17061a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f17062c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17063e;

    public a(int i10, s sVar, int i11) {
        this.f17061a = i10;
        this.f17062c = sVar;
        this.f17063e = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f17061a);
        this.f17062c.Y(this.f17063e, bundle);
    }
}
