package t4;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookException;
import com.facebook.internal.w0;
import com.facebook.internal.x0;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.facebook.z;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.o;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f17483a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f17484b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f17485c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f17486d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f17487e = new b();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class a extends c {
        @Override // t4.e.c
        public void b(ShareLinkContent linkContent) {
            k.f(linkContent, "linkContent");
            if (!w0.e0(linkContent.h())) {
                throw new FacebookException("Cannot share link content with quote using the share api");
            }
        }

        @Override // t4.e.c
        public void d(ShareMediaContent mediaContent) {
            k.f(mediaContent, "mediaContent");
            throw new FacebookException("Cannot share ShareMediaContent using the share api");
        }

        @Override // t4.e.c
        public void e(SharePhoto photo) {
            k.f(photo, "photo");
            e.f17483a.v(photo, this);
        }

        @Override // t4.e.c
        public void i(ShareVideoContent videoContent) {
            k.f(videoContent, "videoContent");
            if (!w0.e0(videoContent.d())) {
                throw new FacebookException("Cannot share video content with place IDs using the share api");
            }
            if (!w0.f0(videoContent.c())) {
                throw new FacebookException("Cannot share video content with people IDs using the share api");
            }
            if (!w0.e0(videoContent.e())) {
                throw new FacebookException("Cannot share video content with referrer URL using the share api");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends c {
        @Override // t4.e.c
        public void g(ShareStoryContent shareStoryContent) {
            e.f17483a.y(shareStoryContent, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class c {
        public void a(ShareCameraEffectContent cameraEffectContent) {
            k.f(cameraEffectContent, "cameraEffectContent");
            e.f17483a.l(cameraEffectContent);
        }

        public void b(ShareLinkContent linkContent) {
            k.f(linkContent, "linkContent");
            e.f17483a.q(linkContent, this);
        }

        public void c(ShareMedia medium) {
            k.f(medium, "medium");
            e.s(medium, this);
        }

        public void d(ShareMediaContent mediaContent) {
            k.f(mediaContent, "mediaContent");
            e.f17483a.r(mediaContent, this);
        }

        public void e(SharePhoto photo) {
            k.f(photo, "photo");
            e.f17483a.w(photo, this);
        }

        public void f(SharePhotoContent photoContent) {
            k.f(photoContent, "photoContent");
            e.f17483a.u(photoContent, this);
        }

        public void g(ShareStoryContent shareStoryContent) {
            e.f17483a.y(shareStoryContent, this);
        }

        public void h(ShareVideo shareVideo) {
            e.f17483a.z(shareVideo, this);
        }

        public void i(ShareVideoContent videoContent) {
            k.f(videoContent, "videoContent");
            e.f17483a.A(videoContent, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d extends c {
        @Override // t4.e.c
        public void d(ShareMediaContent mediaContent) {
            k.f(mediaContent, "mediaContent");
            throw new FacebookException("Cannot share ShareMediaContent via web sharing dialogs");
        }

        @Override // t4.e.c
        public void e(SharePhoto photo) {
            k.f(photo, "photo");
            e.f17483a.x(photo, this);
        }

        @Override // t4.e.c
        public void i(ShareVideoContent videoContent) {
            k.f(videoContent, "videoContent");
            throw new FacebookException("Cannot share ShareVideoContent via web sharing dialogs");
        }
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(ShareVideoContent shareVideoContent, c cVar) {
        cVar.h(shareVideoContent.k());
        SharePhoto sharePhotoJ = shareVideoContent.j();
        if (sharePhotoJ != null) {
            cVar.e(sharePhotoJ);
        }
    }

    private final void k(ShareContent shareContent, c cVar) {
        if (shareContent == null) {
            throw new FacebookException("Must provide non-null content to share");
        }
        if (shareContent instanceof ShareLinkContent) {
            cVar.b((ShareLinkContent) shareContent);
            return;
        }
        if (shareContent instanceof SharePhotoContent) {
            cVar.f((SharePhotoContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareVideoContent) {
            cVar.i((ShareVideoContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareMediaContent) {
            cVar.d((ShareMediaContent) shareContent);
        } else if (shareContent instanceof ShareCameraEffectContent) {
            cVar.a((ShareCameraEffectContent) shareContent);
        } else if (shareContent instanceof ShareStoryContent) {
            cVar.g((ShareStoryContent) shareContent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ShareCameraEffectContent shareCameraEffectContent) {
        if (w0.e0(shareCameraEffectContent.i())) {
            throw new FacebookException("Must specify a non-empty effectId");
        }
    }

    public static final void m(ShareContent shareContent) {
        f17483a.k(shareContent, f17485c);
    }

    public static final void n(ShareContent shareContent) {
        f17483a.k(shareContent, f17485c);
    }

    public static final void o(ShareContent shareContent) {
        f17483a.k(shareContent, f17487e);
    }

    public static final void p(ShareContent shareContent) {
        f17483a.k(shareContent, f17484b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(ShareLinkContent shareLinkContent, c cVar) {
        Uri uriA = shareLinkContent.a();
        if (uriA != null && !w0.g0(uriA)) {
            throw new FacebookException("Content Url must be an http:// or https:// url");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(ShareMediaContent shareMediaContent, c cVar) {
        List listH = shareMediaContent.h();
        if (listH == null || listH.isEmpty()) {
            throw new FacebookException("Must specify at least one medium in ShareMediaContent.");
        }
        if (listH.size() <= 6) {
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                cVar.c((ShareMedia) it.next());
            }
        } else {
            o oVar = o.f15013a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1));
            k.e(str, "format(locale, format, *args)");
            throw new FacebookException(str);
        }
    }

    public static final void s(ShareMedia medium, c validator) {
        k.f(medium, "medium");
        k.f(validator, "validator");
        if (medium instanceof SharePhoto) {
            validator.e((SharePhoto) medium);
        } else {
            if (medium instanceof ShareVideo) {
                validator.h((ShareVideo) medium);
                return;
            }
            o oVar = o.f15013a;
            String str = String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{medium.getClass().getSimpleName()}, 1));
            k.e(str, "format(locale, format, *args)");
            throw new FacebookException(str);
        }
    }

    private final void t(SharePhoto sharePhoto) {
        if (sharePhoto == null) {
            throw new FacebookException("Cannot share a null SharePhoto");
        }
        Bitmap bitmapC = sharePhoto.c();
        Uri uriE = sharePhoto.e();
        if (bitmapC == null && uriE == null) {
            throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(SharePhotoContent sharePhotoContent, c cVar) {
        List listH = sharePhotoContent.h();
        if (listH == null || listH.isEmpty()) {
            throw new FacebookException("Must specify at least one Photo in SharePhotoContent.");
        }
        if (listH.size() <= 6) {
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                cVar.e((SharePhoto) it.next());
            }
        } else {
            o oVar = o.f15013a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1));
            k.e(str, "format(locale, format, *args)");
            throw new FacebookException(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(SharePhoto sharePhoto, c cVar) {
        t(sharePhoto);
        Bitmap bitmapC = sharePhoto.c();
        Uri uriE = sharePhoto.e();
        if (bitmapC == null && w0.g0(uriE)) {
            throw new FacebookException("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(SharePhoto sharePhoto, c cVar) {
        v(sharePhoto, cVar);
        if (sharePhoto.c() == null && w0.g0(sharePhoto.e())) {
            return;
        }
        x0.d(z.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(SharePhoto sharePhoto, c cVar) {
        t(sharePhoto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(ShareStoryContent shareStoryContent, c cVar) {
        if (shareStoryContent == null || (shareStoryContent.i() == null && shareStoryContent.k() == null)) {
            throw new FacebookException("Must pass the Facebook app a background asset, a sticker asset, or both");
        }
        if (shareStoryContent.i() != null) {
            cVar.c(shareStoryContent.i());
        }
        if (shareStoryContent.k() != null) {
            cVar.e(shareStoryContent.k());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(ShareVideo shareVideo, c cVar) {
        if (shareVideo == null) {
            throw new FacebookException("Cannot share a null ShareVideo");
        }
        Uri uriC = shareVideo.c();
        if (uriC == null) {
            throw new FacebookException("ShareVideo does not have a LocalUrl specified");
        }
        if (!w0.Z(uriC) && !w0.c0(uriC)) {
            throw new FacebookException("ShareVideo must reference a video that is on the device");
        }
    }
}
