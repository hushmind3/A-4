package defpackage;

public enum in4 {
    L(1),
    M(0),
    Q(3),
    H(2);

    public static final in4[] d;
    public final int a;

    static {
        in4 l = L;
        in4 h = H;
        d = new in4[]{l, l, h, l};
    }

    in4(int i) {
        this.a = i;
    }
}
