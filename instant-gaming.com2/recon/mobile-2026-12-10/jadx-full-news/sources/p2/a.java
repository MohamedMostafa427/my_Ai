package p2;

import androidx.work.t;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import n2.b0;
import n2.m0;
import n2.r;
import n2.s;
import n2.s1;
import n2.u1;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16560a;

    static {
        String strI = t.i("DiagnosticsWrkr");
        k.e(strI, "tagWithPrefix(...)");
        f16560a = strI;
    }

    private static final String c(m0 m0Var, String str, Integer num, String str2) {
        return '\n' + m0Var.f15707a + "\t " + m0Var.f15709c + "\t " + num + "\t " + m0Var.f15708b.name() + "\t " + str + "\t " + str2 + '\t';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(b0 b0Var, u1 u1Var, s sVar, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            r rVarC = sVar.c(s1.a(m0Var));
            sb.append(c(m0Var, kotlin.collections.k.U(b0Var.b(m0Var.f15707a), ",", null, null, 0, null, null, 62, null), rVarC != null ? Integer.valueOf(rVarC.f15775c) : null, kotlin.collections.k.U(u1Var.b(m0Var.f15707a), ",", null, null, 0, null, null, 62, null)));
        }
        return sb.toString();
    }
}
