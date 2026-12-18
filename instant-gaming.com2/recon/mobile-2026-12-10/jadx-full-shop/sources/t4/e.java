package t4;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookException;
import com.facebook.internal.y0;
import com.facebook.internal.z0;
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
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f17498a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f17499b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f17500c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f17501d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f17502e = new b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a extends c {
        @Override // t4.e.c
        public void b(ShareLinkContent linkContent) {
            j.f(linkContent, "linkContent");
            if (!y0.e0(linkContent.h())) {
                throw new FacebookException("Cannot share link content with quote using the share api");
            }
        }

        @Override // t4.e.c
        public void d(ShareMediaContent mediaContent) {
            j.f(mediaContent, "mediaContent");
            throw new FacebookException("Cannot share ShareMediaContent using the share api");
        }

        @Override // t4.e.c
        public void e(SharePhoto photo) {
            j.f(photo, "photo");
            e.f17498a.v(photo);
        }

        @Override // t4.e.c
        public void i(ShareVideoContent videoContent) {
            j.f(videoContent, "videoContent");
            if (!y0.e0(videoContent.d())) {
                throw new FacebookException("Cannot share video content with place IDs using the share api");
            }
            if (!y0.f0(videoContent.c())) {
                throw new FacebookException("Cannot share video content with people IDs using the share api");
            }
            if (!y0.e0(videoContent.e())) {
                throw new FacebookException("Cannot share video content with referrer URL using the share api");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends c {
        @Override // t4.e.c
        public void g(ShareStoryContent shareStoryContent) {
            e.f17498a.y(shareStoryContent, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class c {
        public void a(ShareCameraEffectContent cameraEffectContent) {
            j.f(cameraEffectContent, "cameraEffectContent");
            e.f17498a.l(cameraEffectContent);
        }

        public void b(ShareLinkContent linkContent) {
            j.f(linkContent, "linkContent");
            e.f17498a.q(linkContent);
        }

        public void c(ShareMedia medium) {
            j.f(medium, "medium");
            e.s(medium, this);
        }

        public void d(ShareMediaContent mediaContent) {
            j.f(mediaContent, "mediaContent");
            e.f17498a.r(mediaContent, this);
        }

        public void e(SharePhoto photo) {
            j.f(photo, "photo");
            e.f17498a.w(photo);
        }

        public void f(SharePhotoContent photoContent) {
            j.f(photoContent, "photoContent");
            e.f17498a.u(photoContent, this);
        }

        public void g(ShareStoryContent shareStoryContent) {
            e.f17498a.y(shareStoryContent, this);
        }

        public void h(ShareVideo shareVideo) {
            e.f17498a.z(shareVideo);
        }

        public void i(ShareVideoContent videoContent) {
            j.f(videoContent, "videoContent");
            e.f17498a.A(videoContent, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d extends c {
        @Override // t4.e.c
        public void d(ShareMediaContent mediaContent) {
            j.f(mediaContent, "mediaContent");
            throw new FacebookException("Cannot share ShareMediaContent via web sharing dialogs");
        }

        @Override // t4.e.c
        public void e(SharePhoto photo) {
            j.f(photo, "photo");
            e.f17498a.x(photo);
        }

        @Override // t4.e.c
        public void i(ShareVideoContent videoContent) {
            j.f(videoContent, "videoContent");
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
        if (y0.e0(shareCameraEffectContent.i())) {
            throw new FacebookException("Must specify a non-empty effectId");
        }
    }

    public static final void m(ShareContent shareContent) {
        f17498a.k(shareContent, f17500c);
    }

    public static final void n(ShareContent shareContent) {
        f17498a.k(shareContent, f17500c);
    }

    public static final void o(ShareContent shareContent) {
        f17498a.k(shareContent, f17502e);
    }

    public static final void p(ShareContent shareContent) {
        f17498a.k(shareContent, f17499b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(ShareLinkContent shareLinkContent) {
        Uri uriA = shareLinkContent.a();
        if (uriA != null && !y0.g0(uriA)) {
            throw new FacebookException("Content Url must be an http:// or https:// url");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(ShareMediaContent shareMediaContent, c cVar) {
        List listH = shareMediaContent.h();
        if (listH.isEmpty()) {
            throw new FacebookException("Must specify at least one medium in ShareMediaContent.");
        }
        if (listH.size() <= 6) {
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                cVar.c((ShareMedia) it.next());
            }
        } else {
            n nVar = n.f15029a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1));
            j.e(str, "format(locale, format, *args)");
            throw new FacebookException(str);
        }
    }

    public static final void s(ShareMedia medium, c validator) {
        j.f(medium, "medium");
        j.f(validator, "validator");
        if (medium instanceof SharePhoto) {
            validator.e((SharePhoto) medium);
        } else {
            if (medium instanceof ShareVideo) {
                validator.h((ShareVideo) medium);
                return;
            }
            n nVar = n.f15029a;
            String str = String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{medium.getClass().getSimpleName()}, 1));
            j.e(str, "format(locale, format, *args)");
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
        if (listH.isEmpty()) {
            throw new FacebookException("Must specify at least one Photo in SharePhotoContent.");
        }
        if (listH.size() <= 6) {
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                cVar.e((SharePhoto) it.next());
            }
        } else {
            n nVar = n.f15029a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1));
            j.e(str, "format(locale, format, *args)");
            throw new FacebookException(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(SharePhoto sharePhoto) {
        t(sharePhoto);
        Bitmap bitmapC = sharePhoto.c();
        Uri uriE = sharePhoto.e();
        if (bitmapC == null && y0.g0(uriE)) {
            throw new FacebookException("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(SharePhoto sharePhoto) {
        v(sharePhoto);
        if (sharePhoto.c() == null && y0.g0(sharePhoto.e())) {
            return;
        }
        z0.d(z.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(SharePhoto sharePhoto) {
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
    public final void z(ShareVideo shareVideo) {
        if (shareVideo == null) {
            throw new FacebookException("Cannot share a null ShareVideo");
        }
        Uri uriC = shareVideo.c();
        if (uriC == null) {
            throw new FacebookException("ShareVideo does not have a LocalUrl specified");
        }
        if (!y0.Z(uriC) && !y0.c0(uriC)) {
            throw new FacebookException("ShareVideo must reference a video that is on the device");
        }
    }
}
