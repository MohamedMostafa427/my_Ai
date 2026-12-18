package Model;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.instantgaming.android.news.R;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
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
