package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
class r implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f3278a;

    public r(Iterator it) {
        this.f3278a = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f3278a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f3278a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f3278a.remove();
    }
}
