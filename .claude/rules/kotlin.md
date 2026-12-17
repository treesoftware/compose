---
paths:
  - "**/*.kt"
  - "**/*.kts"
---

**Kotlin's type system**: Distinguishes nullable and non-nullable types. Leverage it fully.
A single `any`, nullish leak, or unbounded promise can crash in production what the compiler swore would work.

- Prefer `val` over `var`, immutable collections over mutable ones
- Use `sealed interface` for closed domain contracts, errors and use `sealed class` for exhaustive state modeling
- **Prefer the Elvis operator (`?:`) for null safety**: Chain safe calls (`?.`) with `?`
- **Prefer expression bodies for single-expression functions**: Block bodies with `return` add boilerplate to one-liners; use `=` directly for expressions and `when` branches
- **Prefer matching each scope function `let`, `apply`, `also`, `run`, `with` to its return value and receiver**: Mixing scope functions hides what a block returns.

## Design System

- Follow the [Compose component API guidelines](https://android.googlesource.com/platform/frameworks/support/+/androidx-main/compose/docs/compose-component-api-guidelines.md).
- Every component takes `modifier: Modifier = Modifier` as its first optional parameter.
- Prefer `@Composable` slots over plain values when content can vary.
- Do not use `data class` in public API: adding a property later breaks binary compatibility.
- Do not depend on Material or on any specific app.
- Do not prefix names with a company or product name.

## Anti-Patterns to Avoid
- **Avoid nesting scope functions**: Nested `let` blocks bury null checks in indentation; chain safe calls (`?.`) instead.
- **Avoid `GlobalScope.launch`**: Unscoped coroutines outlive their caller and leak work across lifecycles.
- **Avoid exceptions for control flow**: Expected misses (`NotFoundException`) waste stack-unwinding cycles; return nullable types or `Result` instead.

**Remember**: Kotlin code should be concise but readable. Leverage the type system for safety, prefer immutability, and use coroutines for concurrency. When in doubt, let the compiler help you.
