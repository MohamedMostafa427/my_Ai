package a5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f288c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f290b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f291a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f292b = new ArrayList();

        a() {
        }

        public c a() {
            return new c(this.f291a, Collections.unmodifiableList(this.f292b));
        }

        public a b(List list) {
            this.f292b = list;
            return this;
        }

        public a c(String str) {
            this.f291a = str;
            return this;
        }
    }

    c(String str, List list) {
        this.f289a = str;
        this.f290b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f290b;
    }

    public String b() {
        return this.f289a;
    }
}
