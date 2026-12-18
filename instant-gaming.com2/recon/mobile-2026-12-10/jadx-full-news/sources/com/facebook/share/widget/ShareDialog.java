package com.facebook.share.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.b0;
import com.facebook.internal.h;
import com.facebook.internal.i;
import com.facebook.internal.n0;
import com.facebook.share.internal.CameraEffectFeature;
import com.facebook.share.internal.ShareDialogFeature;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.internal.ShareStoryFeature;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import com.facebook.z;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ShareDialog extends i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f8819k = new b(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f8820l = ShareDialog.class.getSimpleName();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f8821m = CallbackManagerImpl.RequestCodeOffset.Share.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f8824j;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum Mode {
        AUTOMATIC,
        NATIVE,
        WEB,
        FEED
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class a extends i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f8830c;

        /* JADX INFO: renamed from: com.facebook.share.widget.ShareDialog$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0120a implements h.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.facebook.internal.a f8832a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f8833b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f8834c;

            C0120a(com.facebook.internal.a aVar, ShareContent shareContent, boolean z10) {
                this.f8832a = aVar;
                this.f8833b = shareContent;
                this.f8834c = z10;
            }

            @Override // com.facebook.internal.h.a
            public Bundle a() {
                return t4.b.c(this.f8832a.c(), this.f8833b, this.f8834c);
            }

            @Override // com.facebook.internal.h.a
            public Bundle getParameters() {
                return t4.c.g(this.f8832a.c(), this.f8833b, this.f8834c);
            }
        }

        public a() {
            super();
            this.f8830c = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.b
        public Object c() {
            return this.f8830c;
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent content, boolean z10) {
            k.f(content, "content");
            return (content instanceof ShareCameraEffectContent) && ShareDialog.f8819k.d(content.getClass());
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.facebook.internal.a b(ShareContent content) {
            k.f(content, "content");
            t4.e.n(content);
            com.facebook.internal.a aVarE = ShareDialog.this.e();
            boolean zN = ShareDialog.this.n();
            com.facebook.internal.f fVarG = ShareDialog.f8819k.g(content.getClass());
            if (fVarG == null) {
                return null;
            }
            h.j(aVarE, new C0120a(aVarE, content, zN), fVarG);
            return aVarE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(Class cls) {
            com.facebook.internal.f fVarG = g(cls);
            return fVarG != null && h.b(fVarG);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean e(ShareContent shareContent) {
            return f(shareContent.getClass());
        }

        private final boolean f(Class cls) {
            if (ShareLinkContent.class.isAssignableFrom(cls)) {
                return true;
            }
            return SharePhotoContent.class.isAssignableFrom(cls) && AccessToken.f7130p.g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final com.facebook.internal.f g(Class cls) {
            if (ShareLinkContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.SHARE_DIALOG;
            }
            if (SharePhotoContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.PHOTOS;
            }
            if (ShareVideoContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.VIDEO;
            }
            if (ShareMediaContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.MULTIMEDIA;
            }
            if (ShareCameraEffectContent.class.isAssignableFrom(cls)) {
                return CameraEffectFeature.SHARE_CAMERA_EFFECT;
            }
            if (ShareStoryContent.class.isAssignableFrom(cls)) {
                return ShareStoryFeature.SHARE_STORY_ASSET;
            }
            return null;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class c extends i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f8835c;

        public c() {
            super();
            this.f8835c = Mode.FEED;
        }

        @Override // com.facebook.internal.i.b
        public Object c() {
            return this.f8835c;
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent content, boolean z10) {
            k.f(content, "content");
            return (content instanceof ShareLinkContent) || (content instanceof ShareFeedContent);
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.facebook.internal.a b(ShareContent content) {
            Bundle bundleD;
            k.f(content, "content");
            ShareDialog shareDialog = ShareDialog.this;
            shareDialog.o(shareDialog.f(), content, Mode.FEED);
            com.facebook.internal.a aVarE = ShareDialog.this.e();
            if (content instanceof ShareLinkContent) {
                t4.e.p(content);
                bundleD = t4.i.e((ShareLinkContent) content);
            } else {
                if (!(content instanceof ShareFeedContent)) {
                    return null;
                }
                bundleD = t4.i.d((ShareFeedContent) content);
            }
            h.l(aVarE, "feed", bundleD);
            return aVarE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class d extends i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f8837c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements h.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.facebook.internal.a f8839a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f8840b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f8841c;

            a(com.facebook.internal.a aVar, ShareContent shareContent, boolean z10) {
                this.f8839a = aVar;
                this.f8840b = shareContent;
                this.f8841c = z10;
            }

            @Override // com.facebook.internal.h.a
            public Bundle a() {
                return t4.b.c(this.f8839a.c(), this.f8840b, this.f8841c);
            }

            @Override // com.facebook.internal.h.a
            public Bundle getParameters() {
                return t4.c.g(this.f8839a.c(), this.f8840b, this.f8841c);
            }
        }

        public d() {
            super();
            this.f8837c = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.b
        public Object c() {
            return this.f8837c;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0041  */
        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent content, boolean z10) {
            boolean zB;
            String strH;
            k.f(content, "content");
            if (!(content instanceof ShareCameraEffectContent) && !(content instanceof ShareStoryContent)) {
                if (z10) {
                    zB = true;
                } else {
                    zB = content.f() != null ? h.b(ShareDialogFeature.HASHTAG) : true;
                    if ((content instanceof ShareLinkContent) && (strH = ((ShareLinkContent) content).h()) != null && strH.length() != 0) {
                        if (zB && h.b(ShareDialogFeature.LINK_SHARE_QUOTES)) {
                            zB = true;
                        } else {
                            zB = false;
                        }
                    }
                }
                if (zB && ShareDialog.f8819k.d(content.getClass())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.facebook.internal.a b(ShareContent content) {
            k.f(content, "content");
            ShareDialog shareDialog = ShareDialog.this;
            shareDialog.o(shareDialog.f(), content, Mode.NATIVE);
            t4.e.n(content);
            com.facebook.internal.a aVarE = ShareDialog.this.e();
            boolean zN = ShareDialog.this.n();
            com.facebook.internal.f fVarG = ShareDialog.f8819k.g(content.getClass());
            if (fVarG == null) {
                return null;
            }
            h.j(aVarE, new a(aVarE, content, zN), fVarG);
            return aVarE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class e extends i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f8842c;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a implements h.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.facebook.internal.a f8844a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ShareContent f8845b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f8846c;

            a(com.facebook.internal.a aVar, ShareContent shareContent, boolean z10) {
                this.f8844a = aVar;
                this.f8845b = shareContent;
                this.f8846c = z10;
            }

            @Override // com.facebook.internal.h.a
            public Bundle a() {
                return t4.b.c(this.f8844a.c(), this.f8845b, this.f8846c);
            }

            @Override // com.facebook.internal.h.a
            public Bundle getParameters() {
                return t4.c.g(this.f8844a.c(), this.f8845b, this.f8846c);
            }
        }

        public e() {
            super();
            this.f8842c = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.b
        public Object c() {
            return this.f8842c;
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent content, boolean z10) {
            k.f(content, "content");
            return (content instanceof ShareStoryContent) && ShareDialog.f8819k.d(content.getClass());
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.facebook.internal.a b(ShareContent content) {
            k.f(content, "content");
            t4.e.o(content);
            com.facebook.internal.a aVarE = ShareDialog.this.e();
            boolean zN = ShareDialog.this.n();
            com.facebook.internal.f fVarG = ShareDialog.f8819k.g(content.getClass());
            if (fVarG == null) {
                return null;
            }
            h.j(aVarE, new a(aVarE, content, zN), fVarG);
            return aVarE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private final class f extends i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f8847c;

        public f() {
            super();
            this.f8847c = Mode.WEB;
        }

        private final SharePhotoContent e(SharePhotoContent sharePhotoContent, UUID uuid) {
            SharePhotoContent.a aVarR = new SharePhotoContent.a().r(sharePhotoContent);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = sharePhotoContent.h().size();
            for (int i10 = 0; i10 < size; i10++) {
                SharePhoto sharePhotoD = (SharePhoto) sharePhotoContent.h().get(i10);
                Bitmap bitmapC = sharePhotoD.c();
                if (bitmapC != null) {
                    n0.a aVarD = n0.d(uuid, bitmapC);
                    sharePhotoD = new SharePhoto.a().i(sharePhotoD).m(Uri.parse(aVarD.b())).k(null).d();
                    arrayList2.add(aVarD);
                }
                arrayList.add(sharePhotoD);
            }
            aVarR.s(arrayList);
            n0.a(arrayList2);
            return aVarR.p();
        }

        private final String g(ShareContent shareContent) {
            if ((shareContent instanceof ShareLinkContent) || (shareContent instanceof SharePhotoContent)) {
                return FirebaseAnalytics.Event.SHARE;
            }
            return null;
        }

        @Override // com.facebook.internal.i.b
        public Object c() {
            return this.f8847c;
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(ShareContent content, boolean z10) {
            k.f(content, "content");
            return ShareDialog.f8819k.e(content);
        }

        @Override // com.facebook.internal.i.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public com.facebook.internal.a b(ShareContent content) {
            Bundle bundleB;
            k.f(content, "content");
            ShareDialog shareDialog = ShareDialog.this;
            shareDialog.o(shareDialog.f(), content, Mode.WEB);
            com.facebook.internal.a aVarE = ShareDialog.this.e();
            t4.e.p(content);
            if (content instanceof ShareLinkContent) {
                bundleB = t4.i.a((ShareLinkContent) content);
            } else {
                if (!(content instanceof SharePhotoContent)) {
                    return null;
                }
                bundleB = t4.i.b(e((SharePhotoContent) content, aVarE.c()));
            }
            h.l(aVarE, g(content), bundleB);
            return aVarE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8849a;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.AUTOMATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.WEB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8849a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareDialog(Activity activity, int i10) {
        super(activity, i10);
        k.f(activity, "activity");
        this.f8823i = true;
        this.f8824j = kotlin.collections.k.g(new d(), new c(), new f(), new a(), new e());
        t4.h.y(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(Context context, ShareContent shareContent, Mode mode) {
        String str;
        if (this.f8823i) {
            mode = Mode.AUTOMATIC;
        }
        int i10 = g.f8849a[mode.ordinal()];
        String str2 = "unknown";
        if (i10 == 1) {
            str = "automatic";
        } else if (i10 != 2) {
            str = i10 != 3 ? "unknown" : "native";
        } else {
            str = "web";
        }
        com.facebook.internal.f fVarG = f8819k.g(shareContent.getClass());
        if (fVarG == ShareDialogFeature.SHARE_DIALOG) {
            str2 = "status";
        } else if (fVarG == ShareDialogFeature.PHOTOS) {
            str2 = "photo";
        } else if (fVarG == ShareDialogFeature.VIDEO) {
            str2 = "video";
        }
        com.facebook.appevents.f fVarA = com.facebook.appevents.f.f7579b.a(context, z.n());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_show", str);
        bundle.putString("fb_share_dialog_content_type", str2);
        fVarA.g("fb_share_dialog_show", bundle);
    }

    @Override // com.facebook.internal.i
    protected com.facebook.internal.a e() {
        return new com.facebook.internal.a(h(), null, 2, null);
    }

    @Override // com.facebook.internal.i
    protected List g() {
        return this.f8824j;
    }

    public boolean n() {
        return this.f8822h;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareDialog(Fragment fragment, int i10) {
        this(new b0(fragment), i10);
        k.f(fragment, "fragment");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareDialog(android.app.Fragment fragment, int i10) {
        this(new b0(fragment), i10);
        k.f(fragment, "fragment");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareDialog(b0 fragmentWrapper, int i10) {
        super(fragmentWrapper, i10);
        k.f(fragmentWrapper, "fragmentWrapper");
        this.f8823i = true;
        this.f8824j = kotlin.collections.k.g(new d(), new c(), new f(), new a(), new e());
        t4.h.y(i10);
    }
}
