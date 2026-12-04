package defpackage

/**
 * Original: src/sources/defpackage/sy.java (574 lines),
 * apktool/smali_classes2/sy.smali.
 *
 * R8 synthetic Function1 dispatcher. It is app-owned (all 30 cases read app
 * state), not a library class.
 *
 * Restored here: the synthetic `(int)` constructor and the public `a` index
 * field, because that is all the active sources use today. jva.kt:43 declares
 * the only active reference (a constructor parameter of type sy); no active
 * file calls invoke().
 *
 * Not restored: invoke()'s 30-case body. Restoring it now would add unresolved
 * references to app classes that are still missing from the active source set:
 * c73, f00, f86, ui2, fq1, x16, fsa, sa3, ta3, kt7, jt7, ra3, it7, d21, ksa,
 * lsa, iv0, k4b, nd0, cx6, v0b. The Java body and Smali are
 * unchanged in the original dump and can be added once those dependencies are
 * restored and a caller appears.
 *
 * Because invoke() is absent, this restoration deliberately does not declare
 * `: Function1` yet; declaring the supertype without a faithful invoke() body
 * would require a stub, which is forbidden.
 */
class sy(
    @JvmField val a: Int,
)
