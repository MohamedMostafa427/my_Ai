package com.google.common.base;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.google.common.base.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static abstract class AbstractC0135a extends a {
        AbstractC0135a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class b extends AbstractC0135a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f11268a;

        b(char c10) {
            this.f11268a = c10;
        }

        @Override // com.google.common.base.a
        public boolean d(char c10) {
            return c10 == this.f11268a;
        }

        public String toString() {
            String strF = a.f(this.f11268a);
            StringBuilder sb = new StringBuilder(String.valueOf(strF).length() + 18);
            sb.append("CharMatcher.is('");
            sb.append(strF);
            sb.append("')");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static abstract class c extends AbstractC0135a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11269a;

        c(String str) {
            this.f11269a = (String) j.j(str);
        }

        public final String toString() {
            return this.f11269a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f11270b = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.a
        public int b(CharSequence charSequence, int i10) {
            j.m(i10, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.a
        public boolean d(char c10) {
            return false;
        }
    }

    protected a() {
    }

    public static a c(char c10) {
        return new b(c10);
    }

    public static a e() {
        return d.f11270b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public int b(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        j.m(i10, length);
        while (i10 < length) {
            if (d(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean d(char c10);
}
