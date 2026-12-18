package z1;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface d extends AutoCloseable {
    boolean A0();

    default boolean I(int i10) {
        return getLong(i10) != 0;
    }

    void L(int i10, String str);

    String b0(int i10);

    @Override // java.lang.AutoCloseable
    void close();

    void g(int i10, double d10);

    byte[] getBlob(int i10);

    int getColumnCount();

    String getColumnName(int i10);

    long getLong(int i10);

    boolean isNull(int i10);

    void j(int i10, long j10);

    void l(int i10, byte[] bArr);

    void m(int i10);

    void reset();
}
