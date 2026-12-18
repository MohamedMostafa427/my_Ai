package androidx.room;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface Transactor extends o {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public enum SQLiteTransactionType {
        DEFERRED,
        IMMEDIATE,
        EXCLUSIVE;


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ f8.a f4566i = kotlin.enums.a.a(a());
    }

    Object b(SQLiteTransactionType sQLiteTransactionType, m8.p pVar, e8.c cVar);

    Object c(e8.c cVar);
}
