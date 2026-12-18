package r0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17045a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f17046c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17047e;

    public a(int i10, s sVar, int i11) {
        this.f17045a = i10;
        this.f17046c = sVar;
        this.f17047e = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f17045a);
        this.f17046c.Y(this.f17047e, bundle);
    }
}
