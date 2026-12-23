package land.tbp.toolbox.obsidian

import land.tbp.toolbox.obsidian.demostuff.otherDemoFeatures

fun TbpToolboxForObsidianPlugin.setupPlugin() {
    // Add command to cycle view mode: Source → Preview → ReadOnly and backwards
    addCommand(cycleViewStateForwardCommand(app))
    addCommand(cycleViewStateBackwardCommand(app))
    addCommand(copyToClipboardForMicroshitsoftFecesCommand(app))


    registerEvent(pinFileOnTabChange(app))

    // Add settings tab
    otherDemoFeatures(app, this)

    debug(this)
}

// interface MyPluginSettings {
//     var mySetting: String
// }

// class DefaultSettings : MyPluginSettings {
//     override var mySetting: String = "default"
// }

fun debug(plugin: TbpToolboxForObsidianPlugin) {
    plugin.addRibbonIcon(
        "dice",
        "Print leaf types",
    )
    {
        plugin.app.workspace.iterateAllLeaves {leaf ->
            console.log(leaf)
            console.log(leaf.getViewState().type);

        }
    }
}
