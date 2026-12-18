package i2;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebSettingsBoundaryInterface f13671a;

    public h(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f13671a = webSettingsBoundaryInterface;
    }

    public void a(int i10) {
        this.f13671a.setWebauthnSupport(i10);
    }
}
