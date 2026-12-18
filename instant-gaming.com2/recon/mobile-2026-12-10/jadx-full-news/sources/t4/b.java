package t4;

import android.os.Bundle;
import com.facebook.internal.w0;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17480a = new b();

    private b() {
    }

    private final Bundle a(ShareLinkContent shareLinkContent, boolean z10) {
        return d(shareLinkContent, z10);
    }

    private final Bundle b(SharePhotoContent sharePhotoContent, List list, boolean z10) {
        Bundle bundleD = d(sharePhotoContent, z10);
        bundleD.putStringArrayList("com.facebook.platform.extra.PHOTOS", new ArrayList<>(list));
        return bundleD;
    }

    public static final Bundle c(UUID callId, ShareContent shareContent, boolean z10) {
        k.f(callId, "callId");
        k.f(shareContent, "shareContent");
        if (shareContent instanceof ShareLinkContent) {
            return f17480a.a((ShareLinkContent) shareContent, z10);
        }
        if (!(shareContent instanceof SharePhotoContent)) {
            return null;
        }
        SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
        List listI = h.i(sharePhotoContent, callId);
        if (listI == null) {
            listI = kotlin.collections.k.l();
        }
        return f17480a.b(sharePhotoContent, listI, z10);
    }

    private final Bundle d(ShareContent shareContent, boolean z10) {
        Bundle bundle = new Bundle();
        w0.t0(bundle, "com.facebook.platform.extra.LINK", shareContent.a());
        w0.s0(bundle, "com.facebook.platform.extra.PLACE", shareContent.d());
        w0.s0(bundle, "com.facebook.platform.extra.REF", shareContent.e());
        bundle.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", z10);
        List listC = shareContent.c();
        if (listC != null && !listC.isEmpty()) {
            bundle.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList<>(listC));
        }
        return bundle;
    }
}
