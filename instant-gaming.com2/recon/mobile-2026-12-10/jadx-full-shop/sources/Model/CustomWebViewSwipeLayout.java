package Model;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.instantgaming.android.R;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class CustomWebViewSwipeLayout extends SwipeRefreshLayout {
    private boolean mDeclined;
    private Float mPrevY;

    public CustomWebViewSwipeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDeclined = false;
        this.mPrevY = Float.valueOf(0.0f);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        Float fValueOf = Float.valueOf(motionEvent.getY());
        this.mPrevY = fValueOf;
        this.mDeclined = false;
        if (fValueOf.floatValue() > getResources().getDimension(R.dimen.disable_swipe_after)) {
            this.mDeclined = true;
        }
        if (this.mDeclined) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
