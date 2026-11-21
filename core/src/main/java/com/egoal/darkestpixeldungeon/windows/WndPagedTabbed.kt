package com.egoal.darkestpixeldungeon.windows

import com.egoal.darkestpixeldungeon.ui.IconButton
import com.egoal.darkestpixeldungeon.ui.Icons
import com.watabou.input.ScrollEvent
import com.watabou.noosa.Game
import com.watabou.noosa.Image
import com.watabou.utils.Signal
import kotlin.math.floor

/**
 * A [WndTabbed] whose bottom tab strip automatically paginates with left/right
 * arrow buttons and mouse-wheel scrolling when tabs exceed the available width.
 */
open class WndPagedTabbed : WndTabbed() {

    protected var page = 0
        private set

    private var cameraWidened = false

    private val arrowLeft: ArrowButton
    private val arrowRight: ArrowButton

    private val scrollListener = Signal.Listener<ScrollEvent> { event ->
        if (isActive() && pageCount() > 1 && overStrip(event.pos.x, event.pos.y)) {
            turnPage(if (event.amount < 0) 1 else -1)
            true
        } else {
            false
        }
    }

    init {
        arrowLeft = object : ArrowButton(Image().apply {
            flipHorizontal = true
            copy(Icons.get(Icons.ARROW_RIGHT))
        }) {
            override fun onClick() {
                turnPage(-1)
            }
        }
        arrowLeft.visible = false
        arrowLeft.active = false
        add(arrowLeft)

        arrowRight = object : ArrowButton(Icons.get(Icons.ARROW_RIGHT)) {
            override fun onClick() {
                turnPage(1)
            }
        }
        arrowRight.visible = false
        arrowRight.active = false
        add(arrowRight)

        ScrollEvent.addScrollListener(scrollListener)
    }

    override fun layoutTabs() {
        if (tabs.isEmpty()) {
            arrowLeft.visible = false
            arrowLeft.active = false
            arrowRight.visible = false
            arrowRight.active = false
            return
        }

        val pages = pageCount()
        val paged = pages > 1
        arrowLeft.visible = paged
        arrowLeft.active = paged
        arrowRight.visible = paged
        arrowRight.active = paged

        if (!paged) {
            for (tab in tabs) {
                tab.visible = true
            }
            super.layoutTabs()
            return
        }

        ensureCameraWidened()

        val left = -chrome.marginLeft().toFloat()
        val strip = stripWidth()
        val stripHeight = tabHeight().toFloat()

        page = page.coerceIn(0, pages - 1)

        arrowLeft.setRect(left - ARROW_WIDTH, height.toFloat(), ARROW_WIDTH, stripHeight)
        arrowRight.setRect(left + strip, height.toFloat(), ARROW_WIDTH, stripHeight)
        arrowLeft.dimmed(page == 0)
        arrowRight.dimmed(page >= pages - 1)

        // The last page slides back to keep a full row instead of leaving a stub.
        val perPage = tabPageSize()
        val first = pageStart(page)
        val count = minOf(perPage, tabs.size - first)
        val tabWidth = floor(strip / perPage)
        val rowLeft = left + floor((strip - tabWidth * count) / 2f)

        for ((i, tab) in tabs.withIndex()) {
            val onPage = i >= first && i < first + count
            tab.visible = onPage
            if (onPage) {
                tab.setSize(tabWidth, stripHeight)
                tab.setPos(rowLeft + (i - first) * tabWidth, height.toFloat())
            }
        }
    }

    /** Switches to the page that contains [tab] and re-lays out the tab strip. */
    protected fun focusPageOf(tab: Tab?) {
        val index = if (tab != null) tabs.indexOf(tab) else -1
        if (index >= 0) {
            page = pageOf(index)
        }
        layoutTabs()
    }

    /** Switches to the page that contains tab [index]. */
    protected fun pageOf(index: Int): Int = (index / tabPageSize()).coerceIn(0, pageCount() - 1)

    private fun stripWidth(): Float = (width + chrome.marginHor()).toFloat()

    private fun tabPageSize(): Int {
        if (tabs.isEmpty()) return 1

        val fit = maxOf(1, floor(stripWidth() / MIN_TAB_WIDTH).toInt())
        return minOf(tabs.size, fit)
    }

    private fun pageCount(): Int = (tabs.size + tabPageSize() - 1) / tabPageSize()

    private fun pageStart(p: Int): Int {
        val perPage = tabPageSize()
        return minOf(p * perPage, tabs.size - perPage).coerceAtLeast(0)
    }

    private fun turnPage(delta: Int) {
        val next = (page + delta).coerceIn(0, pageCount() - 1)
        if (next == page) return

        page = next
        layoutTabs()
    }

    private fun overStrip(x: Float, y: Float): Boolean {
        val cam = camera() ?: return false
        val p = cam.screenToCamera(x.toInt(), y.toInt())

        return p.x >= -chrome.marginLeft() && p.x < width + chrome.marginRight() &&
                p.y >= height && p.y < height + tabHeight()
    }

    private fun ensureCameraWidened() {
        if (cameraWidened) return
        val cam = camera ?: return

        // The arrows sit outside the frame, past the camera's own scissor, so
        // the camera is widened by an arrow on either side to take them in.
        cam.scroll.x = -chrome.marginLeft().toFloat() - ARROW_WIDTH
        cam.resize(cam.width + (ARROW_WIDTH * 2).toInt(), cam.height)
        cam.x = ((Game.width - cam.screenWidth()) / 2f).toInt()
        shadow.boxRect(cam.x / cam.zoom + ARROW_WIDTH, cam.y / cam.zoom,
                chrome.width(), chrome.height())
        cameraWidened = true
    }

    override fun resize(w: Int, h: Int) {
        cameraWidened = false
        super.resize(w, h)

        if (tabs.isNotEmpty()) layoutTabs()
    }

    override fun destroy() {
        ScrollEvent.removeScrollListener(scrollListener)

        super.destroy()
    }

    private open class ArrowButton(private val arrow: Image) : IconButton(arrow) {

        private var dim = false

        fun dimmed(value: Boolean) {
            dim = value
            applyDim()
        }

        override fun onTouchDown() {
            if (!dim) super.onTouchDown()
        }

        override fun onTouchUp() {
            super.onTouchUp()
            applyDim()
        }

        private fun applyDim() {
            arrow.am = if (dim) ARROW_DIM else 1f
        }
    }

    companion object {
        private const val ARROW_WIDTH = 13f
        private const val MIN_TAB_WIDTH = 21f
        private const val ARROW_DIM = 0.35f
    }
}
