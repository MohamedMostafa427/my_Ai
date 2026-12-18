package androidx.room.support;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements a2.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f4782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Callable f4783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a2.d.c f4784d;

    public k(String str, File file, Callable callable, a2.d.c delegate) {
        kotlin.jvm.internal.j.f(delegate, "delegate");
        this.f4781a = str;
        this.f4782b = file;
        this.f4783c = callable;
        this.f4784d = delegate;
    }

    @Override // a2.d.c
    public a2.d a(a2.d.b configuration) {
        kotlin.jvm.internal.j.f(configuration, "configuration");
        return new j(configuration.f107a, this.f4781a, this.f4782b, this.f4783c, configuration.f109c.f105a, this.f4784d.a(configuration));
    }
}
