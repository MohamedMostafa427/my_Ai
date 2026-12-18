package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LockFreeLinkedListNode f15254a;

    public b(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.f15254a = lockFreeLinkedListNode;
    }

    public String toString() {
        return "Removed[" + this.f15254a + ']';
    }
}
