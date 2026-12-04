package defpackage

// a56/c56/q46: original glyph, material and colour IDs and palette.
enum class a56(@JvmField val a: String) {
    Giyeok("giyeok"), Nieun("nieun"), Digeut("digeut"), Rieul("rieul"), Mieum("mieum"), Bieup("bieup"), Siot("siot"), Ieung("ieung"), Jieut("jieut"), Chieut("chieut"), Kieuk("kieuk"), Tieut("tieut"), Pieup("pieup"), Hieut("hieut");
    fun a(): b56 = i56.c.value.a.getValue(this)
    fun b(material: c56): wy4 {
        val rgb = palette[material.ordinal][ordinal]
        return wy4(((rgb shr 16) and 255)/255f, ((rgb shr 8) and 255)/255f, (rgb and 255)/255f)
    }
    companion object {
        @JvmField val F1 = values().asList()
        @JvmStatic fun fromId(id: String?): a56 = F1.firstOrNull { it.a == id } ?: Pieup
        private val palette = arrayOf(
            intArrayOf(16459520,16415232,16438528,7790080,45813,28153,12714224,15115257,15990922,16429776,15127969,5763029,52518,11584244),
            intArrayOf(15275264,15888640,16106752,8900096,634864,30451,12910831,15116018,15936136,16363728,15390887,6942425,52796,11518450),
            intArrayOf(15930624,16084736,16370176,7917059,1678576,25842,12714216,14854641,15925381,16363732,14995875,7399640,49960,10597616),
            intArrayOf(16267520,16286976,16310272,7922176,46839,29943,12779765,14918135,15925398,16299737,16244133,6156765,53559,11782390),
            intArrayOf(15474688,15820544,16238080,6866432,41189,27630,11337945,14330343,15402108,16234446,15389606,6219474,51003,11387120),
            intArrayOf(15949140,16031265,15851360,9951364,6664432,3116532,14182128,14856946,15951026,15972309,14933703,9038563,3660418,12242418),
            intArrayOf(15544832,15694848,15650304,9029926,5617134,30195,12199397,14659568,15546502,16037329,14864032,8838863,44842,11714796),
            intArrayOf(14562614,15240238,15258212,11385153,7055588,2983395,11614667,13936355,14569838,15313080,14469534,8117457,4896512,11254762),
            intArrayOf(15728640,16147456,16432384,6211072,38899,24821,12124394,14523633,15663229,16232387,15125919,6089178,47415,10994680),
            intArrayOf(15351850,15434240,15711488,10077469,5872344,3571426,12134607,14328032,15084156,15706556,14928801,8381396,1948975,11451111),
            intArrayOf(14230557,15494912,15711744,5810688,41183,23775,11079892,13539553,13966204,15378369,14205860,5298126,45631,10597351),
            intArrayOf(16201771,16415488,16504064,5232384,44277,26357,12124396,14655987,15728787,16364756,15128750,5566422,52027,11321588)
        )
    }
}
enum class c56(@JvmField val a: String) {
    Basic("basic"), Jelly("jelly"), Fur("fur"), Glow("glow"), Clay("clay"), Ice("ice"), Gem("gem"), Icecream("icecream"), Knit("knit"), Donut("donut"), Metal("metal"), Balloon("balloon");
    fun a(glyph: a56) = "jaum-cell-$a-${glyph.a}-relight"
    fun b(glyph: a56) = "jaum-cell-$a-${glyph.a}"
    companion object {
        @JvmField val f = values().asList()
        @JvmStatic fun fromId(id: String?): c56 = f.firstOrNull { it.a == id } ?: Basic
    }
}
enum class q46(@JvmField val a: String) {
    Red("red"), Orange("orange"), Yellow("yellow"), Green("green"), Sky("sky"), Blue("blue"), Purple("purple"), Lilac("lilac"), Pink("pink"), Lightpink("lightpink"), Beige("beige"), Mint("mint"), Grass("grass"), Lightblue("lightblue");
    fun a(): a56 = a56.F1[ordinal]
    companion object {
        @JvmField val e = values().asList()
        @JvmStatic fun fromId(id: String): q46? = if(id == "rose") Lightpink else e.firstOrNull { it.a == id }
    }
}
class y56(f: Float,f2: Float,f3: Float,f4: Float,f5: Float,f6: Float,@JvmField val h: xy4,@JvmField val i: xy4,mask: Int) {
    @JvmField val a = if(mask and 2 != 0) .5f else .42f
    @JvmField val b = f
    @JvmField val c = f2
    @JvmField val d = f3
    @JvmField val e = f4
    @JvmField val f = f5
    @JvmField val g = if(mask and 128 != 0) .55f else f6
    @JvmField val j = xy4.e
    override fun equals(other: Any?): Boolean = this === other || (other is y56 && a.compareTo(other.a)==0 && b.compareTo(other.b)==0 && c.compareTo(other.c)==0 && d.compareTo(other.d)==0 && e.compareTo(other.e)==0 && f.compareTo(other.f)==0 && g.compareTo(other.g)==0 && h==other.h && i==other.i && j==other.j)
    override fun hashCode(): Int = listOf(1f,a,b,c,d,e,f,g,.07f,h,i,j,1f).fold(0){ acc,v -> acc*31+v.hashCode() }
    override fun toString() = "JaumSurface(inflate=1.0, profile=$a, groundOcclusion=$b, specular=$c, rim=$d, rimWhiteness=$e, diffuse=$f, occlusion=$g, occlusionRadius=0.07, detail0=$h, detail1=$i, detail2=$j, opacity=1.0)"
}
class v36(glyph: String?, material: String?, color: String) {
    @JvmField val a = a56.fromId(glyph)
    @JvmField val b = c56.fromId(material)
    @JvmField val c = q46.fromId(color)
    @JvmField val d: y56 = surface(b)
    @JvmField val e = (c?.a() ?: a).b(b)
    fun a(): String {
        val rgb = listOf(e.a,e.b,e.c).joinToString(".") { Math.round(it*255f).toString() }
        return "${a.a}|${b.a}|$rgb|${c?.a ?: ""}|${d.hashCode()}|1.0"
    }
    override fun equals(other: Any?) = this === other || (other is v36 && a===other.a && b===other.b && c===other.c)
    override fun hashCode() = ((a.hashCode()*31+b.hashCode())*31+(c?.hashCode()?:0))*31+1f.hashCode()
    override fun toString() = "JaumAppearance(glyph=$a, material=$b, color=$c, shadowOpacity=1.0)"
    companion object {
        private fun surface(m: c56): y56 {
            val z=xy4.e
            return when(m){
                c56.Basic -> y56(0f,.9f,1f,.6f,1f,0f,z,z,6403)
                c56.Jelly -> y56(.15f,.9f,1f,.7f,.92f,0f,z,z,6529)
                c56.Fur -> y56(.3f,1f,1f,.5f,1f,0f,z,z,6531)
                c56.Glow -> y56(.12f,1f,1f,.3f,.9f,0f,xy4(.1f,0f,0f,.12f),xy4(2.6f,.5f,.3f,0f),6531)
                c56.Clay -> y56(.3f,.55f,1f,.6f,1.07f,0f,z,z,6531)
                c56.Ice -> y56(.2f,1.1f,1f,.95f,.93f,0f,xy4(.35f,.7f,40f,1.5f),z,6531)
                c56.Gem -> y56(0f,1f,1f,.5f,1.05f,.3f,xy4(.45f,.5f,12f,2f),z,6403)
                c56.Icecream -> y56(.3f,.5f,0f,.6f,1.24f,0f,z,z,6531)
                c56.Knit -> y56(.3f,1f,1f,.5f,1.06f,0f,z,z,6531)
                c56.Donut -> y56(.3f,1.2f,1f,.6f,.93f,0f,xy4(.2f,.6f,30f,.5f),z,6531)
                c56.Metal -> y56(0f,1.3f,1f,.6f,.9f,0f,xy4(.3f,0f,0f,0f),z,6403)
                c56.Balloon -> y56(0f,.8f,1f,.6f,1.04f,0f,z,z,6403)
            }
        }
    }
}
