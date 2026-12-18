package t4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.o0;
import com.facebook.internal.q0;
import com.facebook.internal.y0;
import com.facebook.m;
import com.facebook.o;
import com.facebook.share.model.CameraEffectTextures;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.facebook.z;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f17506a = new h();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f17507b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o oVar) {
            super(oVar);
            this.f17507b = oVar;
        }

        @Override // t4.d
        public void a(com.facebook.internal.a appCall) {
            j.f(appCall, "appCall");
            h.q(this.f17507b);
        }

        @Override // t4.d
        public void b(com.facebook.internal.a appCall, FacebookException error) {
            j.f(appCall, "appCall");
            j.f(error, "error");
            h.r(this.f17507b, error);
        }

        @Override // t4.d
        public void c(com.facebook.internal.a appCall, Bundle bundle) {
            j.f(appCall, "appCall");
            if (bundle != null) {
                String strH = h.h(bundle);
                if (strH == null || kotlin.text.f.A("post", strH, true)) {
                    h.s(this.f17507b, h.j(bundle));
                } else if (kotlin.text.f.A("cancel", strH, true)) {
                    h.q(this.f17507b);
                } else {
                    h.r(this.f17507b, new FacebookException("UnknownError"));
                }
            }
        }
    }

    private h() {
    }

    private final com.facebook.internal.a c(int i10, Intent intent) {
        UUID uuidT = q0.t(intent);
        if (uuidT == null) {
            return null;
        }
        return com.facebook.internal.a.f8030d.b(uuidT, i10);
    }

    private final o0.a d(UUID uuid, Uri uri, Bitmap bitmap) {
        if (bitmap != null) {
            return o0.d(uuid, bitmap);
        }
        if (uri != null) {
            return o0.e(uuid, uri);
        }
        return null;
    }

    private final o0.a e(UUID uuid, ShareMedia shareMedia) {
        Uri uriC;
        Bitmap bitmapC;
        if (shareMedia instanceof SharePhoto) {
            SharePhoto sharePhoto = (SharePhoto) shareMedia;
            bitmapC = sharePhoto.c();
            uriC = sharePhoto.e();
        } else if (shareMedia instanceof ShareVideo) {
            uriC = ((ShareVideo) shareMedia).c();
            bitmapC = null;
        } else {
            uriC = null;
            bitmapC = null;
        }
        return d(uuid, uriC, bitmapC);
    }

    public static final Bundle f(ShareStoryContent shareStoryContent, UUID appCallId) {
        j.f(appCallId, "appCallId");
        Bundle bundle = null;
        if (shareStoryContent != null && shareStoryContent.i() != null) {
            ShareMedia shareMediaI = shareStoryContent.i();
            o0.a aVarE = f17506a.e(appCallId, shareMediaI);
            if (aVarE == null) {
                return null;
            }
            bundle = new Bundle();
            bundle.putString("type", shareMediaI.b().name());
            bundle.putString("uri", aVarE.b());
            String strN = n(aVarE.e());
            if (strN != null) {
                y0.s0(bundle, "extension", strN);
            }
            o0.a(k.e(aVarE));
        }
        return bundle;
    }

    public static final List g(ShareMediaContent shareMediaContent, UUID appCallId) {
        List<ShareMedia> listH;
        Bundle bundle;
        j.f(appCallId, "appCallId");
        if (shareMediaContent == null || (listH = shareMediaContent.h()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ShareMedia shareMedia : listH) {
            o0.a aVarE = f17506a.e(appCallId, shareMedia);
            if (aVarE == null) {
                bundle = null;
            } else {
                arrayList.add(aVarE);
                bundle = new Bundle();
                bundle.putString("type", shareMedia.b().name());
                bundle.putString("uri", aVarE.b());
            }
            if (bundle != null) {
                arrayList2.add(bundle);
            }
        }
        o0.a(arrayList);
        return arrayList2;
    }

    public static final String h(Bundle result) {
        j.f(result, "result");
        return result.containsKey("completionGesture") ? result.getString("completionGesture") : result.getString("com.facebook.platform.extra.COMPLETION_GESTURE");
    }

    public static final List i(SharePhotoContent sharePhotoContent, UUID appCallId) {
        List listH;
        j.f(appCallId, "appCallId");
        if (sharePhotoContent == null || (listH = sharePhotoContent.h()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            o0.a aVarE = f17506a.e(appCallId, (SharePhoto) it.next());
            if (aVarE != null) {
                arrayList.add(aVarE);
            }
        }
        ArrayList arrayList2 = new ArrayList(k.w(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(((o0.a) obj).b());
        }
        o0.a(arrayList);
        return arrayList2;
    }

    public static final String j(Bundle result) {
        j.f(result, "result");
        if (result.containsKey("postId")) {
            return result.getString("postId");
        }
        return result.containsKey("com.facebook.platform.extra.POST_ID") ? result.getString("com.facebook.platform.extra.POST_ID") : result.getString("post_id");
    }

    public static final d k(o oVar) {
        return new a(oVar);
    }

    public static final Bundle l(ShareStoryContent shareStoryContent, UUID appCallId) {
        j.f(appCallId, "appCallId");
        if (shareStoryContent == null || shareStoryContent.k() == null) {
            return null;
        }
        new ArrayList().add(shareStoryContent.k());
        o0.a aVarE = f17506a.e(appCallId, shareStoryContent.k());
        if (aVarE == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("uri", aVarE.b());
        String strN = n(aVarE.e());
        if (strN != null) {
            y0.s0(bundle, "extension", strN);
        }
        o0.a(k.e(aVarE));
        return bundle;
    }

    public static final Bundle m(ShareCameraEffectContent shareCameraEffectContent, UUID appCallId) {
        CameraEffectTextures cameraEffectTexturesJ;
        j.f(appCallId, "appCallId");
        if (shareCameraEffectContent == null || (cameraEffectTexturesJ = shareCameraEffectContent.j()) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (String str : cameraEffectTexturesJ.d()) {
            o0.a aVarD = f17506a.d(appCallId, cameraEffectTexturesJ.c(str), cameraEffectTexturesJ.b(str));
            if (aVarD != null) {
                arrayList.add(aVarD);
                bundle.putString(str, aVarD.b());
            }
        }
        o0.a(arrayList);
        return bundle;
    }

    public static final String n(Uri uri) {
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        j.e(string, "uri.toString()");
        int iG0 = kotlin.text.f.g0(string, '.', 0, false, 6, null);
        if (iG0 == -1) {
            return null;
        }
        String strSubstring = string.substring(iG0);
        j.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final String o(ShareVideoContent shareVideoContent, UUID appCallId) {
        ShareVideo shareVideoK;
        Uri uriC;
        j.f(appCallId, "appCallId");
        if (shareVideoContent == null || (shareVideoK = shareVideoContent.k()) == null || (uriC = shareVideoK.c()) == null) {
            return null;
        }
        o0.a aVarE = o0.e(appCallId, uriC);
        o0.a(k.e(aVarE));
        return aVarE.b();
    }

    public static final boolean p(int i10, int i11, Intent intent, d dVar) {
        com.facebook.internal.a aVarC = f17506a.c(i10, intent);
        if (aVarC == null) {
            return false;
        }
        o0.c(aVarC.c());
        if (dVar == null) {
            return true;
        }
        FacebookException facebookExceptionV = intent != null ? q0.v(q0.u(intent)) : null;
        if (facebookExceptionV == null) {
            dVar.c(aVarC, intent != null ? q0.C(intent) : null);
        } else if (facebookExceptionV instanceof FacebookOperationCanceledException) {
            dVar.a(aVarC);
        } else {
            dVar.b(aVarC, facebookExceptionV);
        }
        return true;
    }

    public static final void q(o oVar) {
        f17506a.t("cancelled", null);
        if (oVar != null) {
            oVar.onCancel();
        }
    }

    public static final void r(o oVar, FacebookException ex) {
        j.f(ex, "ex");
        f17506a.t(Constants.IPC_BUNDLE_KEY_SEND_ERROR, ex.getMessage());
        if (oVar != null) {
            oVar.a(ex);
        }
    }

    public static final void s(o oVar, String str) {
        f17506a.t("succeeded", null);
        if (oVar != null) {
            oVar.onSuccess(new s4.b(str));
        }
    }

    private final void t(String str, String str2) {
        com.facebook.appevents.f fVar = new com.facebook.appevents.f(z.m());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_outcome", str);
        if (str2 != null) {
            bundle.putString("error_message", str2);
        }
        fVar.g("fb_share_dialog_result", bundle);
    }

    public static final GraphRequest u(AccessToken accessToken, Uri imageUri, GraphRequest.b bVar) {
        j.f(imageUri, "imageUri");
        String path = imageUri.getPath();
        if (y0.c0(imageUri) && path != null) {
            return v(accessToken, new File(path), bVar);
        }
        if (!y0.Z(imageUri)) {
            throw new FacebookException("The image Uri must be either a file:// or content:// Uri");
        }
        GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = new GraphRequest.ParcelableResourceWithMimeType(imageUri, "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", parcelableResourceWithMimeType);
        return new GraphRequest(accessToken, "me/staging_resources", bundle, HttpMethod.POST, bVar, null, 32, null);
    }

    public static final GraphRequest v(AccessToken accessToken, File file, GraphRequest.b bVar) {
        GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = new GraphRequest.ParcelableResourceWithMimeType(ParcelFileDescriptor.open(file, 268435456), "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", parcelableResourceWithMimeType);
        return new GraphRequest(accessToken, "me/staging_resources", bundle, HttpMethod.POST, bVar, null, 32, null);
    }

    public static final void w(final int i10, m mVar, final o oVar) {
        if (!(mVar instanceof CallbackManagerImpl)) {
            throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((CallbackManagerImpl) mVar).c(i10, new CallbackManagerImpl.a() { // from class: t4.f
            @Override // com.facebook.internal.CallbackManagerImpl.a
            public final boolean a(int i11, Intent intent) {
                return h.x(i10, oVar, i11, intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(int i10, o oVar, int i11, Intent intent) {
        return p(i10, i11, intent, k(oVar));
    }

    public static final void y(final int i10) {
        CallbackManagerImpl.f7913b.c(i10, new CallbackManagerImpl.a() { // from class: t4.g
            @Override // com.facebook.internal.CallbackManagerImpl.a
            public final boolean a(int i11, Intent intent) {
                return h.z(i10, i11, intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(int i10, int i11, Intent intent) {
        return p(i10, i11, intent, k(null));
    }
}
