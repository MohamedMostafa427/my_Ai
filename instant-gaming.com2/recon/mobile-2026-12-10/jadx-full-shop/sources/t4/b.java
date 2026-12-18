package t4;

import android.os.Bundle;
import com.facebook.internal.y0;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17495a = new b();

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
        j.f(callId, "callId");
        j.f(shareContent, "shareContent");
        if (shareContent instanceof ShareLinkContent) {
            return f17495a.a((ShareLinkContent) shareContent, z10);
        }
        if (!(shareContent instanceof SharePhotoContent)) {
            return null;
        }
        SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
        List listI = h.i(sharePhotoContent, callId);
        if (listI == null) {
            listI = k.l();
        }
        return f17495a.b(sharePhotoContent, listI, z10);
    }

    private final Bundle d(ShareContent shareContent, boolean z10) {
        Bundle bundle = new Bundle();
        y0.t0(bundle, "com.facebook.platform.extra.LINK", shareContent.a());
        y0.s0(bundle, "com.facebook.platform.extra.PLACE", shareContent.d());
        y0.s0(bundle, "com.facebook.platform.extra.REF", shareContent.e());
        bundle.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", z10);
        List listC = shareContent.c();
        if (listC != null && !listC.isEmpty()) {
            bundle.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList<>(listC));
        }
        return bundle;
    }
}
