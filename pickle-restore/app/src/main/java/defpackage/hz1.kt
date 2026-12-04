package defpackage

data class hz1(@JvmField val a:List<*>,@JvmField val b:Int?,@JvmField val c:Int,@JvmField val d:Int,
               @JvmField val e:Boolean,@JvmField val f:Int,@JvmField val g:Double?,@JvmField val h:Boolean) {
    override fun hashCode():Int {
        var result=a.hashCode()
        for(v in listOf(b,c,d,e,f,g,h))result=result*31+(v?.hashCode()?:0)
        return result
    }
    override fun toString()="ChatFeedWindow(entries=$a, maxSeq=$b, readSeq=$c, unreadCount=$d, hasOlder=$e, peerReadSeq=$f, peerReadAt=$g, olderRowsHidden=$h)"
}
