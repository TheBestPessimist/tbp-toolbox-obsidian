// Obsidian internal API which `obsidian.d.ts` does not declare. Obsidian can change or remove any of it in any version without notice.

package obsidian

/**
 * The command registry of Obsidian. It holds the commands of all plugins, including the core plugins.
 */
external interface Commands {
    /**
     * Run the command with the id [commandId].
     *
     * The id has the format `<plugin-id>:<command-id>`.
     *
     * Returns `false` when no command has this id (for example, because its plugin is disabled) or when the command throws an exception.
     */
    fun executeCommandById(commandId: String): Boolean
}

val App.commands: Commands
    get() = asDynamic().commands.unsafeCast<Commands>()
