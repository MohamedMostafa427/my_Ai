package i2;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WebSettingsBoundaryInterface f13654a;

    public h(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f13654a = webSettingsBoundaryInterface;
    }

    public void a(int i10) {
        this.f13654a.setWebauthnSupport(i10);
    }
}
