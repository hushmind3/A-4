package defpackage;

import kotlin.jvm.functions.Function1;
import android.os.Trace;
import androidx.compose.runtime.g;

// 
// Decompiled by Procyon v0.6.0
// 

public final class a25 extends fl7 implements r33, fg6, w18, hl7, ly3
{
    public final boolean C1;
    public final kotlin.jvm.functions.Function2<Object, Object, Object> D1;
    public boolean E1;
    public boolean F1;
    public final int G1;
    
    public a25(int g1, kotlin.jvm.functions.Function2<Object, Object, Object> d1, final int n) {
        boolean c1 = true;
        if ((n & 0x1) != 0x0) {
            g1 = 1;
        }
        if ((n & 0x2) != 0x0) {
            c1 = false;
        }
        if ((n & 0x4) != 0x0) {
            d1 = null;
        }
        this.C1 = c1;
        this.D1 = d1;
        this.G1 = g1;
    }
    
    public static boolean i1(final a25 a25) {
        return a25.h1(7);
    }
    
    @Override
    public final boolean P0() {
        return false;
    }
    
    @Override
    public final void T0() {
        final int ordinal = this.f1().ordinal();
        Label_0083: {
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        break Label_0083;
                    }
                    if (ordinal != 3) {
                        d21.g();
                    }
                }
                else {
                    final m15 focusOwner = ((vk)m1f.j(this)).getFocusOwner();
                    final a25 f = vi1.f(this);
                    if (f != null && f.C1) {
                        final o15 o15 = (o15)focusOwner;
                        o15.a.C();
                        o15.d.a();
                    }
                }
                return;
            }
        }
        final o15 o16 = (o15)((vk)m1f.j(this)).getFocusOwner();
        o16.d(8, true, false);
        if (this.C1) {
            o16.a.C();
        }
        o16.d.a();
    }
    
    @Override
    public final void U0() {
        if (this.f1().b()) {
            ((o15)((vk)m1f.j(this)).getFocusOwner()).d(8, true, true);
        }
    }
    
    public final boolean a1(int ordinal) {
        ordinal = ui1.k(this, ordinal).ordinal();
        if (ordinal != 0) {
            boolean b = true;
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        return false;
                    }
                    d21.g();
                    b = false;
                }
                return b;
            }
            return false;
        }
        return ui1.l(this);
    }
    
    public final void b1(final w15 w15, final w15 obj) {
        final o15 o15 = (o15)((vk)m1f.j(this)).getFocusOwner();
        final a25 h = o15.h();
        if (!w15.equals(obj)) {
            final kotlin.jvm.functions.Function2<Object, Object, Object> d1 = this.D1;
            if (d1 != null) {
                d1.invoke(w15, obj);
            }
        }
        final fl7 a = super.a;
        if (!a.B1) {
            gu5.b("visitAncestors called on an unattached node");
        }
        fl7 a2 = super.a;
        yg6 yg6 = m1f.i(this);
    Label_0441:
        while (yg6 != null) {
            if ((((fl7)yg6.T1.g).d & 0x1400) != 0x0) {
                for (fl7 e = a2; e != null; e = e.e) {
                    final int c = e.c;
                    if ((c & 0x1400) != 0x0) {
                        if (e != a && (c & 0x400) != 0x0) {
                            break Label_0441;
                        }
                        if ((c & 0x1000) != 0x0) {
                            fl7 e2 = e;
                            qr7 qr7 = null;
                            while (e2 != null) {
                                qr7 qr8;
                                if (e2 instanceof b15) {
                                    final b15 b15 = (b15)e2;
                                    if (h != o15.h()) {
                                        qr8 = qr7;
                                    }
                                    else {
                                        b15.H(obj);
                                        qr8 = qr7;
                                    }
                                }
                                else {
                                    qr8 = qr7;
                                    if ((e2.c & 0x1000) != 0x0) {
                                        qr8 = qr7;
                                        if (e2 instanceof oy3) {
                                            fl7 fl7 = ((oy3)e2).D1;
                                            int n = 0;
                                            while (fl7 != null) {
                                                oy3 oy3 = (oy3)e2;
                                                qr7 qr9 = qr7;
                                                int n2 = n;
                                                if ((fl7.c & 0x1000) != 0x0) {
                                                    n2 = n + 1;
                                                    if (n2 == 1) {
                                                        oy3 = (oy3)fl7;
                                                        qr9 = qr7;
                                                    }
                                                    else {
                                                        qr7 qr10;
                                                        if ((qr10 = qr7) == null) {
                                                            qr10 = new qr7(new fl7[16]);
                                                        }
                                                        oy3 oy4;
                                                        if ((oy4 = (oy3)e2) != null) {
                                                            qr10.b(e2);
                                                            oy4 = null;
                                                        }
                                                        qr10.b(fl7);
                                                        qr9 = qr10;
                                                        oy3 = oy4;
                                                    }
                                                }
                                                fl7 = fl7.f;
                                                e2 = oy3;
                                                qr7 = qr9;
                                                n = n2;
                                            }
                                            qr8 = qr7;
                                            if (n == 1) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                e2 = m1f.e(qr8);
                                qr7 = qr8;
                            }
                        }
                    }
                }
            }
            yg6 = yg6.w();
            if (yg6 != null) {
                final i9 t1 = yg6.T1;
                if (t1 != null) {
                    a2 = (wdb)t1.f;
                    continue;
                }
            }
            a2 = null;
        }
    }
    
    public final q15 c1() {
        final Object o = new Object();
        ((q15)o).a = true;
        final s15 b = s15.b;
        ((q15)o).b = b;
        ((q15)o).c = b;
        ((q15)o).d = b;
        ((q15)o).e = b;
        ((q15)o).f = b;
        ((q15)o).g = b;
        ((q15)o).h = b;
        ((q15)o).i = b;
        ((q15)o).j = t13.A1;
        ((q15)o).k = t13.B1;
        ((q15)o).l = gr2.X;
        final int g1 = this.G1;
        int a;
        if (g1 == 1) {
            a = 1;
        }
        else if (g1 == 0) {
            int n;
            if (((vu5)((jra)((xu5)uxe.d(this, w33.m)).a).getValue()).a == 1) {
                n = 1;
            }
            else {
                n = 0;
            }
            a = (n ^ 0x1);
        }
        else {
            if (g1 != 2) {
                in3.j("Unknown Focusability");
                return null;
            }
            a = 0;
        }
        ((q15)o).a = (a != 0);
        final fl7 a2 = super.a;
        if (!a2.B1) {
            gu5.b("visitAncestors called on an unattached node");
        }
        fl7 a3 = super.a;
        yg6 yg6 = m1f.i(this);
    Label_0566:
        while (yg6 != null) {
            if ((((fl7)yg6.T1.g).d & 0xC00) != 0x0) {
                for (fl7 e = a3; e != null; e = e.e) {
                    final int c = e.c;
                    if ((c & 0xC00) != 0x0) {
                        if (e != a2 && (c & 0x400) != 0x0) {
                            break Label_0566;
                        }
                        if ((c & 0x800) != 0x0) {
                            qr7 qr7 = null;
                            fl7 e2 = e;
                            while (e2 != null) {
                                qr7 qr8;
                                if (e2 instanceof r15) {
                                    ((r15)e2).F((p15)o);
                                    qr8 = qr7;
                                }
                                else {
                                    qr8 = qr7;
                                    if ((e2.c & 0x800) != 0x0) {
                                        qr8 = qr7;
                                        if (e2 instanceof oy3) {
                                            fl7 fl7 = ((oy3)e2).D1;
                                            int n2 = 0;
                                            while (fl7 != null) {
                                                fl7 fl8 = e2;
                                                qr7 qr9 = qr7;
                                                int n3 = n2;
                                                if ((fl7.c & 0x800) != 0x0) {
                                                    n3 = n2 + 1;
                                                    if (n3 == 1) {
                                                        fl8 = fl7;
                                                        qr9 = qr7;
                                                    }
                                                    else {
                                                        qr7 qr10;
                                                        if ((qr10 = qr7) == null) {
                                                            qr10 = new qr7(new fl7[16]);
                                                        }
                                                        oy3 oy3;
                                                        if ((oy3 = (oy3)e2) != null) {
                                                            qr10.b(e2);
                                                            oy3 = null;
                                                        }
                                                        qr10.b(fl7);
                                                        qr9 = qr10;
                                                        fl8 = oy3;
                                                    }
                                                }
                                                fl7 = fl7.f;
                                                e2 = fl8;
                                                qr7 = qr9;
                                                n2 = n3;
                                            }
                                            qr8 = qr7;
                                            if (n2 == 1) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                e2 = m1f.e(qr8);
                                qr7 = qr8;
                            }
                        }
                    }
                }
            }
            yg6 = yg6.w();
            if (yg6 != null) {
                final i9 t1 = yg6.T1;
                if (t1 != null) {
                    a3 = (wdb)t1.f;
                    continue;
                }
            }
            a3 = null;
        }
        return (q15)o;
    }
    
    public final q69 d1(final hg6 hg6) {
        final q69 l = this.c1().l;
        if (l != gr2.X) {
            if (hg6 == null) {
                return l;
            }
            return l.k(hg6.J(m1f.h(this), 0L));
        }
        else {
            if (hg6 != null) {
                return hg6.M(m1f.h(this), false);
            }
            return k7f.b(0L, s8e.b(m1f.h(this).c));
        }
    }
    
    public final lj6 e1() {
        if (!super.a.B1) {
            gu5.b("visitAncestors called on an unattached node");
        }
        fl7 fl7 = super.a.e;
        yg6 yg6 = m1f.i(this);
    Label_0279:
        while (yg6 != null) {
            if ((((fl7)yg6.T1.g).d & 0x800020) != 0x0) {
                while (fl7 != null) {
                    final int c = fl7.c;
                    if ((c & 0x800020) != 0x0) {
                        if ((0x800000 & c) != 0x0) {
                            fl7 fl8;
                            if (fl7 instanceof lj6) {
                                fl8 = fl7;
                            }
                            else if (fl7 instanceof oy3) {
                                fl7 fl9 = ((oy3)fl7).D1;
                                lj6 lj6 = null;
                                while (true) {
                                    fl8 = lj6;
                                    if (fl9 == null) {
                                        break;
                                    }
                                    if (fl9 instanceof lj6) {
                                        lj6 = (lj6)fl9;
                                    }
                                    fl9 = fl9.f;
                                }
                            }
                            else {
                                fl8 = null;
                            }
                            final lj6 lj7 = (lj6)fl8;
                            if (lj7 != null) {
                                return lj7;
                            }
                            break Label_0279;
                        }
                        else if ((c & 0x20) != 0x0) {
                            Object o;
                            if (fl7 instanceof hl7) {
                                o = fl7;
                            }
                            else if (fl7 instanceof oy3) {
                                fl7 fl10 = ((oy3)fl7).D1;
                                hl7 hl7 = null;
                                while (true) {
                                    o = hl7;
                                    if (fl10 == null) {
                                        break;
                                    }
                                    if (fl10 instanceof hl7) {
                                        hl7 = (hl7)fl10;
                                    }
                                    fl10 = fl10.f;
                                }
                            }
                            else {
                                o = null;
                            }
                            final hl7 hl8 = (hl7)o;
                            if (hl8 != null) {
                                hl8.b0();
                            }
                        }
                    }
                    fl7 = fl7.e;
                }
            }
            yg6 = yg6.w();
            if (yg6 != null) {
                final i9 t1 = yg6.T1;
                if (t1 != null) {
                    fl7 = (wdb)t1.f;
                    continue;
                }
            }
            fl7 = null;
        }
        return null;
    }
    
    public final w15 f1() {
        final boolean b1 = super.B1;
        final w15 c = w15.c;
        if (!b1) {
            return c;
        }
        final a25 h = ((o15)((vk)m1f.j(this)).getFocusOwner()).h();
        if (h == null) {
            return c;
        }
        if (this == h) {
            return w15.a;
        }
        if (h.B1) {
            if (!h.a.B1) {
                gu5.b("visitAncestors called on an unattached node");
            }
            fl7 e = h.a.e;
            yg6 yg6 = m1f.i(h);
            while (yg6 != null) {
                if ((((fl7)yg6.T1.g).d & 0x400) != 0x0) {
                    for (fl7 e2 = e; e2 != null; e2 = e2.e) {
                        if ((e2.c & 0x400) != 0x0) {
                            fl7 e3 = e2;
                            qr7 qr7 = null;
                            while (e3 != null) {
                                qr7 qr8;
                                if (e3 instanceof a25) {
                                    qr8 = qr7;
                                    if (this == e3) {
                                        return w15.b;
                                    }
                                }
                                else {
                                    qr8 = qr7;
                                    if ((e3.c & 0x400) != 0x0) {
                                        qr8 = qr7;
                                        if (e3 instanceof oy3) {
                                            fl7 fl7 = ((oy3)e3).D1;
                                            int n = 0;
                                            while (fl7 != null) {
                                                oy3 oy3 = (oy3)e3;
                                                qr7 qr9 = qr7;
                                                int n2 = n;
                                                if ((fl7.c & 0x400) != 0x0) {
                                                    n2 = n + 1;
                                                    if (n2 == 1) {
                                                        oy3 = (oy3)fl7;
                                                        qr9 = qr7;
                                                    }
                                                    else {
                                                        qr7 qr10;
                                                        if ((qr10 = qr7) == null) {
                                                            qr10 = new qr7(new fl7[16]);
                                                        }
                                                        oy3 oy4;
                                                        if ((oy4 = (oy3)e3) != null) {
                                                            qr10.b(e3);
                                                            oy4 = null;
                                                        }
                                                        qr10.b(fl7);
                                                        qr9 = qr10;
                                                        oy3 = oy4;
                                                    }
                                                }
                                                fl7 = fl7.f;
                                                e3 = oy3;
                                                qr7 = qr9;
                                                n = n2;
                                            }
                                            qr8 = qr7;
                                            if (n == 1) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                e3 = m1f.e(qr8);
                                qr7 = qr8;
                            }
                        }
                    }
                }
                yg6 = yg6.w();
                if (yg6 != null) {
                    final i9 t1 = yg6.T1;
                    if (t1 != null) {
                        e = (wdb)t1.f;
                        continue;
                    }
                }
                e = null;
            }
        }
        return c;
    }
    
    public final void g1() {
        final int ordinal = this.f1().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return;
                }
                d21.g();
                return;
            }
        }
        final Object o = new Object();
        g0f.h(this, new nk(17, o, this));
        final Object a = ((z79)o).a;
        if (a == null) {
            x16.j("focusProperties");
            throw null;
        }
        if (!((p15)a).b()) {
            ((o15)((vk)m1f.j(this)).getFocusOwner()).b(true);
        }
    }
    
    public final boolean h1(final int n) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            if (this.c1().a) {
                return this.a1(n);
            }
            return qpe.e(this, n, new sk(n, 4));
        }
        finally {
            Trace.endSection();
        }
    }
    
    @Override
    public final void n(final hg6 hg6) {
    }
    
    @Override
    public final void r0() {
        this.g1();
    }
}
