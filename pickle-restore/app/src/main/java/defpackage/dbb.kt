package defpackage

/**
 * API head selected when dispatching account data actions.
 */
public enum class dbb {
    VAULT,
    BUBBLES,
    PROFILE,
    ACTIONS;

    public companion object {
        @JvmField
        public val a: dbb = VAULT

        @JvmField
        public val b: dbb = BUBBLES

        @JvmField
        public val c: dbb = PROFILE

        @JvmField
        public val d: dbb = ACTIONS
    }
}
