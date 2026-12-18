package com.facebook.share.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.b0;
import com.facebook.internal.f;
import com.facebook.internal.h;
import com.facebook.internal.i;
import com.facebook.share.internal.MessageDialogFeature;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import java.util.ArrayList;
import java.util.List;
import t4.c;
import t4.e;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ShareDialog {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f8850o = CallbackManagerImpl.RequestCodeOffset.Message.b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8851n;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private class b extends i.b {

        /* JADX INFO: renamed from: com.facebook.share.widget.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        class C0122a implements h.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.facebook.internal.a f8853a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f8854b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f8855c;

            C0122a(com.facebook.internal.a aVar, ShareContent shareContent, boolean z10) {
                this.f8853a = aVar;
                this.f8854b = shareContent;
                this.f8855c = z10;
            }

            @Override // com.facebook.internal.h.a
            public Bundle a() {
                return t4.b.c(this.f8853a.c(), this.f8854b, this.f8855c);
            }

            @Override // com.facebook.internal.h.a
            public Bundle getParameters() {
                return c.g(this.f8853a.c(), this.f8854b, this.f8855c);
            }
        }

        private b() {
            super();
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent shareContent, boolean z10) {
            return shareContent != null && a.s(shareContent.getClass());
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.facebook.internal.a b(ShareContent shareContent) {
            e.m(shareContent);
            com.facebook.internal.a aVarE = a.this.e();
            boolean zN = a.this.n();
            a.u(a.this.f(), shareContent, aVarE);
            h.j(aVarE, new C0122a(aVarE, shareContent, zN), a.t(shareContent.getClass()));
            return aVarE;
        }
    }

    a(Activity activity, int i10) {
        super(activity, i10);
        this.f8851n = false;
        t4.h.y(i10);
    }

    public static boolean s(Class cls) {
        f fVarT = t(cls);
        return fVarT != null && h.b(fVarT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f t(Class cls) {
        if (ShareLinkContent.class.isAssignableFrom(cls)) {
            return MessageDialogFeature.MESSAGE_DIALOG;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u(Context context, ShareContent shareContent, com.facebook.internal.a aVar) {
        String str;
        f fVarT = t(shareContent.getClass());
        if (fVarT == MessageDialogFeature.MESSAGE_DIALOG) {
            str = "status";
        } else if (fVarT == MessageDialogFeature.MESSENGER_GENERIC_TEMPLATE) {
            str = "GenericTemplate";
        } else {
            str = fVarT == MessageDialogFeature.MESSENGER_MEDIA_TEMPLATE ? "MediaTemplate" : "unknown";
        }
        com.facebook.appevents.f fVar = new com.facebook.appevents.f(context);
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_content_type", str);
        bundle.putString("fb_share_dialog_content_uuid", aVar.c().toString());
        bundle.putString("fb_share_dialog_content_page_id", shareContent.b());
        fVar.g("fb_messenger_share_dialog_show", bundle);
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.i
    protected com.facebook.internal.a e() {
        return new com.facebook.internal.a(h());
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.i
    protected List g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        return arrayList;
    }

    @Override // com.facebook.share.widget.ShareDialog
    public boolean n() {
        return this.f8851n;
    }

    a(Fragment fragment, int i10) {
        this(new b0(fragment), i10);
    }

    a(android.app.Fragment fragment, int i10) {
        this(new b0(fragment), i10);
    }

    private a(b0 b0Var, int i10) {
        super(b0Var, i10);
        this.f8851n = false;
        t4.h.y(i10);
    }
}
