package com.google.android.gms.common.server.response;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
@ShowFirstParty
@KeepForSdk
public class FastParser<T extends FastJsonResponse> {
    private static final char[] zaf = {'u', 'l', 'l'};
    private static final char[] zag = {'r', 'u', 'e'};
    private static final char[] zah = {'r', 'u', 'e', '\"'};
    private static final char[] zai = {'a', 'l', 's', 'e'};
    private static final char[] zaj = {'a', 'l', 's', 'e', '\"'};
    private static final char[] zak = {'\n'};
    private static final zai zam = new zaa();
    private static final zai zan = new zab();
    private static final zai zao = new zac();
    private static final zai zap = new zad();
    private static final zai zaq = new zae();
    private static final zai zar = new zaf();
    private static final zai zas = new zag();
    private static final zai zat = new zah();
    private final char[] zaa = new char[1];
    private final char[] zab = new char[32];
    private final char[] zac = new char[1024];
    private final StringBuilder zad = new StringBuilder(32);
    private final StringBuilder zae = new StringBuilder(1024);
    private final Stack zal = new Stack();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    @ShowFirstParty
    @KeepForSdk
    public static class ParseException extends Exception {
        @KeepForSdk
        public ParseException(String str) {
            super(str);
        }

        @KeepForSdk
        public ParseException(String str, Throwable th) {
            super(str, th);
        }

        @KeepForSdk
        public ParseException(Throwable th) {
            super(th);
        }
    }

