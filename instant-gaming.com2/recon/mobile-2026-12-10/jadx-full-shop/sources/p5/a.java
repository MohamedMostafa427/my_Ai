package p5;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Dialog f16611a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16612c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f16613e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16614h;

    public a(Dialog dialog, Rect rect) {
        this.f16611a = dialog;
        this.f16612c = rect.left;
        this.f16613e = rect.top;
        this.f16614h = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f16612c + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f16613e + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.f16614h;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f16611a.onTouchEvent(motionEventObtain);
    }
}
