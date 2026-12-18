package androidx.room.support;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements a2.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f4787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Callable f4788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a2.d.c f4789d;

    public k(String str, File file, Callable callable, a2.d.c delegate) {
        kotlin.jvm.internal.k.f(delegate, "delegate");
        this.f4786a = str;
        this.f4787b = file;
        this.f4788c = callable;
        this.f4789d = delegate;
    }

    @Override // a2.d.c
    public a2.d a(a2.d.b configuration) {
        kotlin.jvm.internal.k.f(configuration, "configuration");
        return new j(configuration.f111a, this.f4786a, this.f4787b, this.f4788c, configuration.f113c.f109a, this.f4789d.a(configuration));
    }
}
