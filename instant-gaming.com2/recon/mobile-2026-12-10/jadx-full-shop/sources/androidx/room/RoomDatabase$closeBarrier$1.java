package androidx.room;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class RoomDatabase$closeBarrier$1 extends FunctionReferenceImpl implements m8.a {
    RoomDatabase$closeBarrier$1(Object obj) {
        super(0, obj, RoomDatabase.class, "onClosed", "onClosed()V", 0);
    }

    public final void d() {
        ((RoomDatabase) this.receiver).M();
    }

    @Override // m8.a
    public /* bridge */ /* synthetic */ Object invoke() {
        d();
        return z7.m.f18844a;
    }
}
