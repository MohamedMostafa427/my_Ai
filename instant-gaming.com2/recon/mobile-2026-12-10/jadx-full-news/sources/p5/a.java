package p5;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Dialog f16595a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16596c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f16597e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16598h;

    public a(Dialog dialog, Rect rect) {
        this.f16595a = dialog;
        this.f16596c = rect.left;
        this.f16597e = rect.top;
        this.f16598h = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f16596c + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f16597e + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.f16598h;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f16595a.onTouchEvent(motionEventObtain);
    }
}
