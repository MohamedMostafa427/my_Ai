package a5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f293c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f295b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f296a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f297b = new ArrayList();

        a() {
        }

        public c a() {
            return new c(this.f296a, Collections.unmodifiableList(this.f297b));
        }

        public a b(List list) {
            this.f297b = list;
            return this;
        }

        public a c(String str) {
            this.f296a = str;
            return this;
        }
    }

    c(String str, List list) {
        this.f294a = str;
        this.f295b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f295b;
    }

    public String b() {
        return this.f294a;
    }
}
