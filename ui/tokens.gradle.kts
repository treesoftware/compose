import groovy.json.JsonSlurper

// Generates foundations/Tokens.kt from the JSON files in tokens/.
// The output is committed: run ./gradlew generateTokens after changing the JSON.
abstract class GenerateTokens : DefaultTask() {
    @get:InputDirectory
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val tokensDir: DirectoryProperty

    @get:OutputFile
    abstract val outputFile: RegularFileProperty

    @TaskAction
    fun generate() {
        val header = """
            |// Generated from tokens/ by ./gradlew generateTokens. Do not edit.
            |
            |package io.github.treesoftware.compose.ui.foundations
            |
            |import androidx.compose.ui.graphics.Color
            |import androidx.compose.ui.text.TextStyle
            |import androidx.compose.ui.text.font.FontFamily
            |import androidx.compose.ui.text.font.FontWeight
            |import androidx.compose.ui.unit.dp
            |import androidx.compose.ui.unit.sp
        """.trimMargin()

        val colors = read("color").map { (scheme, values) ->
            (values as Map<*, *>).entries.joinToString(
                separator = ",\n",
                prefix = "val ${pascal(scheme)}Colors: Colors = Colors(\n",
                postfix = "\n)"
            ) { (name, hex) -> "    $name = ${color(hex)}" }
        }
        val typography = tokenObject("TypographyTokens", read("typography")) { textStyle(it as Map<*, *>) }
        val spacing = tokenObject("SpacingTokens", read("spacing")) { "$it.dp" }

        val sections = listOf(header) + colors + typography + spacing
        outputFile.get().asFile.writeText(sections.joinToString("\n\n", postfix = "\n"))
    }

    private fun read(name: String): Map<*, *> =
        JsonSlurper().parse(tokensDir.file("$name.json").get().asFile, "UTF-8") as Map<*, *>

    private fun pascal(name: Any?): String = name.toString().replaceFirstChar(Char::uppercase)

    private fun tokenObject(name: String, tokens: Map<*, *>, value: (Any?) -> String): String =
        tokens.entries.joinToString("\n", "internal object $name {\n", "\n}") { (token, raw) ->
            "    val ${pascal(token)} = ${value(raw)}"
        }

    private fun color(hex: Any?): String {
        require(Regex("#[0-9A-Fa-f]{6}").matches(hex.toString())) { "Invalid color '$hex': expected #RRGGBB" }
        return "Color(0xFF${hex.toString().drop(1).uppercase()})"
    }

    private fun textStyle(style: Map<*, *>): String {
        fun field(name: String) = requireNotNull(style[name]) { "Missing '$name' in typography.json: $style" }
        return """
            |TextStyle(
            |        fontFamily = FontFamily.Default,
            |        fontWeight = FontWeight(${field("fontWeight")}),
            |        fontSize = ${field("fontSize")}.sp,
            |        lineHeight = ${field("lineHeight")}.sp
            |    )
        """.trimMargin()
    }
}

tasks.register<GenerateTokens>("generateTokens") {
    group = "build"
    description = "Generates the Kotlin design tokens from tokens/*.json."
    tokensDir.set(rootProject.layout.projectDirectory.dir("tokens"))
    outputFile.set(layout.projectDirectory.file("src/main/kotlin/foundations/Tokens.kt"))
}

// Lets generateTokens run in the same command as tasks that read the sources.
tasks.configureEach {
    if (name != "generateTokens") mustRunAfter("generateTokens")
}
