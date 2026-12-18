package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.j;
import androidx.constraintlayout.core.widgets.analyzer.l;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {
    public static float U0 = 0.5f;
    int A0;
    int B0;
    boolean C0;
    boolean D0;
    boolean E0;
    public boolean F;
    boolean F0;
    public boolean G;
    boolean G0;
    boolean H0;
    boolean I0;
    int J0;
    int K0;
    boolean L0;
    private boolean M;
    boolean M0;
    public float[] N0;
    protected ConstraintWidget[] O0;
    protected ConstraintWidget[] P0;
    ConstraintWidget Q0;
    ConstraintWidget R0;
    public int S0;
    public int T0;
    public ConstraintAnchor X;
    public ConstraintAnchor[] Y;
    protected ArrayList Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean[] f1560a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public DimensionBehaviour[] f1562b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f1563c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ConstraintWidget f1564c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f1565d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    int f1566d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    int f1568e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f1570f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected int f1572g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected int f1574h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected int f1576i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    int f1578j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    int f1580k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected int f1582l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected int f1584m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f1586n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f1587o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    protected int f1588o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f1590p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    float f1592q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    float f1594r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Object f1596s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f1598t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f1600u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f1602v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private String f1604w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private String f1606x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    int f1608y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    int f1610z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1559a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WidgetRun[] f1561b = new WidgetRun[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f1567e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f1569f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f1571g = {true, true};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f1573h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1575i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1577j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1579k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1581l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1583m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x.a f1585n = new x.a(this);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1589p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1591q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1593r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1595s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1597t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1599u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1601v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1603w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1605x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f1607y = new int[2];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1609z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    int H = -1;
    float I = 1.0f;
    private int[] J = {Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER};
    public float K = Float.NaN;
    private boolean L = false;
    private boolean N = false;
    private int O = 0;
    private int P = 0;
    public ConstraintAnchor Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
    public ConstraintAnchor R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
    public ConstraintAnchor S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
    public ConstraintAnchor T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
    public ConstraintAnchor U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
    ConstraintAnchor V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
    ConstraintAnchor W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1616a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f1616a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1616a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1616a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1616a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1616a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1616a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1616a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1616a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1616a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.X = constraintAnchor;
        this.Y = new ConstraintAnchor[]{this.Q, this.S, this.R, this.T, this.U, constraintAnchor};
        this.Z = new ArrayList();
        this.f1560a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f1562b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f1564c0 = null;
        this.f1566d0 = 0;
        this.f1568e0 = 0;
        this.f1570f0 = 0.0f;
        this.f1572g0 = -1;
        this.f1574h0 = 0;
        this.f1576i0 = 0;
        this.f1578j0 = 0;
        this.f1580k0 = 0;
        this.f1582l0 = 0;
        this.f1584m0 = 0;
        this.f1586n0 = 0;
        float f10 = U0;
        this.f1592q0 = f10;
        this.f1594r0 = f10;
        this.f1598t0 = 0;
        this.f1600u0 = 0;
        this.f1602v0 = false;
        this.f1604w0 = null;
        this.f1606x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new ConstraintWidget[]{null, null};
        this.P0 = new ConstraintWidget[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
    }

    private void A0(StringBuilder sb, String str, float f10, float f11) {
        if (f10 == f11) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f10);
        sb.append(",\n");
    }

    private void B0(StringBuilder sb, String str, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i10);
        sb.append(",\n");
    }

    private void C0(StringBuilder sb, String str, String str2, String str3) {
        if (str3.equals(str2)) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(str2);
        sb.append(",\n");
    }

    private void D0(StringBuilder sb, String str, float f10, int i10) {
        if (f10 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f10);
        sb.append(",");
        sb.append(i10);
        sb.append("");
        sb.append("],\n");
    }

    private void R(StringBuilder sb, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, DimensionBehaviour dimensionBehaviour, float f11) {
        sb.append(str);
        sb.append(" :  {\n");
        C0(sb, "      behavior", dimensionBehaviour.toString(), DimensionBehaviour.FIXED.toString());
        B0(sb, "      size", i10, 0);
        B0(sb, "      min", i11, 0);
        B0(sb, "      max", i12, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        B0(sb, "      matchMin", i14, 0);
        B0(sb, "      matchDef", i15, 0);
        A0(sb, "      matchPercent", f10, 1.0f);
        sb.append("    },\n");
    }

    private void S(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f1545f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.f1545f);
        sb.append("'");
        if (constraintAnchor.f1547h != Integer.MIN_VALUE || constraintAnchor.f1546g != 0) {
            sb.append(",");
            sb.append(constraintAnchor.f1546g);
            if (constraintAnchor.f1547h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(constraintAnchor.f1547h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    private void d() {
        this.Z.add(this.Q);
        this.Z.add(this.R);
        this.Z.add(this.S);
        this.Z.add(this.T);
        this.Z.add(this.V);
        this.Z.add(this.W);
        this.Z.add(this.X);
        this.Z.add(this.U);
    }

    private boolean h0(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i11 = i10 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.Y;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i11];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1545f;
        return (constraintAnchor4 == null || constraintAnchor4.f1545f == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i11 + 1]).f1545f) == null || constraintAnchor2.f1545f != constraintAnchor) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:362:0x0582  */
    private void i(androidx.constraintlayout.core.d dVar, boolean z10, boolean z11, boolean z12, boolean z13, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z14, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, int i16, int i17, float f11, boolean z20) {
        boolean z21;
        int iMin;
        int i18;
        SolverVariable solverVariable3;
        boolean z22;
        boolean z23;
        int i19;
        int i20;
        SolverVariable solverVariableQ;
        SolverVariable solverVariableQ2;
        int i21;
        char c10;
        char c11;
        ConstraintAnchor constraintAnchor3;
        boolean z24;
        SolverVariable solverVariable4;
        boolean z25;
        boolean z26;
        int i22;
        int i23;
        boolean z27;
        boolean z28;
        SolverVariable solverVariable5;
        ConstraintWidget constraintWidget;
        int i24;
        boolean z29;
        int iMin2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        ConstraintWidget constraintWidget2;
        int i32;
        ConstraintWidget constraintWidget3;
        dVar = dVar;
        SolverVariable solverVariableQ3 = dVar.q(constraintAnchor);
        SolverVariable solverVariableQ4 = dVar.q(constraintAnchor2);
        SolverVariable solverVariableQ5 = dVar.q(constraintAnchor.j());
        SolverVariable solverVariableQ6 = dVar.q(constraintAnchor2.j());
        androidx.constraintlayout.core.d.x();
        boolean zO = constraintAnchor.o();
        boolean zO2 = constraintAnchor2.o();
        boolean zO3 = this.X.o();
        int i33 = zO2 ? (zO ? 1 : 0) + 1 : zO ? 1 : 0;
        if (zO3) {
            i33++;
        }
        int i34 = z15 ? 3 : i14;
        SolverVariable solverVariable6 = solverVariableQ6;
        int iOrdinal = dimensionBehaviour.ordinal();
        boolean z30 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i34 == 4) ? false : true;
        int i35 = this.f1581l;
        if (i35 != -1 && z10) {
            this.f1581l = -1;
            i11 = i35;
            z30 = false;
        }
        int i36 = this.f1583m;
        if (i36 == -1 || z10) {
            i36 = i11;
        } else {
            this.f1583m = -1;
            z30 = false;
        }
        int i37 = i36;
        if (this.f1600u0 == 8) {
            iMin = 0;
            z21 = false;
        } else {
            z21 = z30;
            iMin = i37;
        }
        if (z20) {
            if (!zO && !zO2 && !zO3) {
                dVar.f(solverVariableQ3, i10);
            } else if (zO && !zO2) {
                i18 = 8;
                dVar.e(solverVariableQ3, solverVariableQ5, constraintAnchor.f(), 8);
            }
            i18 = 8;
        } else {
            i18 = 8;
        }
        if (z21 == 0) {
            if (z14) {
                dVar.e(solverVariableQ4, solverVariableQ3, 0, 3);
                if (i12 > 0) {
                    dVar.h(solverVariableQ4, solverVariableQ3, i12, 8);
                }
                if (i13 < Integer.MAX_VALUE) {
                    dVar.j(solverVariableQ4, solverVariableQ3, i13, 8);
                }
            } else {
                dVar.e(solverVariableQ4, solverVariableQ3, iMin, i18);
            }
            i20 = i17;
            solverVariable3 = solverVariableQ4;
            i33 = i33 == true ? 1 : 0;
            solverVariable6 = solverVariable6;
            z22 = z21;
            z23 = z13;
            i19 = i16;
        } else if (i33 == 2 || z15 || !(i34 == 1 || i34 == 0)) {
            int i38 = i16 == -2 ? iMin : i16;
            int i39 = i17 == -2 ? iMin : i17;
            if (iMin > 0 && i34 != 1) {
                iMin = 0;
            }
            if (i38 > 0) {
                dVar.h(solverVariableQ4, solverVariableQ3, i38, 8);
                iMin = Math.max(iMin, i38);
            }
            if (i39 > 0) {
                if (!z11 || i34 != 1) {
                    dVar.j(solverVariableQ4, solverVariableQ3, i39, 8);
                }
                iMin = Math.min(iMin, i39);
            }
            if (i34 == 1) {
                if (z11) {
                    dVar.e(solverVariableQ4, solverVariableQ3, iMin, 8);
                } else if (z17) {
                    dVar.e(solverVariableQ4, solverVariableQ3, iMin, 5);
                    dVar.j(solverVariableQ4, solverVariableQ3, iMin, 8);
                } else {
                    dVar.e(solverVariableQ4, solverVariableQ3, iMin, 5);
                    dVar.j(solverVariableQ4, solverVariableQ3, iMin, 8);
                }
                solverVariable3 = solverVariableQ4;
                solverVariable6 = solverVariable6;
                z22 = z21;
                z23 = z13;
                i19 = i38;
                i20 = i39;
                i33 = i33 == true ? 1 : 0;
            } else {
                if (i34 == 2) {
                    ConstraintAnchor.Type typeK = constraintAnchor.k();
                    ConstraintAnchor.Type type = ConstraintAnchor.Type.TOP;
                    if (typeK == type || constraintAnchor.k() == ConstraintAnchor.Type.BOTTOM) {
                        solverVariableQ = dVar.q(this.f1564c0.q(type));
                        solverVariableQ2 = dVar.q(this.f1564c0.q(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableQ = dVar.q(this.f1564c0.q(ConstraintAnchor.Type.LEFT));
                        solverVariableQ2 = dVar.q(this.f1564c0.q(ConstraintAnchor.Type.RIGHT));
                    }
                    SolverVariable solverVariable7 = solverVariableQ2;
                    solverVariable3 = solverVariableQ4;
                    dVar.d(dVar.r().k(solverVariable3, solverVariableQ3, solverVariable7, solverVariableQ, f11));
                    if (z11) {
                        z21 = false;
                    }
                    z23 = z13;
                    z22 = z21;
                } else {
                    solverVariable3 = solverVariableQ4;
                    z22 = z21;
                    z23 = true;
                }
                i19 = i38;
                i20 = i39;
            }
        } else {
            int iMax = Math.max(i16, iMin);
            if (i17 > 0) {
                iMax = Math.min(i17, iMax);
            }
            dVar.e(solverVariableQ4, solverVariableQ3, iMax, 8);
            i19 = i16;
            i20 = i17;
            solverVariable3 = solverVariableQ4;
            i33 = i33 == true ? 1 : 0;
            solverVariable6 = solverVariable6;
            z22 = false;
            z23 = z13;
        }
        if (!z20) {
            i21 = 8;
            c10 = 1;
            c11 = 2;
        } else {
            if (!z17) {
                if (!zO && !zO2 && !zO3) {
                    i26 = 5;
                    z29 = z11;
                    i32 = i26;
                } else if (!zO || zO2) {
                    if (zO || !zO2) {
                        if (zO && zO2) {
                            ConstraintWidget constraintWidget4 = constraintAnchor.f1545f.f1543d;
                            ConstraintWidget constraintWidget5 = constraintAnchor2.f1545f.f1543d;
                            ConstraintWidget constraintWidgetM = M();
                            int i40 = 6;
                            if (!z22) {
                                z24 = true;
                                if (solverVariableQ5.f1450k && solverVariable6.f1450k) {
                                    SolverVariable solverVariable8 = solverVariable6;
                                    dVar.c(solverVariableQ3, solverVariableQ5, constraintAnchor.f(), f10, solverVariable8, solverVariable3, constraintAnchor2.f(), 8);
                                    if (z11 && z23) {
                                        int iF = constraintAnchor2.f1545f != null ? constraintAnchor2.f() : 0;
                                        if (solverVariable8 != solverVariable2) {
                                            dVar.h(solverVariable2, solverVariable3, iF, 5);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                SolverVariable solverVariable9 = solverVariable6;
                                solverVariableQ3 = solverVariableQ3;
                                solverVariable4 = solverVariable9;
                                dVar = dVar;
                                solverVariableQ5 = solverVariableQ5;
                                z25 = true;
                                z26 = true;
                                i40 = 6;
                                i22 = 5;
                                i23 = 4;
                                z27 = false;
                            } else if (i34 == 0) {
                                if (i20 != 0 || i19 != 0) {
                                    i30 = 5;
                                    i31 = 5;
                                    z26 = true;
                                    z27 = false;
                                    z25 = true;
                                } else if (solverVariableQ5.f1450k && solverVariable6.f1450k) {
                                    dVar.e(solverVariableQ3, solverVariableQ5, constraintAnchor.f(), 8);
                                    dVar.e(solverVariable3, solverVariable6, -constraintAnchor2.f(), 8);
                                    return;
                                } else {
                                    i30 = 8;
                                    i31 = 8;
                                    z26 = false;
                                    z27 = true;
                                    z25 = false;
                                }
                                if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) || (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.a)) {
                                    solverVariable4 = solverVariable6;
                                    z24 = true;
                                    i23 = 4;
                                } else {
                                    solverVariable4 = solverVariable6;
                                    i23 = i31;
                                    z24 = true;
                                }
                                i22 = i30;
                                solverVariableQ5 = solverVariableQ5;
                                i40 = 6;
                            } else {
                                if (i34 == 2) {
                                    if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) || (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.a)) {
                                        solverVariable4 = solverVariable6;
                                        z24 = true;
                                        i23 = 4;
                                    } else {
                                        solverVariable4 = solverVariable6;
                                        z24 = true;
                                        i23 = 5;
                                    }
                                    i22 = 5;
                                } else if (i34 == 1) {
                                    SolverVariable solverVariable10 = solverVariable6;
                                    solverVariableQ3 = solverVariableQ3;
                                    solverVariable4 = solverVariable10;
                                    solverVariableQ5 = solverVariableQ5;
                                    i40 = 6;
                                    z24 = true;
                                    i23 = 4;
                                    i22 = 8;
                                } else if (i34 != 3) {
                                    z24 = true;
                                    SolverVariable solverVariable11 = solverVariable6;
                                    solverVariableQ3 = solverVariableQ3;
                                    solverVariable4 = solverVariable11;
                                    dVar = dVar;
                                    solverVariableQ5 = solverVariableQ5;
                                    i40 = 6;
                                    i23 = 4;
                                    i22 = 5;
                                    z25 = false;
                                    z26 = false;
                                    z27 = false;
                                } else if (this.H == -1) {
                                    if (z18) {
                                        SolverVariable solverVariable12 = solverVariable6;
                                        solverVariableQ3 = solverVariableQ3;
                                        solverVariable4 = solverVariable12;
                                        dVar = dVar;
                                        solverVariableQ5 = solverVariableQ5;
                                        z24 = true;
                                        i40 = z11 ? 5 : 4;
                                    } else {
                                        SolverVariable solverVariable13 = solverVariable6;
                                        solverVariableQ3 = solverVariableQ3;
                                        solverVariable4 = solverVariable13;
                                        dVar = dVar;
                                        solverVariableQ5 = solverVariableQ5;
                                        z24 = true;
                                        i40 = 8;
                                    }
                                    i23 = 5;
                                    i22 = 8;
                                    z25 = true;
                                    z26 = true;
                                    z27 = true;
                                } else {
                                    if (z15) {
                                        if (i15 != 2) {
                                            z24 = true;
                                            if (i15 != 1) {
                                                i28 = 8;
                                                i29 = 5;
                                            }
                                            solverVariable4 = solverVariable6;
                                            i22 = i28;
                                            i23 = i29;
                                            z25 = z24;
                                            z26 = z25;
                                            z27 = z26;
                                        } else {
                                            z24 = true;
                                        }
                                        i28 = 5;
                                        i29 = 4;
                                        solverVariable4 = solverVariable6;
                                        i22 = i28;
                                        i23 = i29;
                                        z25 = z24;
                                        z26 = z25;
                                        z27 = z26;
                                    } else {
                                        z24 = true;
                                        if (i20 > 0) {
                                            solverVariable4 = solverVariable6;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 5;
                                        } else if (i20 != 0 || i19 != 0) {
                                            solverVariable4 = solverVariable6;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 4;
                                        } else if (z18) {
                                            solverVariable4 = solverVariable6;
                                            i22 = (constraintWidget4 == constraintWidgetM || constraintWidget5 == constraintWidgetM) ? 5 : 4;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 4;
                                        } else {
                                            solverVariable4 = solverVariable6;
                                            z25 = true;
                                            z26 = true;
                                            z27 = true;
                                            i23 = 8;
                                        }
                                        i22 = 5;
                                    }
                                    dVar = dVar;
                                }
                                z25 = true;
                                z26 = true;
                                z27 = false;
                            }
                            if (z25 && solverVariableQ5 == solverVariable4 && constraintWidget4 != constraintWidgetM) {
                                z25 = false;
                                z28 = false;
                            } else {
                                z28 = z24;
                            }
                            if (z26) {
                                if (z22 || z16 || z18 || solverVariableQ5 != solverVariable || solverVariable4 != solverVariable2) {
                                    i27 = i40;
                                    z29 = z11;
                                } else {
                                    i27 = 8;
                                    z29 = false;
                                    i22 = 8;
                                    z28 = false;
                                }
                                SolverVariable solverVariable14 = solverVariableQ3;
                                constraintWidget = constraintWidgetM;
                                i24 = 8;
                                SolverVariable solverVariable15 = solverVariable3;
                                dVar.c(solverVariable14, solverVariableQ5, constraintAnchor.f(), f10, solverVariable4, solverVariable15, constraintAnchor2.f(), i27);
                                SolverVariable solverVariable16 = solverVariable4;
                                solverVariable5 = solverVariable14;
                                solverVariable6 = solverVariable16;
                                solverVariable3 = solverVariable15;
                            } else {
                                solverVariable6 = solverVariable4;
                                solverVariable5 = solverVariableQ3;
                                constraintWidget = constraintWidgetM;
                                z24 = z24;
                                i24 = 8;
                                z29 = z11;
                            }
                            if (this.f1600u0 == i24 && !constraintAnchor2.m()) {
                                return;
                            }
                            if (z25) {
                                int i41 = (!z29 || solverVariableQ5 == solverVariable6 || z22 || !((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) || (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.a))) ? i22 : 6;
                                dVar.h(solverVariable5, solverVariableQ5, constraintAnchor.f(), i41);
                                dVar.j(solverVariable3, solverVariable6, -constraintAnchor2.f(), i41);
                                i22 = i41;
                            }
                            if (!z29 || !z19 || (constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) || (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.a) || constraintWidget5 == constraintWidget) {
                                iMin2 = i23;
                                i25 = i22;
                                z24 = z28;
                            } else {
                                iMin2 = 6;
                                i25 = 6;
                            }
                            if (z24) {
                                if (z27 && (!z18 || z12)) {
                                    if (constraintWidget4 != constraintWidget && constraintWidget5 != constraintWidget) {
                                        i40 = iMin2;
                                    }
                                    if ((constraintWidget4 instanceof f) || (constraintWidget5 instanceof f)) {
                                        i40 = 5;
                                    }
                                    if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.a) || (constraintWidget5 instanceof androidx.constraintlayout.core.widgets.a)) {
                                        i40 = 5;
                                    }
                                    iMin2 = Math.max(z18 ? 5 : i40, iMin2);
                                }
                                if (z29) {
                                    iMin2 = Math.min(i25, iMin2);
                                    if (z15 && !z18 && (constraintWidget4 == constraintWidget || constraintWidget5 == constraintWidget)) {
                                        iMin2 = 4;
                                    }
                                }
                                dVar.e(solverVariable5, solverVariableQ5, constraintAnchor.f(), iMin2);
                                dVar.e(solverVariable3, solverVariable6, -constraintAnchor2.f(), iMin2);
                            }
                            if (z29) {
                                int iF2 = solverVariable == solverVariableQ5 ? constraintAnchor.f() : 0;
                                if (solverVariableQ5 != solverVariable) {
                                    dVar.h(solverVariable5, solverVariable, iF2, 5);
                                }
                            }
                            if (!z29 || !z22 || i12 != 0 || i19 != 0) {
                                i26 = 5;
                            } else if (z22 && i34 == 3) {
                                dVar.h(solverVariable3, solverVariable5, 0, i24);
                                i26 = 5;
                            } else {
                                i26 = 5;
                                dVar.h(solverVariable3, solverVariable5, 0, 5);
                            }
                        }
                        i32 = i26;
                    } else {
                        dVar.e(solverVariable3, solverVariable6, -constraintAnchor2.f(), 8);
                        if (z11) {
                            if (this.f1577j && solverVariableQ3.f1450k && (constraintWidget2 = this.f1564c0) != null) {
                                d dVar2 = (d) constraintWidget2;
                                if (z10) {
                                    dVar2.E1(constraintAnchor);
                                } else {
                                    dVar2.J1(constraintAnchor);
                                }
                            } else {
                                i26 = 5;
                                dVar.h(solverVariableQ3, solverVariable, 0, 5);
                            }
                        }
                        z29 = z11;
                        i32 = i26;
                    }
                    i26 = 5;
                    z29 = z11;
                    i32 = i26;
                } else {
                    i32 = (z11 && (constraintAnchor.f1545f.f1543d instanceof androidx.constraintlayout.core.widgets.a)) ? 8 : 5;
                    z29 = z11;
                    solverVariable6 = solverVariable6;
                }
                if (z29 && z23) {
                    int iF3 = constraintAnchor2.f1545f != null ? constraintAnchor2.f() : 0;
                    if (solverVariable6 != solverVariable2) {
                        if (!this.f1577j || !solverVariable3.f1450k || (constraintWidget3 = this.f1564c0) == null) {
                            dVar.h(solverVariable2, solverVariable3, iF3, i32);
                            return;
                        }
                        d dVar3 = (d) constraintWidget3;
                        if (z10) {
                            dVar3.D1(constraintAnchor2);
                            return;
                        } else {
                            dVar3.I1(constraintAnchor2);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            c11 = 2;
            i21 = 8;
            c10 = 1;
        }
        if (i33 < c11 && z11 && z23) {
            dVar.h(solverVariableQ3, solverVariable, 0, i21);
            char c12 = (z10 || this.U.f1545f == null) ? c10 : (char) 0;
            if (!z10 && (constraintAnchor3 = this.U.f1545f) != null) {
                ConstraintWidget constraintWidget6 = constraintAnchor3.f1543d;
                if (constraintWidget6.f1570f0 != 0.0f) {
                    DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f1562b0;
                    DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                    DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour2 == dimensionBehaviour3 && dimensionBehaviourArr[c10] == dimensionBehaviour3) {
                        c12 = c10;
                    } else {
                        c12 = 0;
                    }
                } else {
                    c12 = 0;
                }
            }
            if (c12 != 0) {
                dVar.h(solverVariable2, solverVariable3, 0, i21);
            }
        }
    }

    public float A() {
        return this.f1592q0;
    }

    public int B() {
        return this.J0;
    }

    public DimensionBehaviour C() {
        return this.f1562b0[0];
    }

    public int D() {
        ConstraintAnchor constraintAnchor = this.Q;
        int i10 = constraintAnchor != null ? constraintAnchor.f1546g : 0;
        ConstraintAnchor constraintAnchor2 = this.S;
        return constraintAnchor2 != null ? i10 + constraintAnchor2.f1546g : i10;
    }

    public int E() {
        return this.O;
    }

    public void E0(boolean z10) {
        this.f1602v0 = z10;
    }

    public int F() {
        return this.P;
    }

    public void F0(int i10) {
        this.f1586n0 = i10;
        this.L = i10 > 0;
    }

    public int G(int i10) {
        if (i10 == 0) {
            return Y();
        }
        if (i10 == 1) {
            return z();
        }
        return 0;
    }

    public void G0(Object obj) {
        this.f1596s0 = obj;
    }

    public int H() {
        return this.J[1];
    }

    public void H0(String str) {
        this.f1604w0 = str;
    }

    public int I() {
        return this.J[0];
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void I0(String str) {
        float fAbs;
        int i10 = 0;
        if (str == null || str.length() == 0) {
            this.f1570f0 = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i11 = 0;
        int i12 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i11 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i12 = i11;
            i11 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i11);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i10;
                }
            } else {
                String strSubstring3 = str.substring(i11, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i10;
                } else {
                    float f10 = Float.parseFloat(strSubstring3);
                    float f11 = Float.parseFloat(strSubstring4);
                    if (f10 <= 0.0f || f11 <= 0.0f) {
                        fAbs = i10;
                    } else {
                        fAbs = i12 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i10 = (fAbs > i10 ? 1 : (fAbs == i10 ? 0 : -1));
        if (i10 > 0) {
            this.f1570f0 = fAbs;
            this.f1572g0 = i12;
        }
    }

    public int J() {
        return this.f1590p0;
    }

    public void J0(int i10) {
        if (this.L) {
            int i11 = i10 - this.f1586n0;
            int i12 = this.f1568e0 + i11;
            this.f1576i0 = i11;
            this.R.t(i11);
            this.T.t(i12);
            this.U.t(i10);
            this.f1591q = true;
        }
    }

    public int K() {
        return this.f1588o0;
    }

    public void K0(int i10, int i11) {
        if (this.f1589p) {
            return;
        }
        this.Q.t(i10);
        this.S.t(i11);
        this.f1574h0 = i10;
        this.f1566d0 = i11 - i10;
        this.f1589p = true;
    }

    public ConstraintWidget L(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 != 0) {
            if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.T).f1545f) != null && constraintAnchor2.f1545f == constraintAnchor) {
                return constraintAnchor2.f1543d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1545f;
        if (constraintAnchor4 == null || constraintAnchor4.f1545f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f1543d;
    }

    public void L0(int i10) {
        this.Q.t(i10);
        this.f1574h0 = i10;
    }

    public ConstraintWidget M() {
        return this.f1564c0;
    }

    public void M0(int i10) {
        this.R.t(i10);
        this.f1576i0 = i10;
    }

    public ConstraintWidget N(int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 != 0) {
            if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.R).f1545f) != null && constraintAnchor2.f1545f == constraintAnchor) {
                return constraintAnchor2.f1543d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.Q;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1545f;
        if (constraintAnchor4 == null || constraintAnchor4.f1545f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f1543d;
    }

    public void N0(int i10, int i11) {
        if (this.f1591q) {
            return;
        }
        this.R.t(i10);
        this.T.t(i11);
        this.f1576i0 = i10;
        this.f1568e0 = i11 - i10;
        if (this.L) {
            this.U.t(i10 + this.f1586n0);
        }
        this.f1591q = true;
    }

    public int O() {
        return Z() + this.f1566d0;
    }

    public void O0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f1574h0 = i10;
        this.f1576i0 = i11;
        if (this.f1600u0 == 8) {
            this.f1566d0 = 0;
            this.f1568e0 = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f1562b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i16 < (i15 = this.f1566d0)) {
            i16 = i15;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i17 < (i14 = this.f1568e0)) {
            i17 = i14;
        }
        this.f1566d0 = i16;
        this.f1568e0 = i17;
        int i18 = this.f1590p0;
        if (i17 < i18) {
            this.f1568e0 = i18;
        }
        int i19 = this.f1588o0;
        if (i16 < i19) {
            this.f1566d0 = i19;
        }
        int i20 = this.A;
        if (i20 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f1566d0 = Math.min(this.f1566d0, i20);
        }
        int i21 = this.D;
        if (i21 > 0 && this.f1562b0[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f1568e0 = Math.min(this.f1568e0, i21);
        }
        int i22 = this.f1566d0;
        if (i16 != i22) {
            this.f1581l = i22;
        }
        int i23 = this.f1568e0;
        if (i17 != i23) {
            this.f1583m = i23;
        }
    }

    public WidgetRun P(int i10) {
        if (i10 == 0) {
            return this.f1567e;
        }
        if (i10 == 1) {
            return this.f1569f;
        }
        return null;
    }

    public void P0(boolean z10) {
        this.L = z10;
    }

    public void Q(StringBuilder sb) {
        sb.append("  " + this.f1587o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f1566d0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f1568e0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f1574h0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f1576i0);
        sb.append("\n");
        S(sb, "left", this.Q);
        S(sb, "top", this.R);
        S(sb, "right", this.S);
        S(sb, "bottom", this.T);
        S(sb, "baseline", this.U);
        S(sb, "centerX", this.V);
        S(sb, "centerY", this.W);
        R(sb, "    width", this.f1566d0, this.f1588o0, this.J[0], this.f1581l, this.f1609z, this.f1603w, this.B, this.f1562b0[0], this.N0[0]);
        R(sb, "    height", this.f1568e0, this.f1590p0, this.J[1], this.f1583m, this.C, this.f1605x, this.E, this.f1562b0[1], this.N0[1]);
        D0(sb, "    dimensionRatio", this.f1570f0, this.f1572g0);
        A0(sb, "    horizontalBias", this.f1592q0, U0);
        A0(sb, "    verticalBias", this.f1594r0, U0);
        B0(sb, "    horizontalChainStyle", this.J0, 0);
        B0(sb, "    verticalChainStyle", this.K0, 0);
        sb.append("  }");
    }

    public void Q0(int i10) {
        this.f1568e0 = i10;
        int i11 = this.f1590p0;
        if (i10 < i11) {
            this.f1568e0 = i11;
        }
    }

    public void R0(float f10) {
        this.f1592q0 = f10;
    }

    public void S0(int i10) {
        this.J0 = i10;
    }

    public float T() {
        return this.f1594r0;
    }

    public void T0(int i10, int i11) {
        this.f1574h0 = i10;
        int i12 = i11 - i10;
        this.f1566d0 = i12;
        int i13 = this.f1588o0;
        if (i12 < i13) {
            this.f1566d0 = i13;
        }
    }

    public int U() {
        return this.K0;
    }

    public void U0(DimensionBehaviour dimensionBehaviour) {
        this.f1562b0[0] = dimensionBehaviour;
    }

    public DimensionBehaviour V() {
        return this.f1562b0[1];
    }

    public void V0(int i10, int i11, int i12, float f10) {
        this.f1603w = i10;
        this.f1609z = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.A = i12;
        this.B = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f1603w = 2;
    }

    public int W() {
        int i10 = this.Q != null ? this.R.f1546g : 0;
        return this.S != null ? i10 + this.T.f1546g : i10;
    }

    public void W0(float f10) {
        this.N0[0] = f10;
    }

    public int X() {
        return this.f1600u0;
    }

    protected void X0(int i10, boolean z10) {
        this.f1560a0[i10] = z10;
    }

    public int Y() {
        if (this.f1600u0 == 8) {
            return 0;
        }
        return this.f1566d0;
    }

    public void Y0(boolean z10) {
        this.M = z10;
    }

    public int Z() {
        ConstraintWidget constraintWidget = this.f1564c0;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f1574h0 : ((d) constraintWidget).f1723c1 + this.f1574h0;
    }

    public void Z0(boolean z10) {
        this.N = z10;
    }

    public int a0() {
        ConstraintWidget constraintWidget = this.f1564c0;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f1576i0 : ((d) constraintWidget).f1724d1 + this.f1576i0;
    }

    public void a1(int i10, int i11) {
        this.O = i10;
        this.P = i11;
        d1(false);
    }

    public boolean b0() {
        return this.L;
    }

    public void b1(int i10) {
        this.J[1] = i10;
    }

    public boolean c0(int i10) {
        if (i10 == 0) {
            return (this.Q.f1545f != null ? 1 : 0) + (this.S.f1545f != null ? 1 : 0) < 2;
        }
        return ((this.R.f1545f != null ? 1 : 0) + (this.T.f1545f != null ? 1 : 0)) + (this.U.f1545f != null ? 1 : 0) < 2;
    }

    public void c1(int i10) {
        this.J[0] = i10;
    }

    public boolean d0() {
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((ConstraintAnchor) this.Z.get(i10)).m()) {
                return true;
            }
        }
        return false;
    }

    public void d1(boolean z10) {
        this.f1575i = z10;
    }

    public void e(d dVar, androidx.constraintlayout.core.d dVar2, HashSet hashSet, int i10, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            g.a(dVar, dVar2, this);
            hashSet.remove(this);
            g(dVar2, dVar.Z1(64));
        }
        if (i10 == 0) {
            HashSet hashSetD = this.Q.d();
            if (hashSetD != null) {
                Iterator it = hashSetD.iterator();
                while (it.hasNext()) {
                    ((ConstraintAnchor) it.next()).f1543d.e(dVar, dVar2, hashSet, i10, true);
                }
            }
            HashSet hashSetD2 = this.S.d();
            if (hashSetD2 != null) {
                Iterator it2 = hashSetD2.iterator();
                while (it2.hasNext()) {
                    ((ConstraintAnchor) it2.next()).f1543d.e(dVar, dVar2, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetD3 = this.R.d();
        if (hashSetD3 != null) {
            Iterator it3 = hashSetD3.iterator();
            while (it3.hasNext()) {
                ((ConstraintAnchor) it3.next()).f1543d.e(dVar, dVar2, hashSet, i10, true);
            }
        }
        HashSet hashSetD4 = this.T.d();
        if (hashSetD4 != null) {
            Iterator it4 = hashSetD4.iterator();
            while (it4.hasNext()) {
                ((ConstraintAnchor) it4.next()).f1543d.e(dVar, dVar2, hashSet, i10, true);
            }
        }
        HashSet hashSetD5 = this.U.d();
        if (hashSetD5 != null) {
            Iterator it5 = hashSetD5.iterator();
            while (it5.hasNext()) {
                ((ConstraintAnchor) it5.next()).f1543d.e(dVar, dVar2, hashSet, i10, true);
            }
        }
    }

    public boolean e0() {
        return (this.f1581l == -1 && this.f1583m == -1) ? false : true;
    }

    public void e1(int i10) {
        if (i10 < 0) {
            this.f1590p0 = 0;
        } else {
            this.f1590p0 = i10;
        }
    }

    boolean f() {
        return (this instanceof i) || (this instanceof f);
    }

    public boolean f0(int i10, int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor3 = this.Q.f1545f;
            return constraintAnchor3 != null && constraintAnchor3.n() && (constraintAnchor2 = this.S.f1545f) != null && constraintAnchor2.n() && (this.S.f1545f.e() - this.S.f()) - (this.Q.f1545f.e() + this.Q.f()) >= i11;
        }
        ConstraintAnchor constraintAnchor4 = this.R.f1545f;
        if (constraintAnchor4 != null && constraintAnchor4.n() && (constraintAnchor = this.T.f1545f) != null && constraintAnchor.n() && (this.T.f1545f.e() - this.T.f()) - (this.R.f1545f.e() + this.R.f()) >= i11) {
            return true;
        }
        return false;
    }

    public void f1(int i10) {
        if (i10 < 0) {
            this.f1588o0 = 0;
        } else {
            this.f1588o0 = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x02be  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:203:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x030b  */
    /* JADX WARN: Code duplicated, block: B:230:0x036a  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:261:0x0449  */
    /* JADX WARN: Code duplicated, block: B:264:0x045b  */
    /* JADX WARN: Code duplicated, block: B:265:0x045d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0460  */
    /* JADX WARN: Code duplicated, block: B:289:0x0499  */
    /* JADX WARN: Code duplicated, block: B:291:0x049f  */
    /* JADX WARN: Code duplicated, block: B:293:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:295:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:298:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:304:0x0537  */
    /* JADX WARN: Code duplicated, block: B:306:0x053e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0545  */
    /* JADX WARN: Code duplicated, block: B:309:0x0554  */
    /* JADX WARN: Code duplicated, block: B:310:0x0557  */
    /* JADX WARN: Code duplicated, block: B:313:0x056f  */
    /* JADX WARN: Multi-variable type inference failed */
    public void g(androidx.constraintlayout.core.d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean z13;
        boolean z14;
        int i10;
        SolverVariable solverVariable;
        int i11;
        int i12;
        boolean z15;
        int i13;
        boolean z16;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z17;
        int i14;
        int i15;
        boolean z18;
        SolverVariable solverVariable2;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        int i16;
        int i17;
        char c10;
        int i18;
        int i19;
        androidx.constraintlayout.core.d dVar2;
        ConstraintAnchor constraintAnchor;
        boolean z19;
        l lVar;
        j jVar;
        int i20;
        int i21;
        boolean zK0;
        boolean zM0;
        j jVar2;
        l lVar2;
        androidx.constraintlayout.core.d dVar3 = dVar;
        SolverVariable solverVariableQ = dVar3.q(this.Q);
        SolverVariable solverVariableQ2 = dVar3.q(this.S);
        SolverVariable solverVariableQ3 = dVar3.q(this.R);
        SolverVariable solverVariableQ4 = dVar3.q(this.T);
        SolverVariable solverVariableQ5 = dVar3.q(this.U);
        ConstraintWidget constraintWidget3 = this.f1564c0;
        if (constraintWidget3 == null) {
            z11 = false;
            z12 = false;
        } else {
            z12 = constraintWidget3 != null && constraintWidget3.f1562b0[0] == DimensionBehaviour.WRAP_CONTENT;
            z11 = constraintWidget3 != null && constraintWidget3.f1562b0[1] == DimensionBehaviour.WRAP_CONTENT;
            int i22 = this.f1601v;
            if (i22 == 1) {
                z11 = false;
            } else if (i22 == 2) {
                z12 = false;
            } else if (i22 == 3) {
                z11 = false;
                z12 = false;
            }
        }
        if (this.f1600u0 == 8 && !this.f1602v0 && !d0()) {
            boolean[] zArr = this.f1560a0;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z20 = this.f1589p;
        if (z20 || this.f1591q) {
            if (z20) {
                dVar3.f(solverVariableQ, this.f1574h0);
                dVar3.f(solverVariableQ2, this.f1574h0 + this.f1566d0);
                if (z12 && (constraintWidget2 = this.f1564c0) != null) {
                    if (this.f1579k) {
                        d dVar4 = (d) constraintWidget2;
                        dVar4.E1(this.Q);
                        dVar4.D1(this.S);
                    } else {
                        dVar3.h(dVar3.q(constraintWidget2.S), solverVariableQ2, 0, 5);
                    }
                }
            }
            if (this.f1591q) {
                dVar3.f(solverVariableQ3, this.f1576i0);
                dVar3.f(solverVariableQ4, this.f1576i0 + this.f1568e0);
                if (this.U.m()) {
                    dVar3.f(solverVariableQ5, this.f1576i0 + this.f1586n0);
                }
                if (z11 && (constraintWidget = this.f1564c0) != null) {
                    if (this.f1579k) {
                        d dVar5 = (d) constraintWidget;
                        dVar5.J1(this.R);
                        dVar5.I1(this.T);
                    } else {
                        dVar3.h(dVar3.q(constraintWidget.T), solverVariableQ4, 0, 5);
                    }
                }
            }
            if (this.f1589p && this.f1591q) {
                this.f1589p = false;
                this.f1591q = false;
                return;
            }
        }
        boolean z21 = androidx.constraintlayout.core.d.f1489s;
        if (z10 && (jVar2 = this.f1567e) != null && (lVar2 = this.f1569f) != null) {
            DependencyNode dependencyNode = jVar2.f1646h;
            if (dependencyNode.f1627j && jVar2.f1647i.f1627j && lVar2.f1646h.f1627j && lVar2.f1647i.f1627j) {
                dVar3.f(solverVariableQ, dependencyNode.f1624g);
                dVar3.f(solverVariableQ2, this.f1567e.f1647i.f1624g);
                dVar3.f(solverVariableQ3, this.f1569f.f1646h.f1624g);
                dVar3.f(solverVariableQ4, this.f1569f.f1647i.f1624g);
                dVar3.f(solverVariableQ5, this.f1569f.f1696k.f1624g);
                if (this.f1564c0 != null) {
                    if (z12 && this.f1571g[0] && !k0()) {
                        dVar3.h(dVar3.q(this.f1564c0.S), solverVariableQ2, 0, 8);
                    }
                    if (z11 && this.f1571g[1] && !m0()) {
                        dVar3.h(dVar3.q(this.f1564c0.T), solverVariableQ4, 0, 8);
                    }
                }
                this.f1589p = false;
                this.f1591q = false;
                return;
            }
        }
        if (this.f1564c0 != null) {
            if (h0(0)) {
                ((d) this.f1564c0).A1(this, 0);
                zK0 = true;
            } else {
                zK0 = k0();
            }
            if (h0(1)) {
                ((d) this.f1564c0).A1(this, 1);
                zM0 = true;
            } else {
                zM0 = m0();
            }
            if (!zK0 && z12 && this.f1600u0 != 8 && this.Q.f1545f == null && this.S.f1545f == null) {
                dVar3.h(dVar3.q(this.f1564c0.S), solverVariableQ2, 0, 1);
            }
            if (!zM0 && z11 && this.f1600u0 != 8 && this.R.f1545f == null && this.T.f1545f == null && this.U == null) {
                dVar3.h(dVar3.q(this.f1564c0.T), solverVariableQ4, 0, 1);
            }
            z13 = zK0;
            z14 = zM0;
        } else {
            z13 = false;
            z14 = false;
        }
        int i23 = this.f1566d0;
        int i24 = this.f1588o0;
        if (i23 >= i24) {
            i24 = i23;
        }
        int i25 = this.f1568e0;
        int i26 = this.f1590p0;
        if (i25 >= i26) {
            i26 = i25;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f1562b0;
        DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour4 = DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z22 = dimensionBehaviour3 != dimensionBehaviour4;
        DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[1];
        boolean z23 = dimensionBehaviour5 != dimensionBehaviour4;
        int i27 = this.f1572g0;
        this.H = i27;
        int i28 = i24;
        float f10 = this.f1570f0;
        this.I = f10;
        int i29 = this.f1603w;
        int i30 = this.f1605x;
        if (f10 > 0.0f) {
            i10 = i26;
            if (this.f1600u0 != 8) {
                i11 = (dimensionBehaviour3 == dimensionBehaviour4 && i29 == 0) ? 3 : i29;
                int i31 = (dimensionBehaviour5 == dimensionBehaviour4 && i30 == 0) ? 3 : i30;
                if (dimensionBehaviour3 == dimensionBehaviour4 && dimensionBehaviour5 == dimensionBehaviour4) {
                    solverVariable = solverVariableQ2;
                    i21 = 3;
                    if (i11 == 3 && i31 == 3) {
                        t1(z12, z11, z22, z23);
                    }
                    i12 = i31;
                    z15 = true;
                    int[] iArr = this.f1607y;
                    iArr[0] = i11;
                    iArr[1] = i12;
                    this.f1573h = z15;
                    if (z15) {
                        int i32 = this.H;
                        i13 = -1;
                        boolean z24 = i32 != 0 || i32 == -1;
                        if (z15 || !((i20 = this.H) == 1 || i20 == i13)) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        dimensionBehaviour = this.f1562b0[0];
                        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof d)) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        if (z17) {
                            i14 = 0;
                        } else {
                            i14 = i28;
                        }
                        boolean z25 = !this.X.o();
                        boolean[] zArr2 = this.f1560a0;
                        boolean z26 = zArr2[0];
                        boolean z27 = zArr2[1];
                        if (this.f1597t != 2 || this.f1589p) {
                            i15 = i11;
                            z18 = z12;
                        } else {
                            if (z10 && (jVar = this.f1567e) != null) {
                                DependencyNode dependencyNode2 = jVar.f1646h;
                                if (dependencyNode2.f1627j && jVar.f1647i.f1627j) {
                                    if (z10) {
                                        dVar3.f(solverVariableQ, dependencyNode2.f1624g);
                                        SolverVariable solverVariable5 = solverVariable;
                                        dVar3.f(solverVariable5, this.f1567e.f1647i.f1624g);
                                        if (this.f1564c0 != null && z12 && this.f1571g[0] && !k0()) {
                                            dVar3.h(dVar3.q(this.f1564c0.S), solverVariable5, 0, 8);
                                        }
                                        solverVariable = solverVariable5;
                                    }
                                    i15 = i11;
                                    z18 = z12;
                                }
                            }
                            SolverVariable solverVariable6 = solverVariable;
                            ConstraintWidget constraintWidget4 = this.f1564c0;
                            SolverVariable solverVariableQ6 = constraintWidget4 != null ? dVar3.q(constraintWidget4.S) : null;
                            ConstraintWidget constraintWidget5 = this.f1564c0;
                            SolverVariable solverVariableQ7 = constraintWidget5 != null ? dVar3.q(constraintWidget5.Q) : null;
                            boolean z28 = this.f1571g[0];
                            DimensionBehaviour[] dimensionBehaviourArr2 = this.f1562b0;
                            solverVariable = solverVariable6;
                            DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr2[0];
                            ConstraintAnchor constraintAnchor2 = this.Q;
                            SolverVariable solverVariable7 = solverVariableQ7;
                            ConstraintAnchor constraintAnchor3 = this.S;
                            z15 = z15;
                            z18 = z12;
                            int i33 = this.f1574h0;
                            int i34 = this.f1588o0;
                            int i35 = this.J[0];
                            float f11 = this.f1592q0;
                            boolean z29 = dimensionBehaviourArr2[1] == dimensionBehaviour4;
                            solverVariableQ = solverVariableQ;
                            boolean z30 = z11;
                            SolverVariable solverVariable8 = solverVariableQ6;
                            z11 = z30;
                            i15 = i11;
                            dimensionBehaviour2 = dimensionBehaviour2;
                            dVar3 = dVar;
                            i(dVar3, true, z18, z11, z28, solverVariable7, solverVariable8, dimensionBehaviour6, z17, constraintAnchor2, constraintAnchor3, i33, i14, i34, i35, f11, z24, z29, z13, z14, z26, i15, i12, this.f1609z, this.A, this.B, z25);
                        }
                        if (z10 || (lVar = this.f1569f) == null) {
                            solverVariable2 = r24;
                            solverVariable3 = r25;
                            solverVariable4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        } else {
                            DependencyNode dependencyNode3 = lVar.f1646h;
                            if (dependencyNode3.f1627j && lVar.f1647i.f1627j) {
                                int i36 = dependencyNode3.f1624g;
                                solverVariable2 = solverVariableQ3;
                                dVar3.f(solverVariable2, i36);
                                solverVariable3 = solverVariableQ4;
                                dVar3.f(solverVariable3, this.f1569f.f1647i.f1624g);
                                solverVariable4 = solverVariableQ5;
                                dVar3.f(solverVariable4, this.f1569f.f1696k.f1624g);
                                ConstraintWidget constraintWidget6 = this.f1564c0;
                                if (constraintWidget6 == null || z14 || !z11) {
                                    i16 = 0;
                                    i17 = 8;
                                    c10 = 1;
                                } else {
                                    c10 = 1;
                                    if (this.f1571g[1]) {
                                        i16 = 0;
                                        i17 = 8;
                                        dVar3.h(dVar3.q(constraintWidget6.T), solverVariable3, 0, 8);
                                    } else {
                                        i16 = 0;
                                        i17 = 8;
                                    }
                                }
                                i18 = i16;
                            } else {
                                solverVariable2 = r24;
                                solverVariable3 = r25;
                                solverVariable4 = r26;
                                i16 = 0;
                                i17 = 8;
                                c10 = 1;
                                i18 = 1;
                            }
                        }
                        if (this.f1599u == 2) {
                            i19 = i16;
                        } else {
                            i19 = i18;
                        }
                        if (i19 == 0 && !this.f1591q) {
                            boolean z31 = (this.f1562b0[c10] == dimensionBehaviour2 && (this instanceof d)) ? c10 : i16;
                            int i37 = z31 != 0 ? i16 : i10;
                            ConstraintWidget constraintWidget7 = this.f1564c0;
                            SolverVariable solverVariableQ8 = constraintWidget7 != null ? dVar3.q(constraintWidget7.T) : null;
                            ConstraintWidget constraintWidget8 = this.f1564c0;
                            SolverVariable solverVariableQ9 = constraintWidget8 != null ? dVar3.q(constraintWidget8.R) : null;
                            if (this.f1586n0 <= 0) {
                                z19 = z25;
                                if (this.f1600u0 == i17) {
                                    constraintAnchor = this.U;
                                    if (constraintAnchor.f1545f != null) {
                                        dVar3.e(solverVariable4, solverVariable2, r(), i17);
                                        dVar3.e(solverVariable4, dVar3.q(this.U.f1545f), this.U.f(), i17);
                                        if (z11) {
                                            dVar3.h(solverVariableQ8, dVar3.q(this.T), i16, 5);
                                        }
                                        z19 = i16;
                                    } else if (this.f1600u0 == i17) {
                                        dVar3.e(solverVariable4, solverVariable2, constraintAnchor.f(), i17);
                                        z19 = z25;
                                    } else {
                                        dVar3.e(solverVariable4, solverVariable2, r(), i17);
                                        z19 = z25;
                                    }
                                }
                            } else {
                                constraintAnchor = this.U;
                                if (constraintAnchor.f1545f != null) {
                                    dVar3.e(solverVariable4, solverVariable2, r(), i17);
                                    dVar3.e(solverVariable4, dVar3.q(this.U.f1545f), this.U.f(), i17);
                                    if (z11) {
                                        dVar3.h(solverVariableQ8, dVar3.q(this.T), i16, 5);
                                    }
                                    z19 = i16;
                                } else if (this.f1600u0 == i17) {
                                    dVar3.e(solverVariable4, solverVariable2, constraintAnchor.f(), i17);
                                    z19 = z25;
                                } else {
                                    dVar3.e(solverVariable4, solverVariable2, r(), i17);
                                    z19 = z25;
                                }
                            }
                            boolean z32 = this.f1571g[c10];
                            DimensionBehaviour[] dimensionBehaviourArr3 = this.f1562b0;
                            int i38 = i16;
                            i(dVar, false, z11, z18, z32, solverVariableQ9, solverVariableQ8, dimensionBehaviourArr3[c10], z31, this.R, this.T, this.f1576i0, i37, this.f1590p0, this.J[c10], this.f1594r0, z16, dimensionBehaviourArr3[i38] == dimensionBehaviour4 ? c10 : i38, z14, z13, z27, i12, i15, this.C, this.D, this.E, z19);
                        }
                        if (!z15) {
                            dVar2 = dVar;
                        } else if (this.H == 1) {
                            dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                            dVar2 = dVar;
                        } else {
                            dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                            dVar2 = dVar;
                        }
                        if (this.X.o()) {
                            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                        }
                        this.f1589p = false;
                        this.f1591q = false;
                    }
                    i13 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    dimensionBehaviour = this.f1562b0[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i28;
                    }
                    boolean z210 = !this.X.o();
                    boolean[] zArr3 = this.f1560a0;
                    boolean z211 = zArr3[0];
                    boolean z212 = zArr3[1];
                    if (this.f1597t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f1599u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (!z15) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f1589p = false;
                    this.f1591q = false;
                }
                solverVariable = solverVariableQ2;
                i21 = 3;
                if (dimensionBehaviour3 == dimensionBehaviour4 && i11 == i21) {
                    this.H = 0;
                    i28 = (int) (i25 * f10);
                    if (dimensionBehaviour5 != dimensionBehaviour4) {
                        i11 = 4;
                        i12 = i31;
                    } else {
                        i12 = i31;
                        z15 = true;
                    }
                    int[] iArr2 = this.f1607y;
                    iArr2[0] = i11;
                    iArr2[1] = i12;
                    this.f1573h = z15;
                    if (z15) {
                        int i39 = this.H;
                        i13 = -1;
                        if (i39 != 0) {
                        }
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        dimensionBehaviour = this.f1562b0[0];
                        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour == dimensionBehaviour2) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i14 = 0;
                        } else {
                            i14 = i28;
                        }
                        boolean z213 = !this.X.o();
                        boolean[] zArr4 = this.f1560a0;
                        boolean z214 = zArr4[0];
                        boolean z215 = zArr4[1];
                        if (this.f1597t != 2) {
                            i15 = i11;
                            z18 = z12;
                        } else {
                            i15 = i11;
                            z18 = z12;
                        }
                        if (z10) {
                            solverVariable2 = r24;
                            solverVariable3 = r25;
                            solverVariable4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        } else {
                            solverVariable2 = r24;
                            solverVariable3 = r25;
                            solverVariable4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        }
                        if (this.f1599u == 2) {
                            i19 = i16;
                        } else {
                            i19 = i18;
                        }
                        if (i19 == 0) {
                        }
                        if (!z15) {
                            dVar2 = dVar;
                        } else if (this.H == 1) {
                            dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                            dVar2 = dVar;
                        } else {
                            dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                            dVar2 = dVar;
                        }
                        if (this.X.o()) {
                            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                        }
                        this.f1589p = false;
                        this.f1591q = false;
                    }
                    i13 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    dimensionBehaviour = this.f1562b0[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i28;
                    }
                    boolean z216 = !this.X.o();
                    boolean[] zArr5 = this.f1560a0;
                    boolean z217 = zArr5[0];
                    boolean z218 = zArr5[1];
                    if (this.f1597t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f1599u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (!z15) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f1589p = false;
                    this.f1591q = false;
                }
                if (dimensionBehaviour5 == dimensionBehaviour4 && i31 == i21) {
                    this.H = 1;
                    if (i27 == -1) {
                        this.I = 1.0f / f10;
                    }
                    i10 = (int) (this.I * i23);
                    if (dimensionBehaviour3 != dimensionBehaviour4) {
                        i12 = 4;
                    }
                    int[] iArr3 = this.f1607y;
                    iArr3[0] = i11;
                    iArr3[1] = i12;
                    this.f1573h = z15;
                    if (z15) {
                        int i310 = this.H;
                        i13 = -1;
                        if (i310 != 0) {
                        }
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        dimensionBehaviour = this.f1562b0[0];
                        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour == dimensionBehaviour2) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i14 = 0;
                        } else {
                            i14 = i28;
                        }
                        boolean z219 = !this.X.o();
                        boolean[] zArr6 = this.f1560a0;
                        boolean z2110 = zArr6[0];
                        boolean z2111 = zArr6[1];
                        if (this.f1597t != 2) {
                            i15 = i11;
                            z18 = z12;
                        } else {
                            i15 = i11;
                            z18 = z12;
                        }
                        if (z10) {
                            solverVariable2 = r24;
                            solverVariable3 = r25;
                            solverVariable4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        } else {
                            solverVariable2 = r24;
                            solverVariable3 = r25;
                            solverVariable4 = r26;
                            i16 = 0;
                            i17 = 8;
                            c10 = 1;
                            i18 = 1;
                        }
                        if (this.f1599u == 2) {
                            i19 = i16;
                        } else {
                            i19 = i18;
                        }
                        if (i19 == 0) {
                        }
                        if (!z15) {
                            dVar2 = dVar;
                        } else if (this.H == 1) {
                            dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                            dVar2 = dVar;
                        } else {
                            dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                            dVar2 = dVar;
                        }
                        if (this.X.o()) {
                            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                        }
                        this.f1589p = false;
                        this.f1591q = false;
                    }
                    i13 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    dimensionBehaviour = this.f1562b0[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i28;
                    }
                    boolean z2112 = !this.X.o();
                    boolean[] zArr7 = this.f1560a0;
                    boolean z2113 = zArr7[0];
                    boolean z2114 = zArr7[1];
                    if (this.f1597t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f1599u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (!z15) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f1589p = false;
                    this.f1591q = false;
                }
                i12 = i31;
                z15 = true;
                int[] iArr4 = this.f1607y;
                iArr4[0] = i11;
                iArr4[1] = i12;
                this.f1573h = z15;
                if (z15) {
                    int i311 = this.H;
                    i13 = -1;
                    if (i311 != 0) {
                    }
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    dimensionBehaviour = this.f1562b0[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i14 = 0;
                    } else {
                        i14 = i28;
                    }
                    boolean z2115 = !this.X.o();
                    boolean[] zArr8 = this.f1560a0;
                    boolean z2116 = zArr8[0];
                    boolean z2117 = zArr8[1];
                    if (this.f1597t != 2) {
                        i15 = i11;
                        z18 = z12;
                    } else {
                        i15 = i11;
                        z18 = z12;
                    }
                    if (z10) {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    } else {
                        solverVariable2 = r24;
                        solverVariable3 = r25;
                        solverVariable4 = r26;
                        i16 = 0;
                        i17 = 8;
                        c10 = 1;
                        i18 = 1;
                    }
                    if (this.f1599u == 2) {
                        i19 = i16;
                    } else {
                        i19 = i18;
                    }
                    if (i19 == 0) {
                    }
                    if (!z15) {
                        dVar2 = dVar;
                    } else if (this.H == 1) {
                        dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                        dVar2 = dVar;
                    } else {
                        dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                        dVar2 = dVar;
                    }
                    if (this.X.o()) {
                        dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                    }
                    this.f1589p = false;
                    this.f1591q = false;
                }
                i13 = -1;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                dimensionBehaviour = this.f1562b0[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i14 = 0;
                } else {
                    i14 = i28;
                }
                boolean z2118 = !this.X.o();
                boolean[] zArr9 = this.f1560a0;
                boolean z2119 = zArr9[0];
                boolean z21110 = zArr9[1];
                if (this.f1597t != 2) {
                    i15 = i11;
                    z18 = z12;
                } else {
                    i15 = i11;
                    z18 = z12;
                }
                if (z10) {
                    solverVariable2 = r24;
                    solverVariable3 = r25;
                    solverVariable4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                } else {
                    solverVariable2 = r24;
                    solverVariable3 = r25;
                    solverVariable4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                }
                if (this.f1599u == 2) {
                    i19 = i16;
                } else {
                    i19 = i18;
                }
                if (i19 == 0) {
                }
                if (!z15) {
                    dVar2 = dVar;
                } else if (this.H == 1) {
                    dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                    dVar2 = dVar;
                } else {
                    dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                    dVar2 = dVar;
                }
                if (this.X.o()) {
                    dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                }
                this.f1589p = false;
                this.f1591q = false;
            }
            z15 = false;
            int[] iArr5 = this.f1607y;
            iArr5[0] = i11;
            iArr5[1] = i12;
            this.f1573h = z15;
            if (z15) {
                int i312 = this.H;
                i13 = -1;
                if (i312 != 0) {
                }
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                dimensionBehaviour = this.f1562b0[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i14 = 0;
                } else {
                    i14 = i28;
                }
                boolean z21111 = !this.X.o();
                boolean[] zArr10 = this.f1560a0;
                boolean z21112 = zArr10[0];
                boolean z21113 = zArr10[1];
                if (this.f1597t != 2) {
                    i15 = i11;
                    z18 = z12;
                } else {
                    i15 = i11;
                    z18 = z12;
                }
                if (z10) {
                    solverVariable2 = r24;
                    solverVariable3 = r25;
                    solverVariable4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                } else {
                    solverVariable2 = r24;
                    solverVariable3 = r25;
                    solverVariable4 = r26;
                    i16 = 0;
                    i17 = 8;
                    c10 = 1;
                    i18 = 1;
                }
                if (this.f1599u == 2) {
                    i19 = i16;
                } else {
                    i19 = i18;
                }
                if (i19 == 0) {
                }
                if (!z15) {
                    dVar2 = dVar;
                } else if (this.H == 1) {
                    dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                    dVar2 = dVar;
                } else {
                    dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                    dVar2 = dVar;
                }
                if (this.X.o()) {
                    dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
                }
                this.f1589p = false;
                this.f1591q = false;
            }
            i13 = -1;
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            dimensionBehaviour = this.f1562b0[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i14 = 0;
            } else {
                i14 = i28;
            }
            boolean z21114 = !this.X.o();
            boolean[] zArr11 = this.f1560a0;
            boolean z21115 = zArr11[0];
            boolean z21116 = zArr11[1];
            if (this.f1597t != 2) {
                i15 = i11;
                z18 = z12;
            } else {
                i15 = i11;
                z18 = z12;
            }
            if (z10) {
                solverVariable2 = r24;
                solverVariable3 = r25;
                solverVariable4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            } else {
                solverVariable2 = r24;
                solverVariable3 = r25;
                solverVariable4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            }
            if (this.f1599u == 2) {
                i19 = i16;
            } else {
                i19 = i18;
            }
            if (i19 == 0) {
            }
            if (!z15) {
                dVar2 = dVar;
            } else if (this.H == 1) {
                dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                dVar2 = dVar;
            } else {
                dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                dVar2 = dVar;
            }
            if (this.X.o()) {
                dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
            }
            this.f1589p = false;
            this.f1591q = false;
        }
        i10 = i26;
        solverVariable = solverVariableQ2;
        i11 = i29;
        i12 = i30;
        z15 = false;
        int[] iArr6 = this.f1607y;
        iArr6[0] = i11;
        iArr6[1] = i12;
        this.f1573h = z15;
        if (z15) {
            int i313 = this.H;
            i13 = -1;
            if (i313 != 0) {
            }
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            dimensionBehaviour = this.f1562b0[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i14 = 0;
            } else {
                i14 = i28;
            }
            boolean z21117 = !this.X.o();
            boolean[] zArr12 = this.f1560a0;
            boolean z21118 = zArr12[0];
            boolean z21119 = zArr12[1];
            if (this.f1597t != 2) {
                i15 = i11;
                z18 = z12;
            } else {
                i15 = i11;
                z18 = z12;
            }
            if (z10) {
                solverVariable2 = r24;
                solverVariable3 = r25;
                solverVariable4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            } else {
                solverVariable2 = r24;
                solverVariable3 = r25;
                solverVariable4 = r26;
                i16 = 0;
                i17 = 8;
                c10 = 1;
                i18 = 1;
            }
            if (this.f1599u == 2) {
                i19 = i16;
            } else {
                i19 = i18;
            }
            if (i19 == 0) {
            }
            if (!z15) {
                dVar2 = dVar;
            } else if (this.H == 1) {
                dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
                dVar2 = dVar;
            } else {
                dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
                dVar2 = dVar;
            }
            if (this.X.o()) {
                dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
            }
            this.f1589p = false;
            this.f1591q = false;
        }
        i13 = -1;
        if (z15) {
            z16 = false;
        } else {
            z16 = false;
        }
        dimensionBehaviour = this.f1562b0[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            i14 = 0;
        } else {
            i14 = i28;
        }
        boolean z211110 = !this.X.o();
        boolean[] zArr13 = this.f1560a0;
        boolean z211111 = zArr13[0];
        boolean z211112 = zArr13[1];
        if (this.f1597t != 2) {
            i15 = i11;
            z18 = z12;
        } else {
            i15 = i11;
            z18 = z12;
        }
        if (z10) {
            solverVariable2 = r24;
            solverVariable3 = r25;
            solverVariable4 = r26;
            i16 = 0;
            i17 = 8;
            c10 = 1;
            i18 = 1;
        } else {
            solverVariable2 = r24;
            solverVariable3 = r25;
            solverVariable4 = r26;
            i16 = 0;
            i17 = 8;
            c10 = 1;
            i18 = 1;
        }
        if (this.f1599u == 2) {
            i19 = i16;
        } else {
            i19 = i18;
        }
        if (i19 == 0) {
        }
        if (!z15) {
            dVar2 = dVar;
        } else if (this.H == 1) {
            dVar.k(solverVariable3, solverVariable2, solverVariable, solverVariableQ, this.I, 8);
            dVar2 = dVar;
        } else {
            dVar.k(solverVariable, solverVariableQ, solverVariable3, solverVariable2, this.I, 8);
            dVar2 = dVar;
        }
        if (this.X.o()) {
            dVar2.b(this, this.X.j().h(), (float) Math.toRadians(this.K + 90.0f), this.X.f());
        }
        this.f1589p = false;
        this.f1591q = false;
    }

    public void g0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10, int i11) {
        q(type).b(constraintWidget.q(type2), i10, i11, true);
    }

    public void g1(int i10, int i11) {
        this.f1574h0 = i10;
        this.f1576i0 = i11;
    }

    public boolean h() {
        return this.f1600u0 != 8;
    }

    public void h1(ConstraintWidget constraintWidget) {
        this.f1564c0 = constraintWidget;
    }

    public boolean i0() {
        return this.f1593r;
    }

    public void i1(float f10) {
        this.f1594r0 = f10;
    }

    public void j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        k(type, constraintWidget, type2, 0);
    }

    public boolean j0(int i10) {
        return this.f1560a0[i10];
    }

    public void j1(int i10) {
        this.K0 = i10;
    }

    public void k(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z10;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    k(type6, constraintWidget, type2, 0);
                    k(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    q(type5).a(constraintWidget.q(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    k(type7, constraintWidget, type2, 0);
                    k(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    q(type5).a(constraintWidget.q(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor constraintAnchorQ = q(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor constraintAnchorQ2 = q(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor constraintAnchorQ3 = q(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor constraintAnchorQ4 = q(type11);
            boolean z11 = true;
            if ((constraintAnchorQ == null || !constraintAnchorQ.o()) && (constraintAnchorQ2 == null || !constraintAnchorQ2.o())) {
                k(type8, constraintWidget, type8, 0);
                k(type9, constraintWidget, type9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((constraintAnchorQ3 == null || !constraintAnchorQ3.o()) && (constraintAnchorQ4 == null || !constraintAnchorQ4.o())) {
                k(type10, constraintWidget, type10, 0);
                k(type11, constraintWidget, type11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                q(type5).a(constraintWidget.q(type5), 0);
                return;
            }
            if (z10) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                q(type12).a(constraintWidget.q(type12), 0);
                return;
            } else {
                if (z11) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    q(type13).a(constraintWidget.q(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor constraintAnchorQ5 = q(type4);
            ConstraintAnchor constraintAnchorQ6 = constraintWidget.q(type2);
            ConstraintAnchor constraintAnchorQ7 = q(ConstraintAnchor.Type.RIGHT);
            constraintAnchorQ5.a(constraintAnchorQ6, 0);
            constraintAnchorQ7.a(constraintAnchorQ6, 0);
            q(type14).a(constraintAnchorQ6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor constraintAnchorQ8 = constraintWidget.q(type2);
            q(type3).a(constraintAnchorQ8, 0);
            q(ConstraintAnchor.Type.BOTTOM).a(constraintAnchorQ8, 0);
            q(type15).a(constraintAnchorQ8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            q(type16).a(constraintWidget.q(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            q(type17).a(constraintWidget.q(type17), 0);
            q(type14).a(constraintWidget.q(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            q(type18).a(constraintWidget.q(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            q(type19).a(constraintWidget.q(type19), 0);
            q(type15).a(constraintWidget.q(type2), 0);
            return;
        }
        ConstraintAnchor constraintAnchorQ9 = q(type);
        ConstraintAnchor constraintAnchorQ10 = constraintWidget.q(type2);
        if (constraintAnchorQ9.p(constraintAnchorQ10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor constraintAnchorQ11 = q(ConstraintAnchor.Type.TOP);
                ConstraintAnchor constraintAnchorQ12 = q(ConstraintAnchor.Type.BOTTOM);
                if (constraintAnchorQ11 != null) {
                    constraintAnchorQ11.q();
                }
                if (constraintAnchorQ12 != null) {
                    constraintAnchorQ12.q();
                }
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor constraintAnchorQ13 = q(type20);
                if (constraintAnchorQ13 != null) {
                    constraintAnchorQ13.q();
                }
                ConstraintAnchor constraintAnchorQ14 = q(type5);
                if (constraintAnchorQ14.j() != constraintAnchorQ10) {
                    constraintAnchorQ14.q();
                }
                ConstraintAnchor constraintAnchorG = q(type).g();
                ConstraintAnchor constraintAnchorQ15 = q(type15);
                if (constraintAnchorQ15.o()) {
                    constraintAnchorG.q();
                    constraintAnchorQ15.q();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor constraintAnchorQ16 = q(type5);
                if (constraintAnchorQ16.j() != constraintAnchorQ10) {
                    constraintAnchorQ16.q();
                }
                ConstraintAnchor constraintAnchorG2 = q(type).g();
                ConstraintAnchor constraintAnchorQ17 = q(type14);
                if (constraintAnchorQ17.o()) {
                    constraintAnchorG2.q();
                    constraintAnchorQ17.q();
                }
            }
            constraintAnchorQ9.a(constraintAnchorQ10, i10);
        }
    }

    public boolean k0() {
        ConstraintAnchor constraintAnchor = this.Q;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1545f;
        if (constraintAnchor2 != null && constraintAnchor2.f1545f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1545f;
        return constraintAnchor4 != null && constraintAnchor4.f1545f == constraintAnchor3;
    }

    public void k1(int i10, int i11) {
        this.f1576i0 = i10;
        int i12 = i11 - i10;
        this.f1568e0 = i12;
        int i13 = this.f1590p0;
        if (i12 < i13) {
            this.f1568e0 = i13;
        }
    }

    public void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        if (constraintAnchor.h() == this) {
            k(constraintAnchor.k(), constraintAnchor2.h(), constraintAnchor2.k(), i10);
        }
    }

    public boolean l0() {
        return this.M;
    }

    public void l1(DimensionBehaviour dimensionBehaviour) {
        this.f1562b0[1] = dimensionBehaviour;
    }

    public void m(ConstraintWidget constraintWidget, float f10, int i10) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        g0(type, constraintWidget, type, i10, 0);
        this.K = f10;
    }

    public boolean m0() {
        ConstraintAnchor constraintAnchor = this.R;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1545f;
        if (constraintAnchor2 != null && constraintAnchor2.f1545f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.T;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f1545f;
        return constraintAnchor4 != null && constraintAnchor4.f1545f == constraintAnchor3;
    }

    public void m1(int i10, int i11, int i12, float f10) {
        this.f1605x = i10;
        this.C = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.D = i12;
        this.E = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f1605x = 2;
    }

    public void n(ConstraintWidget constraintWidget, HashMap map) {
        this.f1597t = constraintWidget.f1597t;
        this.f1599u = constraintWidget.f1599u;
        this.f1603w = constraintWidget.f1603w;
        this.f1605x = constraintWidget.f1605x;
        int[] iArr = this.f1607y;
        int[] iArr2 = constraintWidget.f1607y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f1609z = constraintWidget.f1609z;
        this.A = constraintWidget.A;
        this.C = constraintWidget.C;
        this.D = constraintWidget.D;
        this.E = constraintWidget.E;
        this.F = constraintWidget.F;
        this.G = constraintWidget.G;
        this.H = constraintWidget.H;
        this.I = constraintWidget.I;
        int[] iArr3 = constraintWidget.J;
        this.J = Arrays.copyOf(iArr3, iArr3.length);
        this.K = constraintWidget.K;
        this.L = constraintWidget.L;
        this.M = constraintWidget.M;
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.f1562b0 = (DimensionBehaviour[]) Arrays.copyOf(this.f1562b0, 2);
        this.f1564c0 = this.f1564c0 == null ? null : (ConstraintWidget) map.get(constraintWidget.f1564c0);
        this.f1566d0 = constraintWidget.f1566d0;
        this.f1568e0 = constraintWidget.f1568e0;
        this.f1570f0 = constraintWidget.f1570f0;
        this.f1572g0 = constraintWidget.f1572g0;
        this.f1574h0 = constraintWidget.f1574h0;
        this.f1576i0 = constraintWidget.f1576i0;
        this.f1578j0 = constraintWidget.f1578j0;
        this.f1580k0 = constraintWidget.f1580k0;
        this.f1582l0 = constraintWidget.f1582l0;
        this.f1584m0 = constraintWidget.f1584m0;
        this.f1586n0 = constraintWidget.f1586n0;
        this.f1588o0 = constraintWidget.f1588o0;
        this.f1590p0 = constraintWidget.f1590p0;
        this.f1592q0 = constraintWidget.f1592q0;
        this.f1594r0 = constraintWidget.f1594r0;
        this.f1596s0 = constraintWidget.f1596s0;
        this.f1598t0 = constraintWidget.f1598t0;
        this.f1600u0 = constraintWidget.f1600u0;
        this.f1602v0 = constraintWidget.f1602v0;
        this.f1604w0 = constraintWidget.f1604w0;
        this.f1606x0 = constraintWidget.f1606x0;
        this.f1608y0 = constraintWidget.f1608y0;
        this.f1610z0 = constraintWidget.f1610z0;
        this.A0 = constraintWidget.A0;
        this.B0 = constraintWidget.B0;
        this.C0 = constraintWidget.C0;
        this.D0 = constraintWidget.D0;
        this.E0 = constraintWidget.E0;
        this.F0 = constraintWidget.F0;
        this.G0 = constraintWidget.G0;
        this.H0 = constraintWidget.H0;
        this.J0 = constraintWidget.J0;
        this.K0 = constraintWidget.K0;
        this.L0 = constraintWidget.L0;
        this.M0 = constraintWidget.M0;
        float[] fArr = this.N0;
        float[] fArr2 = constraintWidget.N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.O0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.O0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.P0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.P0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.Q0;
        this.Q0 = constraintWidget2 == null ? null : (ConstraintWidget) map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.R0;
        this.R0 = constraintWidget3 != null ? (ConstraintWidget) map.get(constraintWidget3) : null;
    }

    public boolean n0() {
        return this.N;
    }

    public void n1(float f10) {
        this.N0[1] = f10;
    }

    public void o(androidx.constraintlayout.core.d dVar) {
        dVar.q(this.Q);
        dVar.q(this.R);
        dVar.q(this.S);
        dVar.q(this.T);
        if (this.f1586n0 > 0) {
            dVar.q(this.U);
        }
    }

    public boolean o0() {
        return this.f1575i && this.f1600u0 != 8;
    }

    public void o1(int i10) {
        this.f1600u0 = i10;
    }

    public void p() {
        if (this.f1567e == null) {
            this.f1567e = new j(this);
        }
        if (this.f1569f == null) {
            this.f1569f = new l(this);
        }
    }

    public boolean p0() {
        if (this.f1589p) {
            return true;
        }
        return this.Q.n() && this.S.n();
    }

    public void p1(int i10) {
        this.f1566d0 = i10;
        int i11 = this.f1588o0;
        if (i10 < i11) {
            this.f1566d0 = i11;
        }
    }

    public ConstraintAnchor q(ConstraintAnchor.Type type) {
        switch (a.f1616a[type.ordinal()]) {
            case 1:
                return this.Q;
            case 2:
                return this.R;
            case 3:
                return this.S;
            case 4:
                return this.T;
            case 5:
                return this.U;
            case 6:
                return this.X;
            case 7:
                return this.V;
            case 8:
                return this.W;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public boolean q0() {
        if (this.f1591q) {
            return true;
        }
        return this.R.n() && this.T.n();
    }

    public void q1(int i10) {
        if (i10 < 0 || i10 > 3) {
            return;
        }
        this.f1601v = i10;
    }

    public int r() {
        return this.f1586n0;
    }

    public boolean r0() {
        return this.f1595s;
    }

    public void r1(int i10) {
        this.f1574h0 = i10;
    }

    public float s(int i10) {
        if (i10 == 0) {
            return this.f1592q0;
        }
        if (i10 == 1) {
            return this.f1594r0;
        }
        return -1.0f;
    }

    public void s0() {
        this.f1593r = true;
    }

    public void s1(int i10) {
        this.f1576i0 = i10;
    }

    public int t() {
        return a0() + this.f1568e0;
    }

    public void t0() {
        this.f1595s = true;
    }

    public void t1(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.H == -1) {
            if (z12 && !z13) {
                this.H = 0;
            } else if (!z12 && z13) {
                this.H = 1;
                if (this.f1572g0 == -1) {
                    this.I = 1.0f / this.I;
                }
            }
        }
        if (this.H == 0 && (!this.R.o() || !this.T.o())) {
            this.H = 1;
        } else if (this.H == 1 && (!this.Q.o() || !this.S.o())) {
            this.H = 0;
        }
        if (this.H == -1 && (!this.R.o() || !this.T.o() || !this.Q.o() || !this.S.o())) {
            if (this.R.o() && this.T.o()) {
                this.H = 0;
            } else if (this.Q.o() && this.S.o()) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
        if (this.H == -1) {
            int i10 = this.f1609z;
            if (i10 > 0 && this.C == 0) {
                this.H = 0;
            } else {
                if (i10 != 0 || this.C <= 0) {
                    return;
                }
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f1606x0 != null) {
            str = "type: " + this.f1606x0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f1604w0 != null) {
            str2 = "id: " + this.f1604w0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f1574h0);
        sb.append(", ");
        sb.append(this.f1576i0);
        sb.append(") - (");
        sb.append(this.f1566d0);
        sb.append(" x ");
        sb.append(this.f1568e0);
        sb.append(")");
        return sb.toString();
    }

    public Object u() {
        return this.f1596s0;
    }

    public boolean u0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.f1562b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public void u1(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean zK = z10 & this.f1567e.k();
        boolean zK2 = z11 & this.f1569f.k();
        j jVar = this.f1567e;
        int i12 = jVar.f1646h.f1624g;
        l lVar = this.f1569f;
        int i13 = lVar.f1646h.f1624g;
        int i14 = jVar.f1647i.f1624g;
        int i15 = lVar.f1647i.f1624g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (zK) {
            this.f1574h0 = i12;
        }
        if (zK2) {
            this.f1576i0 = i13;
        }
        if (this.f1600u0 == 8) {
            this.f1566d0 = 0;
            this.f1568e0 = 0;
            return;
        }
        if (zK) {
            if (this.f1562b0[0] == DimensionBehaviour.FIXED && i17 < (i11 = this.f1566d0)) {
                i17 = i11;
            }
            this.f1566d0 = i17;
            int i19 = this.f1588o0;
            if (i17 < i19) {
                this.f1566d0 = i19;
            }
        }
        if (zK2) {
            if (this.f1562b0[1] == DimensionBehaviour.FIXED && i18 < (i10 = this.f1568e0)) {
                i18 = i10;
            }
            this.f1568e0 = i18;
            int i20 = this.f1590p0;
            if (i18 < i20) {
                this.f1568e0 = i20;
            }
        }
    }

    public String v() {
        return this.f1604w0;
    }

    public void v0() {
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.W.q();
        this.X.q();
        this.f1564c0 = null;
        this.K = Float.NaN;
        this.f1566d0 = 0;
        this.f1568e0 = 0;
        this.f1570f0 = 0.0f;
        this.f1572g0 = -1;
        this.f1574h0 = 0;
        this.f1576i0 = 0;
        this.f1582l0 = 0;
        this.f1584m0 = 0;
        this.f1586n0 = 0;
        this.f1588o0 = 0;
        this.f1590p0 = 0;
        float f10 = U0;
        this.f1592q0 = f10;
        this.f1594r0 = f10;
        DimensionBehaviour[] dimensionBehaviourArr = this.f1562b0;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f1596s0 = null;
        this.f1598t0 = 0;
        this.f1600u0 = 0;
        this.f1606x0 = null;
        this.G0 = false;
        this.H0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        float[] fArr = this.N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f1597t = -1;
        this.f1599u = -1;
        int[] iArr = this.J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f1603w = 0;
        this.f1605x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.D = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f1609z = 0;
        this.C = 0;
        this.f1573h = false;
        this.H = -1;
        this.I = 1.0f;
        this.I0 = false;
        boolean[] zArr = this.f1571g;
        zArr[0] = true;
        zArr[1] = true;
        this.N = false;
        boolean[] zArr2 = this.f1560a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f1575i = true;
        int[] iArr2 = this.f1607y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f1581l = -1;
        this.f1583m = -1;
    }

    public void v1(androidx.constraintlayout.core.d dVar, boolean z10) {
        l lVar;
        j jVar;
        int iY = dVar.y(this.Q);
        int iY2 = dVar.y(this.R);
        int iY3 = dVar.y(this.S);
        int iY4 = dVar.y(this.T);
        if (z10 && (jVar = this.f1567e) != null) {
            DependencyNode dependencyNode = jVar.f1646h;
            if (dependencyNode.f1627j) {
                DependencyNode dependencyNode2 = jVar.f1647i;
                if (dependencyNode2.f1627j) {
                    iY = dependencyNode.f1624g;
                    iY3 = dependencyNode2.f1624g;
                }
            }
        }
        if (z10 && (lVar = this.f1569f) != null) {
            DependencyNode dependencyNode3 = lVar.f1646h;
            if (dependencyNode3.f1627j) {
                DependencyNode dependencyNode4 = lVar.f1647i;
                if (dependencyNode4.f1627j) {
                    iY2 = dependencyNode3.f1624g;
                    iY4 = dependencyNode4.f1624g;
                }
            }
        }
        int i10 = iY4 - iY2;
        if (iY3 - iY < 0 || i10 < 0 || iY == Integer.MIN_VALUE || iY == Integer.MAX_VALUE || iY2 == Integer.MIN_VALUE || iY2 == Integer.MAX_VALUE || iY3 == Integer.MIN_VALUE || iY3 == Integer.MAX_VALUE || iY4 == Integer.MIN_VALUE || iY4 == Integer.MAX_VALUE) {
            iY = 0;
            iY4 = 0;
            iY2 = 0;
            iY3 = 0;
        }
        O0(iY, iY2, iY3, iY4);
    }

    public DimensionBehaviour w(int i10) {
        if (i10 == 0) {
            return C();
        }
        if (i10 == 1) {
            return V();
        }
        return null;
    }

    public void w0() {
        x0();
        i1(U0);
        R0(U0);
    }

    public float x() {
        return this.f1570f0;
    }

    public void x0() {
        ConstraintWidget constraintWidgetM = M();
        if (constraintWidgetM != null && (constraintWidgetM instanceof d) && ((d) M()).R1()) {
            return;
        }
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ConstraintAnchor) this.Z.get(i10)).q();
        }
    }

    public int y() {
        return this.f1572g0;
    }

    public void y0() {
        this.f1589p = false;
        this.f1591q = false;
        this.f1593r = false;
        this.f1595s = false;
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ConstraintAnchor) this.Z.get(i10)).r();
        }
    }

    public int z() {
        if (this.f1600u0 == 8) {
            return 0;
        }
        return this.f1568e0;
    }

    public void z0(androidx.constraintlayout.core.c cVar) {
        this.Q.s(cVar);
        this.R.s(cVar);
        this.S.s(cVar);
        this.T.s(cVar);
        this.U.s(cVar);
        this.X.s(cVar);
        this.V.s(cVar);
        this.W.s(cVar);
    }
}
