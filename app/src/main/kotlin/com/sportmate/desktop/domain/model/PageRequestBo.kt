package com.sportmate.desktop.domain.model

import com.sportmate.desktop.core.constant.PageConstant

internal data class PageRequestBo(
    val page: Int = PageConstant.FIRST_PAGE,
    val size: Int = PageConstant.DEFAULT_SIZE,
) {
    init {
        require(page >= PageConstant.FIRST_PAGE)
        require(size in PageConstant.MIN_SIZE..PageConstant.MAX_SIZE)
    }
}
