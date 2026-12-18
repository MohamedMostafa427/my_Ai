package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class r implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f3273a;

    public r(Iterator it) {
        this.f3273a = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f3273a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f3273a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f3273a.remove();
    }
}
