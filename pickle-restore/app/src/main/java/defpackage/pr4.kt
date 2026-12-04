package defpackage
import kotlinx.serialization.json.*
import java.util.Locale
import kotlin.math.*

object pr4 {
    @JvmField val a=setOf(9,10,11,12,13,32,133,160,5760,8192,8193,8194,8195,8196,8197,8198,8199,8200,8201,8202,8203,8232,8233,8239,8287,12288)
    @JvmField val b=setOf("<","<=",">",">=")

    @JvmStatic fun a(value: JsonElement,index: Long): JsonElement? {
        if(value is JsonArray) return if(index>=0 && index<value.size) value[index.toInt()] else null
        val text=r5f.g(value) ?: return null
        if(index<0 || index>=text.codePointCount(0,text.length)) return null
        return JsonPrimitive(String(intArrayOf(text.codePointAt(text.offsetByCodePoints(0,index.toInt()))),0,1))
    }
    @JvmStatic fun b(expression: qw2,context: or4): JsonElement=when(expression) {
        is nw2 -> expression.a
        is pw2 -> {
            val path = expression.a
            if (path.any { it is qf8 }) context.a(ArrayList(path.map { if (it is qf8) uf8(b(it.a,context)) else it }))
            else context.a(path)
        }
        is ow2 -> JsonPrimitive(!e(b(expression.a,context)))
        is iw2 -> b(if(e(b(expression.a,context))) expression.b else expression.c,context)
        is jw2 -> JsonPrimitive(buildString {
            for(part in expression.a) when(part) {
                is lw2 -> append(part.a)
                is kw2 -> append(d(b(part.a,context)))
                else -> throw NoWhenBranchMatchedException()
            }
        })
        is hw2 -> binary(expression,context)
        else -> throw NoWhenBranchMatchedException()
    }
    private fun binary(node: hw2,context: or4): JsonElement {
        val op=node.a; val left=b(node.b,context)
        when(op) {
            "&&" -> return JsonPrimitive(e(left) && e(b(node.c,context)))
            "||" -> return JsonPrimitive(e(left) || e(b(node.c,context)))
            "??" -> return if(left===JsonNull) b(node.c,context) else left
        }
        val right=b(node.c,context)
        when(op) {
            "==" -> return JsonPrimitive(f(left,right))
            "!=" -> return JsonPrimitive(!f(left,right))
            "in" -> return JsonPrimitive((right as? JsonArray)?.any { f(left,it) } == true)
            "+" -> if(r5f.g(left)!=null || r5f.g(right)!=null) return JsonPrimitive(d(left)+d(right))
        }
        val x=r5f.e(left); val y=r5f.e(right)
        if(x==null || y==null) return if(op in b) JsonPrimitive(false) else JsonNull
        return when(op) {
            "+" -> JsonPrimitive(x+y)
            "-" -> JsonPrimitive(x-y)
            "*" -> JsonPrimitive(x*y)
            "/" -> if(y==0.0) JsonNull else JsonPrimitive(x/y)
            "%" -> if(y==0.0 || abs(y)>Double.MAX_VALUE || !(abs(x/y)<=Double.MAX_VALUE)) JsonNull
                else JsonPrimitive(x-y*(if(x/y<0) ceil(x/y) else floor(x/y)))
            "<" -> JsonPrimitive(x<y)
            "<=" -> JsonPrimitive(x<=y)
            ">" -> JsonPrimitive(x>y)
            ">=" -> JsonPrimitive(x>=y)
            else -> JsonNull
        }
    }
    @JvmStatic fun c(path: ArrayList<wf8>,root: JsonElement,start: Int): JsonElement {
        var current=root
        for(i in start until path.size) when(val segment=path[i]) {
            is qf8 -> return JsonNull
            is rf8 -> current=a(current,segment.a) ?: return JsonNull
            is uf8 -> {
                val n=r5f.e(segment.a)?.takeIf { it.isFinite() && it==Math.rint(it) && abs(it)<1e15 }?.toLong()
                current=when(val v=current) {
                    is JsonObject -> v[r5f.g(segment.a) ?: n?.toString() ?: return JsonNull] ?: return JsonNull
                    else -> if(n!=null && (v is JsonArray || r5f.g(v)!=null)) a(v,n) ?: return JsonNull else return JsonNull
                }
            }
            is sf8 -> {
                val key=segment.a; val str=r5f.g(current); val value=current
                current=when {
                    key=="length" && value is JsonArray -> JsonPrimitive(value.size.toDouble())
                    key=="length" && str!=null -> JsonPrimitive(str.codePointCount(0,str.length).toDouble())
                    key=="line_count" && str!=null -> JsonPrimitive((str.count { it=='\n' }+1).toDouble())
                    key=="trim" && str!=null -> {
                        val points=str.codePoints().toArray()
                        var lo=0; var hi=points.size
                        while(lo<hi && points[lo] in a) lo++
                        while(hi>lo && points[hi-1] in a) hi--
                        JsonPrimitive(String(points,lo,hi-lo))
                    }
                    else -> (value as? JsonObject)?.get(key) ?: return JsonNull
                }
            }
            else -> throw NoWhenBranchMatchedException()
        }
        return current
    }
    @JvmStatic fun d(value: JsonElement): String {
        r5f.g(value)?.let { return it }
        val x=r5f.e(value) ?: return r5f.d(value)?.toString() ?: ""
        if(x.isFinite() && x==Math.rint(x) && abs(x)<1e15) return x.toLong().toString()
        if(x.isNaN()) return "nan"
        if(x.isInfinite()) return if(x>0) "inf" else "-inf"
        if(x==0.0) return if(1.0/x<0) "-0.0" else "0.0"
        var sci=""
        for(n in 1..17) {
            sci=String.format(Locale.ROOT,"%.${n-1}e",x)
            if(sci.toDouble()==x) break
        }
        val sign=if(sci.startsWith('-')) "-" else ""
        val positive=sci.removePrefix("-")
        val exp=positive.substringAfter('e').toInt()
        val digits=positive.substringBefore('e').replace(".","").trimEnd('0').ifEmpty { "0" }
        if(exp>=-4 && exp<16) {
            if(exp<0) return sign+"0."+"0".repeat(-exp-1)+digits
            val cut=exp+1
            return sign+digits.take(cut).padEnd(cut,'0')+"."+digits.drop(cut).ifEmpty { "0" }
        }
        return sign+digits.first()+(if(digits.length==1) "" else "."+digits.drop(1))+"e"+String.format(Locale.ROOT,"%+03d",exp)
    }
    @JvmStatic fun e(value: JsonElement)=r5f.d(value)==true
    @JvmStatic fun f(left: JsonElement,right: JsonElement): Boolean {
        if(left===JsonNull || right===JsonNull) return left===JsonNull && right===JsonNull
        val lb=r5f.d(left); val rb=r5f.d(right)
        if(lb!=null || rb!=null) return lb!=null && rb!=null && lb==rb
        val ln=r5f.e(left); val rn=r5f.e(right)
        if(ln!=null && rn!=null) return ln.toDouble()==rn.toDouble()
        val ls=r5f.g(left); val rs=r5f.g(right)
        return ls!=null && rs!=null && ls==rs
    }
}
