package defpackage;

import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.widget.internal.placedetails.photoviewer.PlacesLightboxActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ub6 implements fx5, u87, e28, lka, r4c, dr2, g03, Continuation, jr6, v28 {
    public static final /* synthetic */ ub6 b = new ub6(18);
    public static final /* synthetic */ ub6 c = new ub6(21);
    public static final /* synthetic */ ub6 d = new ub6(24);
    public final /* synthetic */ int a;

    public ub6(mo moVar) {
        this.a = 12;
    }

    public static e8b a(d8b d8bVar, b8b b8bVar, j3b j3bVar) {
        b8bVar.getClass();
        j3bVar.getClass();
        return new e8b(d8bVar, b8bVar, j3bVar);
    }

    public static tpb j(gv6 gv6Var) {
        int iOrdinal = gv6Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return tpb.c;
            }
            if (iOrdinal == 2) {
                return tpb.d;
            }
            if (iOrdinal == 3) {
                return tpb.e;
            }
            if (iOrdinal == 4) {
                return tpb.f;
            }
            if (iOrdinal != 5) {
                d21.g();
                return null;
            }
        }
        return tpb.b;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    public static e8b l(int i, Size size, hj0 hj0Var, int i2, c8b c8bVar, j3b j3bVar) {
        LinkedHashMap linkedHashMap = hj0Var.f;
        size.getClass();
        c8bVar.getClass();
        j3bVar.getClass();
        d8b d8bVar = (d8b) e8b.h.get(Integer.valueOf(i));
        if (d8bVar == null) {
            d8bVar = d8b.a;
        }
        b8b b8bVar = b8b.NOT_SUPPORT;
        Size size2 = hoa.a;
        int height = size.getHeight() * size.getWidth();
        if (i2 == 1) {
            if (height <= hoa.a((Size) hj0Var.b.get(Integer.valueOf(i)))) {
                b8bVar = b8b.S720P_16_9;
            } else if (height <= hoa.a((Size) hj0Var.d.get(Integer.valueOf(i)))) {
                b8bVar = b8b.S1440P_4_3;
            }
        } else if (c8bVar == c8b.a) {
            Size size3 = (Size) linkedHashMap.get(Integer.valueOf(i));
            for (b8b b8bVar2 : e8b.f) {
                if (size.equals(b8bVar2.b)) {
                    b8bVar = b8bVar2;
                    break;
                }
            }
            if (b8bVar == b8b.NOT_SUPPORT && size.equals(size3)) {
                b8bVar = b8b.MAXIMUM;
            }
        } else {
            Size size4 = hj0Var.a;
            if (height <= size4.getHeight() * size4.getWidth()) {
                b8bVar = b8b.VGA;
            } else {
                Size size5 = hj0Var.c;
                if (height <= size5.getHeight() * size5.getWidth()) {
                    b8bVar = b8b.PREVIEW;
                } else {
                    Size size6 = hj0Var.e;
                    if (height <= size6.getHeight() * size6.getWidth()) {
                        b8bVar = b8b.RECORD;
                    } else {
                        Size size7 = (Size) linkedHashMap.get(Integer.valueOf(i));
                        Size size8 = (Size) hj0Var.i.get(Integer.valueOf(i));
                        if (size7 != null) {
                            if (height <= size7.getHeight() * size7.getWidth()) {
                                if (i2 != 2) {
                                    b8bVar = b8b.MAXIMUM;
                                } else if (size8 != null) {
                                    if (height <= size8.getHeight() * size8.getWidth()) {
                                        b8bVar = b8b.ULTRA_MAXIMUM;
                                    }
                                }
                            } else if (size8 != null) {
                                if (height <= size8.getHeight() * size8.getWidth()) {
                                    b8bVar = b8b.ULTRA_MAXIMUM;
                                }
                            }
                        } else if (i2 != 2) {
                            b8bVar = b8b.MAXIMUM;
                        } else if (size8 != null) {
                            if (height <= size8.getHeight() * size8.getWidth()) {
                                b8bVar = b8b.ULTRA_MAXIMUM;
                            }
                        }
                    }
                }
            }
        }
        return a(d8bVar, b8bVar, j3bVar);
    }

    public static final y6e m(Object obj, Object obj2) {
        y6e y6eVar = (y6e) obj;
        y6e y6eVar2 = (y6e) obj2;
        if (!y6eVar2.isEmpty()) {
            if (!y6eVar.a) {
                if (y6eVar.isEmpty()) {
                    y6eVar = new y6e();
                } else {
                    y6e y6eVar3 = new y6e(y6eVar);
                    y6eVar3.a = true;
                    y6eVar = y6eVar3;
                }
            }
            y6eVar.d();
            if (!y6eVar2.isEmpty()) {
                y6eVar.putAll(y6eVar2);
            }
        }
        return y6eVar;
    }

    public static String o(ArrayList arrayList, boolean z, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList(arrayList);
        if (arrayList3.isEmpty()) {
            return "";
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            String strConcat = (String) arrayList3.get(i2);
            if (z) {
                strConcat = "places.".concat(String.valueOf(strConcat));
            }
            arrayList4.add(strConcat);
        }
        if (!arrayList3.contains("attributions")) {
            arrayList4.add(true == z ? "places.attributions" : "attributions");
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList4.add(((dhe) obj).toString());
        }
        return new hn1(",", 6).e(arrayList4);
    }

    @Override // defpackage.dr2
    public long b() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.u87
    public Object c(jj8 jj8Var) {
        return jj8Var.W1;
    }

    @Override // defpackage.fx5
    public Object d(Object obj) {
        eu6 eu6Var;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue != 0) {
            eu6Var = iIntValue != 1 ? null : eu6.PTF_FRAME_ID;
        } else {
            eu6Var = eu6.PTF_USER_TIMESTAMP;
        }
        return eu6Var == null ? eu6.UNRECOGNIZED : eu6Var;
    }

    @Override // defpackage.jr6
    public void e(Object obj) {
    }

    @Override // defpackage.lka
    public jz4 f(s0b s0bVar) {
        return new qm3(jka.a, 1);
    }

    @Override // defpackage.r4c
    public void g(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // defpackage.r4c
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    /* JADX WARN: Code duplicated, block: B:144:0x021b  */
    /* JADX WARN: Code duplicated, block: B:156:0x024f  */
    /* JADX WARN: Code duplicated, block: B:159:0x025a  */
    /* JADX WARN: Code duplicated, block: B:169:0x027e  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c  */
    public eb6 k(KeyEvent keyEvent) {
        eb6 eb6Var;
        eb6 eb6Var2;
        eb6 eb6Var3;
        int iC = mee.c(keyEvent);
        eb6 eb6Var4 = null;
        if (iC == 9) {
            long jA = ffe.a(keyEvent.getKeyCode());
            if (db6.a(jA, db6.g)) {
                eb6Var = eb6.SELECT_LINE_LEFT;
            } else if (db6.a(jA, db6.h)) {
                eb6Var = eb6.SELECT_LINE_RIGHT;
            } else if (db6.a(jA, db6.e)) {
                eb6Var = eb6.SELECT_HOME;
            } else if (db6.a(jA, db6.f)) {
                eb6Var = eb6.SELECT_END;
            } else {
                eb6Var = null;
            }
        } else if (iC == 1) {
            long jA2 = ffe.a(keyEvent.getKeyCode());
            if (db6.a(jA2, db6.g)) {
                eb6Var = eb6.LINE_LEFT;
            } else if (db6.a(jA2, db6.h)) {
                eb6Var = eb6.LINE_RIGHT;
            } else if (db6.a(jA2, db6.e)) {
                eb6Var = eb6.HOME;
            } else if (db6.a(jA2, db6.f)) {
                eb6Var = eb6.END;
            } else if (db6.a(jA2, db6.t)) {
                eb6Var = eb6.DELETE_FROM_LINE_START;
            } else {
                eb6Var = null;
            }
        } else {
            eb6Var = null;
        }
        if (eb6Var != null) {
            return eb6Var;
        }
        int iC2 = mee.c(keyEvent);
        long jA3 = ffe.a(keyEvent.getKeyCode());
        boolean zA = db6.a(jA3, db6.t);
        eb6 eb6Var5 = eb6.NEW_LINE;
        eb6 eb6Var6 = eb6.DELETE_PREV_CHAR;
        if (zA) {
            if (iC2 == 0 || iC2 == 8 || iC2 == 12) {
                eb6Var2 = eb6Var6;
            } else if (iC2 == 2 || iC2 == 10) {
                eb6Var2 = eb6.DELETE_PREV_WORD;
            } else {
                eb6Var2 = null;
            }
        } else if ((db6.a(jA3, db6.s) || db6.a(jA3, db6.F)) && (iC2 == 0 || iC2 == 8 || iC2 == 2 || iC2 == 10)) {
            eb6Var2 = eb6Var5;
        } else {
            eb6Var2 = null;
        }
        if (eb6Var2 != null) {
            return eb6Var2;
        }
        int iC3 = mee.c(keyEvent);
        eb6 eb6Var7 = eb6.SELECT_LINE_START;
        eb6 eb6Var8 = eb6.SELECT_LINE_END;
        if (iC3 == 10) {
            long jA4 = ffe.a(keyEvent.getKeyCode());
            if (db6.a(jA4, db6.g) || db6.a(jA4, db6.I)) {
                eb6Var3 = eb6.SELECT_LEFT_WORD;
            } else if (db6.a(jA4, db6.h) || db6.a(jA4, db6.J)) {
                eb6Var3 = eb6.SELECT_RIGHT_WORD;
            } else if (db6.a(jA4, db6.e) || db6.a(jA4, db6.G)) {
                eb6Var3 = eb6.SELECT_PREV_PARAGRAPH;
            } else if (db6.a(jA4, db6.f) || db6.a(jA4, db6.H)) {
                eb6Var3 = eb6.SELECT_NEXT_PARAGRAPH;
            } else {
                eb6Var3 = null;
            }
        } else if (iC3 == 2) {
            long jA5 = ffe.a(keyEvent.getKeyCode());
            if (db6.a(jA5, db6.g) || db6.a(jA5, db6.I)) {
                eb6Var3 = eb6.LEFT_WORD;
            } else if (db6.a(jA5, db6.h) || db6.a(jA5, db6.J)) {
                eb6Var3 = eb6.RIGHT_WORD;
            } else if (db6.a(jA5, db6.e) || db6.a(jA5, db6.G)) {
                eb6Var3 = eb6.PREV_PARAGRAPH;
            } else if (db6.a(jA5, db6.f) || db6.a(jA5, db6.H)) {
                eb6Var3 = eb6.NEXT_PARAGRAPH;
            } else if (db6.a(jA5, db6.l)) {
                eb6Var3 = eb6Var6;
            } else if (db6.a(jA5, db6.u)) {
                eb6Var3 = eb6.DELETE_NEXT_WORD;
            } else if (db6.a(jA5, db6.C)) {
                eb6Var3 = eb6.DESELECT;
            } else {
                eb6Var3 = null;
            }
        } else if (iC3 == 8) {
            long jA6 = ffe.a(keyEvent.getKeyCode());
            if (db6.a(jA6, db6.w) || db6.a(jA6, db6.K)) {
                eb6Var3 = eb6Var7;
            } else if (db6.a(jA6, db6.x) || db6.a(jA6, db6.L)) {
                eb6Var3 = eb6Var8;
            } else {
                eb6Var3 = null;
            }
        } else if (iC3 == 1 && db6.a(ffe.a(keyEvent.getKeyCode()), db6.u)) {
            eb6Var3 = eb6.DELETE_TO_LINE_END;
        } else {
            eb6Var3 = null;
        }
        if (eb6Var3 != null) {
            return eb6Var3;
        }
        Object obj = ble.a.b;
        int iC4 = mee.c(keyEvent);
        eb6 eb6Var9 = eb6.REDO;
        if (iC4 != 10) {
            eb6 eb6Var10 = eb6.COPY;
            eb6 eb6Var11 = eb6.CUT;
            eb6 eb6Var12 = eb6.PASTE;
            if (iC4 == 2) {
                long jA7 = ffe.a(keyEvent.getKeyCode());
                if (db6.a(jA7, db6.k) || db6.a(jA7, db6.y) || db6.a(jA7, db6.O)) {
                    eb6Var4 = eb6Var10;
                } else if (db6.a(jA7, db6.m)) {
                    eb6Var4 = eb6Var12;
                } else if (db6.a(jA7, db6.n)) {
                    eb6Var4 = eb6Var11;
                } else if (db6.a(jA7, db6.j)) {
                    eb6Var4 = eb6.SELECT_ALL;
                } else if (db6.a(jA7, db6.o)) {
                    eb6Var4 = eb6Var9;
                } else if (db6.a(jA7, db6.p)) {
                    eb6Var4 = eb6.UNDO;
                }
            } else if (iC4 == 8) {
                long jA8 = ffe.a(keyEvent.getKeyCode());
                if (db6.a(jA8, db6.g) || db6.a(jA8, db6.I)) {
                    eb6Var4 = eb6.SELECT_LEFT_CHAR;
                } else if (db6.a(jA8, db6.h) || db6.a(jA8, db6.J)) {
                    eb6Var4 = eb6.SELECT_RIGHT_CHAR;
                } else if (db6.a(jA8, db6.e) || db6.a(jA8, db6.G)) {
                    eb6Var4 = eb6.SELECT_UP;
                } else if (db6.a(jA8, db6.f) || db6.a(jA8, db6.H)) {
                    eb6Var4 = eb6.SELECT_DOWN;
                } else if (db6.a(jA8, db6.D) || db6.a(jA8, db6.M)) {
                    eb6Var4 = eb6.SELECT_PAGE_UP;
                } else if (db6.a(jA8, db6.E) || db6.a(jA8, db6.N)) {
                    eb6Var4 = eb6.SELECT_PAGE_DOWN;
                } else if (db6.a(jA8, db6.w) || db6.a(jA8, db6.K)) {
                    eb6Var4 = eb6Var7;
                } else if (db6.a(jA8, db6.x) || db6.a(jA8, db6.L)) {
                    eb6Var4 = eb6Var8;
                } else if (db6.a(jA8, db6.y) || db6.a(jA8, db6.O)) {
                    eb6Var4 = eb6Var12;
                }
            } else if (iC4 == 0) {
                long jA9 = ffe.a(keyEvent.getKeyCode());
                if (db6.a(jA9, db6.g) || db6.a(jA9, db6.I)) {
                    eb6Var4 = eb6.LEFT_CHAR;
                } else if (db6.a(jA9, db6.h) || db6.a(jA9, db6.J)) {
                    eb6Var4 = eb6.RIGHT_CHAR;
                } else if (db6.a(jA9, db6.e) || db6.a(jA9, db6.G)) {
                    eb6Var4 = eb6.UP;
                } else if (db6.a(jA9, db6.f) || db6.a(jA9, db6.H)) {
                    eb6Var4 = eb6.DOWN;
                } else if (db6.a(jA9, db6.i)) {
                    eb6Var4 = eb6.CENTER;
                } else if (db6.a(jA9, db6.D) || db6.a(jA9, db6.M)) {
                    eb6Var4 = eb6.PAGE_UP;
                } else if (db6.a(jA9, db6.E) || db6.a(jA9, db6.N)) {
                    eb6Var4 = eb6.PAGE_DOWN;
                } else if (db6.a(jA9, db6.w) || db6.a(jA9, db6.K)) {
                    eb6Var4 = eb6.LINE_START;
                } else if (db6.a(jA9, db6.x) || db6.a(jA9, db6.L)) {
                    eb6Var4 = eb6.LINE_END;
                } else if (db6.a(jA9, db6.s) || db6.a(jA9, db6.F)) {
                    eb6Var4 = eb6Var5;
                } else if (db6.a(jA9, db6.t)) {
                    eb6Var4 = eb6Var6;
                } else if (db6.a(jA9, db6.u)) {
                    eb6Var4 = eb6.DELETE_NEXT_CHAR;
                } else if (db6.a(jA9, db6.B)) {
                    eb6Var4 = eb6Var12;
                } else if (db6.a(jA9, db6.z)) {
                    eb6Var4 = eb6Var11;
                } else if (db6.a(jA9, db6.A)) {
                    eb6Var4 = eb6Var10;
                } else if (db6.a(jA9, db6.q)) {
                    eb6Var4 = eb6.TAB;
                }
            }
        } else if (db6.a(ffe.a(keyEvent.getKeyCode()), db6.p)) {
            eb6Var4 = eb6Var9;
        }
        return eb6Var4;
    }

    @Override // defpackage.v28
    public efc n(View view, efc efcVar) {
        ra6[] ra6VarArr = PlacesLightboxActivity.y1;
        view.getClass();
        jv5 jv5VarI = efcVar.a.i(519);
        jv5VarI.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            mn5.u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = jv5VarI.b;
        view.setLayoutParams(marginLayoutParams);
        return efcVar;
    }

    @Override // defpackage.g03
    public Object r(v7 v7Var) {
        byte b2 = 0;
        return new uk7(b2, b2);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        switch (this.a) {
            case 18:
                tu5 tu5Var = ou4.r;
                return null;
            default:
                return yee.a(task);
        }
    }

    public String toString() {
        switch (this.a) {
            case 10:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ub6(int i) {
        this.a = i;
    }

    @Override // defpackage.e28
    public int originalToTransformed(int i) {
        return i;
    }

    @Override // defpackage.e28
    public int transformedToOriginal(int i) {
        return i;
    }
}
