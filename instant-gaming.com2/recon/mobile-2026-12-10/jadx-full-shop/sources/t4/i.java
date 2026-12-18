package t4;

import android.os.Bundle;
import com.facebook.internal.y0;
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
import kotlin.collections.k;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f17508a = new i();

    private i() {
    }

    public static final Bundle a(ShareLinkContent shareLinkContent) {
        j.f(shareLinkContent, "shareLinkContent");
        Bundle bundleC = c(shareLinkContent);
        y0.t0(bundleC, "href", shareLinkContent.a());
        y0.s0(bundleC, "quote", shareLinkContent.h());
        return bundleC;
    }

    public static final Bundle b(SharePhotoContent sharePhotoContent) {
        j.f(sharePhotoContent, "sharePhotoContent");
        Bundle bundleC = c(sharePhotoContent);
        List listH = sharePhotoContent.h();
        ArrayList arrayList = new ArrayList(k.w(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((SharePhoto) it.next()).e()));
        }
        bundleC.putStringArray("media", (String[]) arrayList.toArray(new String[0]));
        return bundleC;
    }

    public static final Bundle c(ShareContent shareContent) {
        j.f(shareContent, "shareContent");
        Bundle bundle = new Bundle();
        ShareHashtag shareHashtagF = shareContent.f();
        y0.s0(bundle, "hashtag", shareHashtagF != null ? shareHashtagF.a() : null);
        return bundle;
    }

    public static final Bundle d(ShareFeedContent shareFeedContent) {
        j.f(shareFeedContent, "shareFeedContent");
        Bundle bundle = new Bundle();
        y0.s0(bundle, "to", shareFeedContent.n());
        y0.s0(bundle, "link", shareFeedContent.h());
        y0.s0(bundle, "picture", shareFeedContent.m());
        y0.s0(bundle, "source", shareFeedContent.l());
        y0.s0(bundle, AppMeasurementSdk.ConditionalUserProperty.NAME, shareFeedContent.k());
        y0.s0(bundle, "caption", shareFeedContent.i());
        y0.s0(bundle, "description", shareFeedContent.j());
        return bundle;
    }

    public static final Bundle e(ShareLinkContent shareLinkContent) {
        j.f(shareLinkContent, "shareLinkContent");
        Bundle bundle = new Bundle();
        y0.s0(bundle, "link", y0.Q(shareLinkContent.a()));
        y0.s0(bundle, "quote", shareLinkContent.h());
        ShareHashtag shareHashtagF = shareLinkContent.f();
        y0.s0(bundle, "hashtag", shareHashtagF != null ? shareHashtagF.a() : null);
        return bundle;
    }
}
