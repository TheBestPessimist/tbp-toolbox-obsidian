package land.tbp.toolbox.obsidian

import obsidian.App
import obsidian.Command
import obsidian.Notice
import obsidian.commands

/**
 * MIsroshitsoft Feces doesn't support Markdown in any way a human could consider 'sane'. So we have to give it HTML instead.
 * The plugin [Format Convert Copy](https://github.com/shallow-products/obsidian-format-convert-copy) already converts the note or the selection into HTML for Teams. This command runs its conversion command.
 */
private const val FORMAT_CONVERT_COPY_TEAMS_COMMAND_ID = "format-convert-copy:convert-teams"

fun copyToClipboardForMicroshitsoftFecesCommand(app: App): Command = jso {
    id = "copy-to-clipboard-for-microshitsoft-feces"
    name = "Copy to Clipboard for Microshitsoft Feces"
    callback = fun() {
        val isExecuted = app.commands.executeCommandById(FORMAT_CONVERT_COPY_TEAMS_COMMAND_ID)
        if (!isExecuted) {
            Notice("Could not run $FORMAT_CONVERT_COPY_TEAMS_COMMAND_ID. Is the plugin Format Convert Copy enabled?")
        }
    }
}
