package de.mvv.mobility.data

/**
 * Stable identity of a journey derived from its factual content, not from
 * object identity, `toString()` or a value supplied by the UI.
 *
 * The encoding is length-prefixed so that user-visible text containing the
 * separator cannot forge equality with a different journey. Every field that
 * distinguishes a real trip (instants, stops and platforms included) takes
 * part, while presentation-only state does not.
 */
private fun encodeText(value: String?): String =
    if (value == null) "-" else "${value.length}:$value"

private fun encodeLong(value: Long?): String = value?.toString() ?: "-"

fun JourneyOption.canonicalKey(): String = buildList {
    add(encodeText(departure))
    add(encodeText(arrival))
    add(encodeText(summary))
    add(changes.toString())
    add(walkingMinutes.toString())
    add(encodeLong(departureInstantMillis))
    add(encodeLong(arrivalInstantMillis))
    add(lines.size.toString())
    lines.forEach { add(encodeText(it)) }
    add(products.size.toString())
    products.forEach { add(encodeText(it)) }
    add(steps.size.toString())
    steps.forEach { step ->
        add(encodeText(step.line))
        add(encodeText(step.product))
        add(encodeText(step.from))
        add(encodeText(step.to))
        add(encodeText(step.departure))
        add(encodeText(step.arrival))
        add(if (step.walking) "1" else "0")
        add(step.minutes.toString())
        add(encodeLong(step.departureInstantMillis))
        add(encodeLong(step.arrivalInstantMillis))
        add(step.fromStop?.canonicalKey() ?: "-")
        add(step.toStop?.canonicalKey() ?: "-")
    }
}.joinToString("|")

private fun StopPosition.canonicalKey(): String = listOf(
    encodeText(stopId), encodeText(platform),
    latitude.toString(), longitude.toString()
).joinToString(",")
