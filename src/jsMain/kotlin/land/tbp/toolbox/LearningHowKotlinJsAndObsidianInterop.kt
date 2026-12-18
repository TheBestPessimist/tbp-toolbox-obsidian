package land.tbp.toolbox

import land.tbp.toolbox.demostuff.otherDemoFeatures

fun TbpToolboxPlugin.setupPlugin() {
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

fun debug(plugin: TbpToolboxPlugin) {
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
