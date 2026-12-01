package com.dominion.mobile.data.harness

import com.dominion.mobile.data.model.MemoryItem
import org.junit.Assert.*
import org.junit.Test

class MobileRuntimeModulesTest {
    @Test fun injectedRankerCannotSeeOrReturnIneligibleRecords() {
        val valid=(1..6).map{MemoryItem("$it","p","note $it")}
        val items=valid+listOf(MemoryItem("other","q","secret"),
            MemoryItem("blocked","p","hidden",retrievalEligible=false),
            MemoryItem("remote","p","remote",serverBacked=true))
        val modules=MobileRuntimeModules(memory=MemoryRanker{candidates,query->
            assertEquals(valid,candidates)
            assertEquals(300,query.length)
            listOf("other","blocked","remote","6","6","5","4","3","2")
        })
        assertEquals(listOf("6","5","4","3"),modules.recall(items,"p","x".repeat(310)).map{it.id})
    }

    @Test fun defaultRankerKeepsOldMemoryAndReplacementKeepsOriginals() {
        val old=MemoryItem("old","p","제주도 여행 예약",1)
        val items=(2L..300L).map{MemoryItem("n$it","p","업무 기록 $it",it)}+old
        assertEquals(listOf(old),MobileRuntimeModules().recall(items,"p","제주도여행"))
        assertEquals(listOf(old),MobileRuntimeModules(memory=MemoryRanker{_,_->listOf("old")}).recall(items,"p","anything"))
        assertEquals(300,items.size)
    }
}
