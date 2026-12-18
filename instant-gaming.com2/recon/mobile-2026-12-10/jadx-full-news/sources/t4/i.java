package t4;

import android.os.Bundle;
import com.facebook.internal.w0;
import com.facebook.share.internal.ShareFeedContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f17493a = new i();

    private i() {
    }

    public static final Bundle a(ShareLinkContent shareLinkContent) {
        k.f(shareLinkContent, "shareLinkContent");
        Bundle bundleC = c(shareLinkContent);
        w0.t0(bundleC, "href", shareLinkContent.a());
        w0.s0(bundleC, "quote", shareLinkContent.h());
        return bundleC;
    }

    public static final Bundle b(SharePhotoContent sharePhotoContent) {
        k.f(sharePhotoContent, "sharePhotoContent");
        Bundle bundleC = c(sharePhotoContent);
        List listH = sharePhotoContent.h();
        if (listH == null) {
            listH = kotlin.collections.k.l();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.k.w(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((SharePhoto) it.next()).e()));
        }
        bundleC.putStringArray("media", (String[]) arrayList.toArray(new String[0]));
        return bundleC;
    }

    public static final Bundle c(ShareContent shareContent) {
        k.f(shareContent, "shareContent");
        Bundle bundle = new Bundle();
        ShareHashtag shareHashtagF = shareContent.f();
        w0.s0(bundle, "hashtag", shareHashtagF != null ? shareHashtagF.a() : null);
        return bundle;
    }

    public static final Bundle d(ShareFeedContent shareFeedContent) {
        k.f(shareFeedContent, "shareFeedContent");
        Bundle bundle = new Bundle();
        w0.s0(bundle, "to", shareFeedContent.n());
        w0.s0(bundle, "link", shareFeedContent.h());
        w0.s0(bundle, "picture", shareFeedContent.m());
        w0.s0(bundle, "source", shareFeedContent.l());
        w0.s0(bundle, AppMeasurementSdk.ConditionalUserProperty.NAME, shareFeedContent.k());
        w0.s0(bundle, "caption", shareFeedContent.i());
        w0.s0(bundle, "description", shareFeedContent.j());
        return bundle;
    }

    public static final Bundle e(ShareLinkContent shareLinkContent) {
        k.f(shareLinkContent, "shareLinkContent");
        Bundle bundle = new Bundle();
        w0.s0(bundle, "link", w0.Q(shareLinkContent.a()));
        w0.s0(bundle, "quote", shareLinkContent.h());
        ShareHashtag shareHashtagF = shareLinkContent.f();
        w0.s0(bundle, "hashtag", shareHashtagF != null ? shareHashtagF.a() : null);
        return bundle;
    }
}