    private static final String zaA(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
        sb.setLength(0);
        bufferedReader.mark(cArr.length);
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            int i10 = bufferedReader.read(cArr);
            if (i10 == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            int i11 = 0;
            while (i11 < i10) {
                char c10 = cArr[i11];
                if (Character.isISOControl(c10) && (cArr2 == null || cArr2[0] != c10)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                int i12 = i11 + 1;
                if (c10 != '\"') {
                    if (c10 == '\\') {
                        z10 = !z10;
                        z11 = true;
                    }
                    i11 = i12;
                } else if (!z10) {
                    sb.append(cArr, 0, i11);
                    bufferedReader.reset();
                    bufferedReader.skip(i12);
                    return z11 ? JsonUtils.unescapeString(sb.toString()) : sb.toString();
                }
                z10 = false;
                i11 = i12;
            }
            sb.append(cArr, 0, i10);
            bufferedReader.mark(cArr.length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zai(BufferedReader bufferedReader, FastJsonResponse fastJsonResponse) throws ParseException, IOException {
        HashMap map;
        int i10 = 1;
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        String strZaj = zaj(bufferedReader);
        if (strZaj == null) {
            zaz(1);
            return false;
        }
        while (strZaj != null) {
            FastJsonResponse.Field<?, ?> field = fieldMappings.get(strZaj);
            if (field == null) {
                strZaj = zak(bufferedReader);
            } else {
                Stack stack = this.zal;
                stack.push(4);
                int i11 = field.zaa;
                char c10 = '}';
                switch (i11) {
                    case 0:
                        if (!field.zab) {
                            fastJsonResponse.zaa(field, zab(bufferedReader));
                        } else {
                            fastJsonResponse.zab(field, zam(bufferedReader, zam));
                        }
                        break;
                    case 1:
                        if (!field.zab) {
                            fastJsonResponse.zac(field, zad(bufferedReader));
                        } else {
                            fastJsonResponse.zad(field, zam(bufferedReader, zas));
                        }
                        break;
                    case 2:
                        if (!field.zab) {
                            fastJsonResponse.zae(field, zac(bufferedReader));
                        } else {
                            fastJsonResponse.zaf(field, zam(bufferedReader, zan));
                        }
                        break;
                    case 3:
                        if (!field.zab) {
                            fastJsonResponse.zag(field, zaf(bufferedReader));
                        } else {
                            fastJsonResponse.zah(field, zam(bufferedReader, zao));
                        }
                        break;
                    case 4:
                        if (!field.zab) {
                            fastJsonResponse.zai(field, zag(bufferedReader));
                        } else {
                            fastJsonResponse.zaj(field, zam(bufferedReader, zap));
                        }
                        break;
                    case 5:
                        if (!field.zab) {
                            fastJsonResponse.zak(field, zah(bufferedReader));
                        } else {
                            fastJsonResponse.zal(field, zam(bufferedReader, zat));
                        }
                        break;
                    case 6:
                        if (!field.zab) {
                            fastJsonResponse.zam(field, zar(bufferedReader, false));
                        } else {
                            fastJsonResponse.zan(field, zam(bufferedReader, zaq));
                        }
                        break;
                    case 7:
                        if (!field.zab) {
                            fastJsonResponse.zao(field, zaa(bufferedReader));
                        } else {
                            fastJsonResponse.zap(field, zam(bufferedReader, zar));
                        }
                        break;
                    case 8:
                        fastJsonResponse.zaq(field, Base64Utils.decode(zan(bufferedReader, this.zac, this.zae, zak)));
                        break;
                    case 9:
                        fastJsonResponse.zaq(field, Base64Utils.decodeUrlSafe(zan(bufferedReader, this.zac, this.zae, zak)));
                        break;
                    case 10:
                        char cZaw = zaw(bufferedReader);
                        if (cZaw == 'n') {
                            zay(bufferedReader, zaf);
                            map = null;
                        } else {
                            if (cZaw != '{') {
                                throw new ParseException("Expected start of a map object");
                            }
                            stack.push(1);
                            map = new HashMap();
                            while (true) {
                                char cZaw2 = zaw(bufferedReader);
                                if (cZaw2 == 0) {
                                    throw new ParseException("Unexpected EOF");
                                }
                                if (cZaw2 == '\"') {
                                    char[] cArr = this.zab;
                                    StringBuilder sb = this.zad;
                                    String strZaA = zaA(bufferedReader, cArr, sb, null);
                                    if (zaw(bufferedReader) != ':') {
                                        throw new ParseException("No map value found for key ".concat(String.valueOf(strZaA)));
                                    }
                                    if (zaw(bufferedReader) != '\"') {
                                        throw new ParseException("Expected String value for key ".concat(String.valueOf(strZaA)));
                                    }
                                    map.put(strZaA, zaA(bufferedReader, cArr, sb, null));
                                    char cZaw3 = zaw(bufferedReader);
                                    if (cZaw3 == ',') {
                                        i10 = 1;
                                        c10 = '}';
                                    } else {
                                        if (cZaw3 != '}') {
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(cZaw3).length() + 47);
                                            sb2.append("Unexpected character while parsing string map: ");
                                            sb2.append(cZaw3);
                                            throw new ParseException(sb2.toString());
                                        }
                                        zaz(1);
                                    }
                                } else if (cZaw2 == c10) {
                                    zaz(i10);
                                }
                            }
                        }
                        fastJsonResponse.zar(field, map);
                        break;
                    case 11:
                        if (field.zab) {
                            char cZaw4 = zaw(bufferedReader);
                            if (cZaw4 == 'n') {
                                zay(bufferedReader, zaf);
                                fastJsonResponse.addConcreteTypeArrayInternal(field, field.zae, null);
                            } else {
                                stack.push(5);
                                if (cZaw4 != '[') {
                                    throw new ParseException("Expected array start");
                                }
                                fastJsonResponse.addConcreteTypeArrayInternal(field, field.zae, zav(bufferedReader, field));
                            }
                        } else {
                            char cZaw5 = zaw(bufferedReader);
                            if (cZaw5 == 'n') {
                                zay(bufferedReader, zaf);
                                fastJsonResponse.addConcreteTypeInternal(field, field.zae, null);
                            } else {
                                stack.push(1);
                                if (cZaw5 != '{') {
                                    throw new ParseException("Expected start of object");
                                }
                                try {
                                    FastJsonResponse fastJsonResponseZaf = field.zaf();
                                    zai(bufferedReader, fastJsonResponseZaf);
                                    fastJsonResponse.addConcreteTypeInternal(field, field.zae, fastJsonResponseZaf);
                                } catch (IllegalAccessException e10) {
                                    throw new ParseException("Error instantiating inner object", e10);
                                } catch (InstantiationException e11) {
                                    throw new ParseException("Error instantiating inner object", e11);
                                }
                            }
                        }
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 19);
                        sb3.append("Invalid field type ");
                        sb3.append(i11);
                        throw new ParseException(sb3.toString());
                }
                zaz(4);
                zaz(2);
                char cZaw6 = zaw(bufferedReader);
                if (cZaw6 == ',') {
                    strZaj = zaj(bufferedReader);
                } else {
                    if (cZaw6 != '}') {
                        StringBuilder sb4 = new StringBuilder(String.valueOf(cZaw6).length() + 54);
                        sb4.append("Expected end of object or field separator, but found: ");
                        sb4.append(cZaw6);
                        throw new ParseException(sb4.toString());
                    }
                    strZaj = null;
                }
                i10 = 1;
            }
        }
        boolean z10 = i10;
        zaz(z10 ? 1 : 0);
        return z10;
    }

    private final String zaj(BufferedReader bufferedReader) throws ParseException, IOException {
        Stack stack = this.zal;
        stack.push(2);
        char cZaw = zaw(bufferedReader);
        if (cZaw == '\"') {
            stack.push(3);
            String strZaA = zaA(bufferedReader, this.zab, this.zad, null);
            zaz(3);
            if (zaw(bufferedReader) == ':') {
                return strZaA;
            }
            throw new ParseException("Expected key/value separator");
        }
        if (cZaw == ']') {
            zaz(2);
            zaz(1);
            zaz(5);
            return null;
        }
        if (cZaw == '}') {
            zaz(2);
            return null;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(cZaw).length() + 18);
        sb.append("Unexpected token: ");
        sb.append(cZaw);
        throw new ParseException(sb.toString());
    }

    private final String zak(BufferedReader bufferedReader) throws ParseException, IOException {
        bufferedReader.mark(1024);
        char cZaw = zaw(bufferedReader);
        int i10 = 1;
        if (cZaw == '\"') {
            char[] cArr = this.zaa;
            if (bufferedReader.read(cArr) == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            char c10 = cArr[0];
            boolean z10 = false;
            while (true) {
                if (c10 == '\"') {
                    if (!z10) {
                        break;
                    }
                    z10 = true;
                    c10 = '\"';
                }
                z10 = c10 == '\\' ? !z10 : false;
                if (bufferedReader.read(cArr) == -1) {
                    throw new ParseException("Unexpected EOF while parsing string");
                }
                c10 = cArr[0];
                if (Character.isISOControl(c10)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
            }
        } else {
            if (cZaw == ',') {
                throw new ParseException("Missing value");
            }
            if (cZaw == '[') {
                this.zal.push(5);
                bufferedReader.mark(32);
                if (zaw(bufferedReader) == ']') {
                    zaz(5);
                } else {
                    bufferedReader.reset();
                    boolean z11 = false;
                    boolean z12 = false;
                    while (i10 > 0) {
                        char cZaw2 = zaw(bufferedReader);
                        if (cZaw2 == 0) {
                            throw new ParseException("Unexpected EOF while parsing array");
                        }
                        if (Character.isISOControl(cZaw2)) {
                            throw new ParseException("Unexpected control character while reading array");
                        }
                        if (cZaw2 == '\"') {
                            if (!z12) {
                                z11 = !z11;
                            }
                            cZaw2 = '\"';
                        }
                        if (cZaw2 == '[') {
                            if (!z11) {
                                i10++;
                            }
                            cZaw2 = '[';
                        }
                        if (cZaw2 == ']' && !z11) {
                            i10--;
                        }
                        z12 = (cZaw2 == '\\' && z11) ? !z12 : false;
                    }
                    zaz(5);
                }
            } else if (cZaw != '{') {
                bufferedReader.reset();
                zax(bufferedReader, this.zac);
            } else {
                this.zal.push(1);
                bufferedReader.mark(32);
                char cZaw3 = zaw(bufferedReader);
                if (cZaw3 == '}') {
                    zaz(1);
                } else {
                    if (cZaw3 != '\"') {
                        StringBuilder sb = new StringBuilder(String.valueOf(cZaw3).length() + 17);
                        sb.append("Unexpected token ");
                        sb.append(cZaw3);
                        throw new ParseException(sb.toString());
                    }
                    bufferedReader.reset();
                    zaj(bufferedReader);
                    while (zak(bufferedReader) != null) {
                    }
                    zaz(1);
                }
            }
        }
        char cZaw4 = zaw(bufferedReader);
        if (cZaw4 == ',') {
            zaz(2);
            return zaj(bufferedReader);
        }
        if (cZaw4 == '}') {
            zaz(2);
            return null;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(cZaw4).length() + 17);
        sb2.append("Unexpected token ");
        sb2.append(cZaw4);
        throw new ParseException(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zal, reason: merged with bridge method [inline-methods] */
    public final String zaa(BufferedReader bufferedReader) {
        return zan(bufferedReader, this.zab, this.zad, null);
    }

    private final ArrayList zam(BufferedReader bufferedReader, zai zaiVar) throws ParseException, IOException {
        char cZaw = zaw(bufferedReader);
        if (cZaw == 'n') {
            zay(bufferedReader, zaf);
            return null;
        }
        if (cZaw != '[') {
            throw new ParseException("Expected start of array");
        }
        this.zal.push(5);
        ArrayList arrayList = new ArrayList();
        while (true) {
            bufferedReader.mark(1024);
            char cZaw2 = zaw(bufferedReader);
            if (cZaw2 == 0) {
                throw new ParseException("Unexpected EOF");
            }
            if (cZaw2 != ',') {
                if (cZaw2 == ']') {
                    zaz(5);
                    return arrayList;
                }
                bufferedReader.reset();
                arrayList.add(zaiVar.zaa(this, bufferedReader));
            }
        }
    }

    private final String zan(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
        char cZaw = zaw(bufferedReader);
        if (cZaw == '\"') {
            return zaA(bufferedReader, cArr, sb, cArr2);
        }
        if (cZaw != 'n') {
            throw new ParseException("Expected string");
        }
        zay(bufferedReader, zaf);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zao, reason: merged with bridge method [inline-methods] */
    public final int zab(BufferedReader bufferedReader) throws ParseException, IOException {
        int i10;
        int i11;
        char[] cArr = this.zac;
        int iZax = zax(bufferedReader, cArr);
        if (iZax == 0) {
            return 0;
        }
        if (iZax <= 0) {
            throw new ParseException("No number to parse");
        }
        char c10 = cArr[0];
        int i12 = c10 == '-' ? RecyclerView.UNDEFINED_DURATION : -2147483647;
        int i13 = c10 == '-' ? 1 : 0;
        if (i13 < iZax) {
            i11 = i13 + 1;
            int iDigit = Character.digit(cArr[i13], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            i10 = -iDigit;
        } else {
            i10 = 0;
            i11 = i13;
        }
        while (i11 < iZax) {
            int i14 = i11 + 1;
            int iDigit2 = Character.digit(cArr[i11], 10);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (i10 < -214748364) {
                throw new ParseException("Number too large");
            }
            int i15 = i10 * 10;
            if (i15 < i12 + iDigit2) {
                throw new ParseException("Number too large");
            }
            i10 = i15 - iDigit2;
            i11 = i14;
        }
        if (i13 == 0) {
            return -i10;
        }
        if (i11 > 1) {
            return i10;
        }
        throw new ParseException("No digits to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zap, reason: merged with bridge method [inline-methods] */
    public final long zac(BufferedReader bufferedReader) throws ParseException, IOException {
        long j10;
        int i10;
        char[] cArr = this.zac;
        int iZax = zax(bufferedReader, cArr);
        if (iZax == 0) {
            return 0L;
        }
        if (iZax <= 0) {
            throw new ParseException("No number to parse");
        }
        char c10 = cArr[0];
        long j11 = c10 == '-' ? Long.MIN_VALUE : -9223372036854775807L;
        int i11 = c10 == '-' ? 1 : 0;
        int i12 = 10;
        if (i11 < iZax) {
            i10 = i11 + 1;
            int iDigit = Character.digit(cArr[i11], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            j10 = -iDigit;
        } else {
            j10 = 0;
            i10 = i11;
        }
        while (i10 < iZax) {
            int i13 = i10 + 1;
            int iDigit2 = Character.digit(cArr[i10], i12);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (j10 < -922337203685477580L) {
                throw new ParseException("Number too large");
            }
            long j12 = j10 * 10;
            long j13 = j11;
            long j14 = iDigit2;
            if (j12 < j13 + j14) {
                throw new ParseException("Number too large");
            }
            j10 = j12 - j14;
            i10 = i13;
            j11 = j13;
            i12 = 10;
        }
        if (i11 == 0) {
            return -j10;
        }
        if (i10 > 1) {
            return j10;
        }
        throw new ParseException("No digits to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zaq, reason: merged with bridge method [inline-methods] */
    public final BigInteger zad(BufferedReader bufferedReader) throws ParseException, IOException {
        char[] cArr = this.zac;
        int iZax = zax(bufferedReader, cArr);
        if (iZax == 0) {
            return null;
        }
        return new BigInteger(new String(cArr, 0, iZax));
    }

    private final boolean zar(BufferedReader bufferedReader, boolean z10) throws ParseException, IOException {
        char cZaw = zaw(bufferedReader);
        if (cZaw == '\"') {
            if (z10) {
                throw new ParseException("No boolean value found in string");
            }
            return zar(bufferedReader, true);
        }
        if (cZaw == 'f') {
            zay(bufferedReader, z10 ? zaj : zai);
            return false;
        }
        if (cZaw == 'n') {
            zay(bufferedReader, zaf);
            return false;
        }
        if (cZaw == 't') {
            zay(bufferedReader, z10 ? zah : zag);
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(cZaw).length() + 18);
        sb.append("Unexpected token: ");
        sb.append(cZaw);
        throw new ParseException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zas, reason: merged with bridge method [inline-methods] */
    public final float zaf(BufferedReader bufferedReader) throws ParseException, IOException {
        char[] cArr = this.zac;
        int iZax = zax(bufferedReader, cArr);
        if (iZax == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(cArr, 0, iZax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zat, reason: merged with bridge method [inline-methods] */
    public final double zag(BufferedReader bufferedReader) throws ParseException, IOException {
        char[] cArr = this.zac;
        int iZax = zax(bufferedReader, cArr);
        if (iZax == 0) {
            return 0.0d;
        }
        return Double.parseDouble(new String(cArr, 0, iZax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zau, reason: merged with bridge method [inline-methods] */
    public final BigDecimal zah(BufferedReader bufferedReader) throws ParseException, IOException {
        char[] cArr = this.zac;
        int iZax = zax(bufferedReader, cArr);
        if (iZax == 0) {
            return null;
        }
        return new BigDecimal(new String(cArr, 0, iZax));
    }

    private final ArrayList zav(BufferedReader bufferedReader, FastJsonResponse.Field field) throws ParseException, IOException {
        ArrayList arrayList = new ArrayList();
        char cZaw = zaw(bufferedReader);
        if (cZaw == ']') {
            zaz(5);
            return arrayList;
        }
        if (cZaw == 'n') {
            zay(bufferedReader, zaf);
            zaz(5);
            return null;
        }
        if (cZaw != '{') {
            StringBuilder sb = new StringBuilder(String.valueOf(cZaw).length() + 18);
            sb.append("Unexpected token: ");
            sb.append(cZaw);
            throw new ParseException(sb.toString());
        }
        Stack stack = this.zal;
        stack.push(1);
        while (true) {
            try {
                FastJsonResponse fastJsonResponseZaf = field.zaf();
                if (!zai(bufferedReader, fastJsonResponseZaf)) {
                    return arrayList;
                }
                arrayList.add(fastJsonResponseZaf);
                char cZaw2 = zaw(bufferedReader);
                if (cZaw2 != ',') {
                    if (cZaw2 == ']') {
                        zaz(5);
                        return arrayList;
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(cZaw2).length() + 18);
                    sb2.append("Unexpected token: ");
                    sb2.append(cZaw2);
                    throw new ParseException(sb2.toString());
                }
                if (zaw(bufferedReader) != '{') {
                    throw new ParseException("Expected start of next object in array");
                }
                stack.push(1);
            } catch (IllegalAccessException e10) {
                throw new ParseException("Error instantiating inner object", e10);
            } catch (InstantiationException e11) {
                throw new ParseException("Error instantiating inner object", e11);
            }
        }
    }

    private final char zaw(BufferedReader bufferedReader) {
        char[] cArr = this.zaa;
        if (bufferedReader.read(cArr) != -1) {
            while (Character.isWhitespace(cArr[0])) {
                if (bufferedReader.read(cArr) == -1) {
                }
            }
            return cArr[0];
        }
        return (char) 0;
    }

    private final int zax(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i10;
        char cZaw = zaw(bufferedReader);
        if (cZaw == 0) {
            throw new ParseException("Unexpected EOF");
        }
        if (cZaw == ',') {
            throw new ParseException("Missing value");
        }
        if (cZaw == 'n') {
            zay(bufferedReader, zaf);
            return 0;
        }
        bufferedReader.mark(1024);
        if (cZaw == '\"') {
            i10 = 0;
            boolean z10 = false;
            while (i10 < 1024 && bufferedReader.read(cArr, i10, 1) != -1) {
                char c10 = cArr[i10];
                if (Character.isISOControl(c10)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                int i11 = i10 + 1;
                if (c10 != '\"') {
                    if (c10 == '\\') {
                        z10 = !z10;
                    }
                    i10 = i11;
                } else if (!z10) {
                    bufferedReader.reset();
                    bufferedReader.skip(i11);
                    return i10;
                }
                z10 = false;
                i10 = i11;
            }
        } else {
            cArr[0] = cZaw;
            i10 = 1;
            while (i10 < 1024 && bufferedReader.read(cArr, i10, 1) != -1) {
                char c11 = cArr[i10];
                if (c11 == '}' || c11 == ',' || Character.isWhitespace(c11) || cArr[i10] == ']') {
                    bufferedReader.reset();
                    bufferedReader.skip(i10 - 1);
                    cArr[i10] = 0;
                    return i10;
                }
                i10++;
            }
        }
        if (i10 == 1024) {
            throw new ParseException("Absurdly long value");
        }
        throw new ParseException("Unexpected EOF");
    }

    private final void zay(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i10 = 0;
        while (true) {
            int length = cArr.length;
            if (i10 >= length) {
                return;
            }
            char[] cArr2 = this.zab;
            int i11 = bufferedReader.read(cArr2, 0, length - i10);
            if (i11 == -1) {
                throw new ParseException("Unexpected EOF");
            }
            for (int i12 = 0; i12 < i11; i12++) {
                if (cArr[i12 + i10] != cArr2[i12]) {
                    throw new ParseException("Unexpected character");
                }
            }
            i10 += i11;
        }
    }

    private final void zaz(int i10) throws ParseException {
        Stack stack = this.zal;
        if (stack.isEmpty()) {
            StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 35);
            sb.append("Expected state ");
            sb.append(i10);
            sb.append(" but had empty stack");
            throw new ParseException(sb.toString());
        }
        int iIntValue = ((Integer) stack.pop()).intValue();
        if (iIntValue == i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 24 + String.valueOf(iIntValue).length());
        sb2.append("Expected state ");
        sb2.append(i10);
        sb2.append(" but had ");
        sb2.append(iIntValue);
        throw new ParseException(sb2.toString());
    }

    @KeepForSdk
    public void parse(InputStream inputStream, T t10) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                Stack stack = this.zal;
                stack.push(0);
                char cZaw = zaw(bufferedReader);
                if (cZaw == 0) {
                    throw new ParseException("No data to parse");
                }
                if (cZaw == '[') {
                    stack.push(5);
                    Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = t10.getFieldMappings();
                    if (fieldMappings.size() != 1) {
                        throw new ParseException("Object array response class must have a single Field");
                    }
                    FastJsonResponse.Field<?, ?> value = fieldMappings.entrySet().iterator().next().getValue();
                    t10.addConcreteTypeArrayInternal(value, value.zae, zav(bufferedReader, value));
                } else {
                    if (cZaw != '{') {
                        StringBuilder sb = new StringBuilder(String.valueOf(cZaw).length() + 18);
                        sb.append("Unexpected token: ");
                        sb.append(cZaw);
                        throw new ParseException(sb.toString());
                    }
                    stack.push(1);
                    zai(bufferedReader, t10);
                }
                zaz(0);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException e10) {
            throw new ParseException(e10);
        }
    }

    final /* synthetic */ boolean zae(BufferedReader bufferedReader, boolean z10) {
        return zar(bufferedReader, false);
    }
}
