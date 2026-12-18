package androidx.room.driver;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2.d f4692a;

    public c(a2.d openHelper) {
        k.f(openHelper, "openHelper");
        this.f4692a = openHelper;
    }

    public final a2.d b() {
        return this.f4692a;
    }

    @Override // z1.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a(String fileName) {
        k.f(fileName, "fileName");
        return new a(this.f4692a.T());
    }
}
