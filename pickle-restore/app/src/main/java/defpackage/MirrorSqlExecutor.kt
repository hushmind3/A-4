package defpackage

/**
 * Original ux8.a SQL execution and iad.i AutoCloseable suppression contracts.
 * These belong to the mirror store even though R8 merged them into SDK classes.
 */
object MirrorSqlExecutor {
    @JvmStatic fun closeFinally(resource: AutoCloseable?, failure: Throwable?) {
        if (resource == null) return
        if (failure == null) {
            resource.close()
            return
        }
        try {
            resource.close()
        } catch (closing: Throwable) {
            if (failure !== closing) failure.addSuppressed(closing)
        }
    }

    @JvmStatic fun execute(database: bo9, sql: String) {
        val cursor = database.t0(sql)
        var failure: Throwable? = null
        try {
            cursor.p0()
        } catch (error: Throwable) {
            failure = error
            throw error
        } finally {
            closeFinally(cursor, failure)
        }
    }
}
