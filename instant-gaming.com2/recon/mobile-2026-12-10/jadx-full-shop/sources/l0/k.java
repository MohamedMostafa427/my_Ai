package l0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f15440a;

    k(Object obj) {
        this.f15440a = (LocaleList) obj;
    }

    @Override // l0.j
    public String a() {
        return this.f15440a.toLanguageTags();
    }

    @Override // l0.j
    public Object b() {
        return this.f15440a;
    }

    public boolean equals(Object obj) {
        return this.f15440a.equals(((j) obj).b());
    }

    @Override // l0.j
    public Locale get(int i10) {
        return this.f15440a.get(i10);
    }

    public int hashCode() {
        return this.f15440a.hashCode();
    }

    @Override // l0.j
    public boolean isEmpty() {
        return this.f15440a.isEmpty();
    }

    @Override // l0.j
    public int size() {
        return this.f15440a.size();
    }

    public String toString() {
        return this.f15440a.toString();
    }
}
