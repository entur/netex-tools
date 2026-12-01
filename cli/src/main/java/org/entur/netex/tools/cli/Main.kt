package org.entur.netex.tools.cli

import com.github.ajalt.clikt.core.CliktCommand
import com.github.ajalt.clikt.core.Context
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.core.subcommands

fun main(args: Array<String>) = NetexToolsCli().main(args)

class NetexToolsCli : CliktCommand(name = "netex-tools") {
    override val printHelpOnEmptyArgs = true

    override fun help(context: Context) =
        "NeTEx Tools — utilities for parsing, filtering, and transforming NeTEx data."

    init {
        subcommands(FilterCommand())
    }

    override fun run() = Unit
}
