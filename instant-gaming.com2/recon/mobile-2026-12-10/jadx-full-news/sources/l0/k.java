package l0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f15424a;

    k(Object obj) {
        this.f15424a = (LocaleList) obj;
    }

    @Override // l0.j
    public String a() {
        return this.f15424a.toLanguageTags();
    }

    @Override // l0.j
    public Object b() {
        return this.f15424a;
    }

    public boolean equals(Object obj) {
        return this.f15424a.equals(((j) obj).b());
    }

    @Override // l0.j
    public Locale get(int i10) {
        return this.f15424a.get(i10);
    }

    public int hashCode() {
        return this.f15424a.hashCode();
    }

    @Override // l0.j
    public boolean isEmpty() {
        return this.f15424a.isEmpty();
    }

    @Override // l0.j
    public int size() {
        return this.f15424a.size();
    }

    public String toString() {
        return this.f15424a.toString();
    }
}
