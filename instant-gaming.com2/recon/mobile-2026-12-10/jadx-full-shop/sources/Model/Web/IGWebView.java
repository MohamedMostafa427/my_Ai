package Model.Web;

import Interface.OnScrollChangedListener;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class IGWebView extends WebView {
    private final a.d bundleHelper;
    OnScrollChangedListener mOnScrollChangeListener;

    public IGWebView(Context context) {
        super(context);
        this.bundleHelper = new a.d(context);
        initView(context);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void initView(Context context) {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setUseWideViewPort(true);
        getSettings().setLoadWithOverviewMode(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setCacheMode(-1);
        getSettings().setUserAgentString(this.bundleHelper.b());
        getSettings().setLoadsImagesAutomatically(true);
        getSettings().setDatabaseEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setAllowFileAccess(true);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setSupportMultipleWindows(true);
        setBackgroundColor(0);
    }

    public void SafeScrollTo(int i10, int i11) {
        OnScrollChangedListener onScrollChangedListener = this.mOnScrollChangeListener;
        this.mOnScrollChangeListener = null;
        scrollTo(i10, i11);
        this.mOnScrollChangeListener = onScrollChangedListener;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        OnScrollChangedListener onScrollChangedListener = this.mOnScrollChangeListener;
        if (onScrollChangedListener != null) {
            onScrollChangedListener.onScrollChange(this, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public boolean postDelayed(Runnable runnable, long j10) {
        return super.postDelayed(runnable, j10);
    }

    public void setOnScrollChangedListener(OnScrollChangedListener onScrollChangedListener) {
        this.mOnScrollChangeListener = onScrollChangedListener;
    }

    public IGWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bundleHelper = new a.d(context);
        initView(context);
    }

    public IGWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.bundleHelper = new a.d(context);
        initView(context);
    }
}
