package i2;

import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f13710a;

    public m(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f13710a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // i2.l
    public String[] a() {
        return this.f13710a.getSupportedFeatures();
    }

    @Override // i2.l
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) ba.a.a(DropDataContentProviderBoundaryInterface.class, this.f13710a.getDropDataProvider());
    }

    @Override // i2.l
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) ba.a.a(StaticsBoundaryInterface.class, this.f13710a.getStatics());
    }

    @Override // i2.l
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) ba.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f13710a.getWebkitToCompatConverter());
    }
}
