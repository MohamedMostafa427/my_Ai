package i2;

import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f13727a;

    public m(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f13727a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // i2.l
    public String[] a() {
        return this.f13727a.getSupportedFeatures();
    }

    @Override // i2.l
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) ba.a.a(DropDataContentProviderBoundaryInterface.class, this.f13727a.getDropDataProvider());
    }

    @Override // i2.l
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) ba.a.a(StaticsBoundaryInterface.class, this.f13727a.getStatics());
    }

    @Override // i2.l
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) ba.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f13727a.getWebkitToCompatConverter());
    }
}
