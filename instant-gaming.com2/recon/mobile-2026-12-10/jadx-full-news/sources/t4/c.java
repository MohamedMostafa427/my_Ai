package t4;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.w0;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f17481a = new c();

    private c() {
    }

    private final Bundle a(ShareCameraEffectContent shareCameraEffectContent, Bundle bundle, boolean z10) {
        Bundle bundleH = h(shareCameraEffectContent, z10);
        w0.s0(bundleH, "effect_id", shareCameraEffectContent.i());
        if (bundle != null) {
            bundleH.putBundle("effect_textures", bundle);
        }
        try {
            JSONObject jSONObjectA = a.a(shareCameraEffectContent.h());
            if (jSONObjectA == null) {
                return bundleH;
            }
            w0.s0(bundleH, "effect_arguments", jSONObjectA.toString());
            return bundleH;
        } catch (JSONException e10) {
            throw new FacebookException("Unable to create a JSON Object from the provided CameraEffectArguments: " + e10.getMessage());
        }
    }

    private final Bundle b(ShareLinkContent shareLinkContent, boolean z10) {
        Bundle bundleH = h(shareLinkContent, z10);
        w0.s0(bundleH, "QUOTE", shareLinkContent.h());
        w0.t0(bundleH, "MESSENGER_LINK", shareLinkContent.a());
        w0.t0(bundleH, "TARGET_DISPLAY", shareLinkContent.a());
        return bundleH;
    }

    private final Bundle c(ShareMediaContent shareMediaContent, List list, boolean z10) {
        Bundle bundleH = h(shareMediaContent, z10);
        bundleH.putParcelableArrayList("MEDIA", new ArrayList<>(list));
        return bundleH;
    }

    private final Bundle d(SharePhotoContent sharePhotoContent, List list, boolean z10) {
        Bundle bundleH = h(sharePhotoContent, z10);
        bundleH.putStringArrayList("PHOTOS", new ArrayList<>(list));
        return bundleH;
    }

    private final Bundle e(ShareStoryContent shareStoryContent, Bundle bundle, Bundle bundle2, boolean z10) {
        Bundle bundleH = h(shareStoryContent, z10);
        if (bundle != null) {
            bundleH.putParcelable("bg_asset", bundle);
        }
        if (bundle2 != null) {
            bundleH.putParcelable("interactive_asset_uri", bundle2);
        }
        List listJ = shareStoryContent.j();
        if (listJ != null && !listJ.isEmpty()) {
            bundleH.putStringArrayList("top_background_color_list", new ArrayList<>(listJ));
        }
        w0.s0(bundleH, "content_url", shareStoryContent.h());
        return bundleH;
    }

    private final Bundle f(ShareVideoContent shareVideoContent, String str, boolean z10) {
        Bundle bundleH = h(shareVideoContent, z10);
        w0.s0(bundleH, "TITLE", shareVideoContent.i());
        w0.s0(bundleH, "DESCRIPTION", shareVideoContent.h());
        w0.s0(bundleH, "VIDEO", str);
        return bundleH;
    }

    public static final Bundle g(UUID callId, ShareContent shareContent, boolean z10) {
        k.f(callId, "callId");
        k.f(shareContent, "shareContent");
        if (shareContent instanceof ShareLinkContent) {
            return f17481a.b((ShareLinkContent) shareContent, z10);
        }
        if (shareContent instanceof SharePhotoContent) {
            SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
            List listI = h.i(sharePhotoContent, callId);
            if (listI == null) {
                listI = kotlin.collections.k.l();
            }
            return f17481a.d(sharePhotoContent, listI, z10);
        }
        if (shareContent instanceof ShareVideoContent) {
            ShareVideoContent shareVideoContent = (ShareVideoContent) shareContent;
            return f17481a.f(shareVideoContent, h.o(shareVideoContent, callId), z10);
        }
        if (shareContent instanceof ShareMediaContent) {
            ShareMediaContent shareMediaContent = (ShareMediaContent) shareContent;
            List listG = h.g(shareMediaContent, callId);
            if (listG == null) {
                listG = kotlin.collections.k.l();
            }
            return f17481a.c(shareMediaContent, listG, z10);
        }
        if (shareContent instanceof ShareCameraEffectContent) {
            ShareCameraEffectContent shareCameraEffectContent = (ShareCameraEffectContent) shareContent;
            return f17481a.a(shareCameraEffectContent, h.m(shareCameraEffectContent, callId), z10);
        }
        if (!(shareContent instanceof ShareStoryContent)) {
            return null;
        }
        ShareStoryContent shareStoryContent = (ShareStoryContent) shareContent;
        return f17481a.e(shareStoryContent, h.f(shareStoryContent, callId), h.l(shareStoryContent, callId), z10);
    }

    private final Bundle h(ShareContent shareContent, boolean z10) {
        Bundle bundle = new Bundle();
        w0.t0(bundle, "LINK", shareContent.a());
        w0.s0(bundle, "PLACE", shareContent.d());
        w0.s0(bundle, "PAGE", shareContent.b());
        w0.s0(bundle, "REF", shareContent.e());
        w0.s0(bundle, "REF", shareContent.e());
        bundle.putBoolean("DATA_FAILURES_FATAL", z10);
        List listC = shareContent.c();
        if (listC != null && !listC.isEmpty()) {
            bundle.putStringArrayList("FRIENDS", new ArrayList<>(listC));
        }
        ShareHashtag shareHashtagF = shareContent.f();
        w0.s0(bundle, "HASHTAG", shareHashtagF != null ? shareHashtagF.a() : null);
        return bundle;
    }
}
