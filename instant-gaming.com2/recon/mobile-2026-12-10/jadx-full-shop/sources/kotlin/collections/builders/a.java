package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends b8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MapBuilder f14981a;

    public a(MapBuilder backing) {
        j.f(backing, "backing");
        this.f14981a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        j.f(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // a8.e
    public int c() {
        return this.f14981a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f14981a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        j.f(elements, "elements");
        return this.f14981a.o(elements);
    }

    @Override // b8.a
    public boolean g(Map.Entry element) {
        j.f(element, "element");
        return this.f14981a.p(element);
    }

    @Override // b8.a
    public boolean h(Map.Entry element) {
        j.f(element, "element");
        return this.f14981a.K(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry element) {
        j.f(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f14981a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f14981a.t();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        j.f(elements, "elements");
        this.f14981a.m();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        j.f(elements, "elements");
        this.f14981a.m();
        return super.retainAll(elements);
    }
}
