package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.FacebookButtonBase;
import com.facebook.m;
import com.facebook.o;
import com.facebook.share.model.ShareContent;
import com.facebook.z;
import t4.h;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShareButtonBase extends FacebookButtonBase {
    private m callbackManager;
    private boolean enabledExplicitlySet;
    private int requestCode;
    private ShareContent shareContent;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (m4.a.c(this)) {
                return;
            }
            try {
                ShareButtonBase.this.callExternalOnClickListener(view);
                ShareButtonBase.this.getDialog().j(ShareButtonBase.this.getShareContent());
            } catch (Throwable th) {
                m4.a.b(th, this);
            }
        }
    }

    protected ShareButtonBase(Context context, AttributeSet attributeSet, int i10, String str, String str2) {
        super(context, attributeSet, i10, 0, str, str2);
        this.requestCode = 0;
        this.enabledExplicitlySet = false;
        this.requestCode = isInEditMode() ? 0 : getDefaultRequestCode();
        internalSetEnabled(false);
    }

    private void internalSetEnabled(boolean z10) {
        setEnabled(z10);
        this.enabledExplicitlySet = false;
    }

    private void memorizeCallbackManager(m mVar) {
        m mVar2 = this.callbackManager;
        if (mVar2 == null) {
            this.callbackManager = mVar;
        } else if (mVar2 != mVar) {
            ShareButtonBase.class.toString();
        }
    }

    protected boolean canShare() {
        return getDialog().b(getShareContent());
    }

    @Override // com.facebook.FacebookButtonBase
    protected void configureButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        super.configureButton(context, attributeSet, i10, i11);
        setInternalOnClickListener(getShareOnClickListener());
    }

    protected m getCallbackManager() {
        return this.callbackManager;
    }

    protected abstract ShareDialog getDialog();

    @Override // com.facebook.FacebookButtonBase
    public int getRequestCode() {
        return this.requestCode;
    }

    public ShareContent getShareContent() {
        return this.shareContent;
    }

    protected View.OnClickListener getShareOnClickListener() {
        return new a();
    }

    public void registerCallback(m mVar, o oVar) {
        memorizeCallbackManager(mVar);
        h.w(getRequestCode(), mVar, oVar);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.enabledExplicitlySet = true;
    }

    protected void setRequestCode(int i10) {
        if (!z.J(i10)) {
            this.requestCode = i10;
            return;
        }
        throw new IllegalArgumentException("Request code " + i10 + " cannot be within the range reserved by the Facebook SDK.");
    }

    public void setShareContent(ShareContent shareContent) {
        this.shareContent = shareContent;
        if (this.enabledExplicitlySet) {
            return;
        }
        internalSetEnabled(canShare());
    }

    public void registerCallback(m mVar, o oVar, int i10) {
        setRequestCode(i10);
        registerCallback(mVar, oVar);
    }
}
