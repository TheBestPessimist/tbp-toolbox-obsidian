package land.tbp.toolbox.obsidian.demostuff

import land.tbp.toolbox.obsidian.empty
import land.tbp.toolbox.obsidian.setText
import obsidian.App
import obsidian.Modal

/**
 * Sample Modal dialog - pure Kotlin implementation
 */
class SampleModal(app: App) : Modal(app) {
    override fun onOpen() {
        contentEl.setText("Woah!")
    }

    override fun onClose() {
        contentEl.empty()
    }
}
