package com.sportmate.desktop.domain.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class PageRequestBoTest {
    @Test
    fun defaultsFollowBackendContract() {
        assertEquals(0, PageRequestBo().page)
        assertEquals(50, PageRequestBo().size)
    }

    @Test
    fun rejectsPageOrSizeOutsideContract() {
        assertFailsWith<IllegalArgumentException> { PageRequestBo(page = -1) }
        assertFailsWith<IllegalArgumentException> { PageRequestBo(size = 0) }
        assertFailsWith<IllegalArgumentException> { PageRequestBo(size = 101) }
    }
}
