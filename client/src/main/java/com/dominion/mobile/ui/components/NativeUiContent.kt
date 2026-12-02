package com.dominion.mobile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dominion.mobile.data.*
import com.dominion.mobile.ui.theme.LocalDominionPalette
import com.google.gson.JsonPrimitive

/** Shared renderer for compiled nodes. Components and semantic colors come from
 * the existing native design system; server JSON cannot inject code or colors. */
@Composable
fun NativeUiContent(runtime: NativeUiSession, modifier: Modifier = Modifier,scrollRoot:Boolean=true) {
    val state by runtime.state.collectAsState()
    BoxWithConstraints(if(scrollRoot)modifier.fillMaxSize()else modifier.fillMaxWidth()) {
        NativeUiNode(runtime.screen.body, runtime, state, maxHeight,rootScroll=scrollRoot)
    }
}

@Composable
private fun NativeUiNode(node: UiNode, runtime: NativeUiSession, state: NativeUiState,
    viewport: Dp, parent: Modifier = Modifier,rootScroll:Boolean=true) {
    if (node.condition?.let { !UiExpression.boolean(it.evaluate(state.local, state.runtime)) } == true) return
    val palette = LocalDominionPalette.current
    val props = node.props
    val style = node.style
    fun text(key: String) = node.templates[key]?.evaluate(state.local, state.runtime).orEmpty()
    fun bool(key: String) = node.expressions[key]?.let { UiExpression.boolean(it.evaluate(state.local, state.runtime)) } ?: false
    fun event(name: String) { node.events[name]?.let { runtime.dispatch(node.id + ":" + name, it) } }
    var modifier = parent
    if (style["full_width"]?.asBoolean == true) modifier = modifier.fillMaxWidth()
    style["min_height"]?.let { modifier = modifier.heightIn(min = it.asFloat.dp) }
    style["radius"]?.let { modifier = modifier.clip(RoundedCornerShape(it.asFloat.dp)) }
    style["fill"]?.asString?.let { token -> modifier = modifier.background(when (token) {
        "screen" -> palette.screen; "raised" -> palette.raised; else -> palette.control
    }) }
    style["padding"]?.let { modifier = modifier.padding(it.asFloat.dp) }
    if ("tap" in node.events && node.atom != "button") modifier = modifier.clickable { event("tap") }
    val gap = (props["spacing"]?.asFloat ?: style["gap"]?.asFloat ?: 0f).dp
    fun weight(child: UiNode) = child.style["weight"]?.asFloat ?:
        child.props["weight"]?.asFloat?.takeIf { child.atom == "spacer" }
    when (node.atom) {
        "screen" -> Column(modifier.fillMaxWidth().then(if(rootScroll)Modifier.verticalScroll(rememberScrollState())else Modifier),
            verticalArrangement = Arrangement.spacedBy(gap)) {
            node.children.forEach { child -> key(child.id) { NativeUiNode(child, runtime, state, viewport) } }
        }
        "stack" -> when (props["axis"].asString) {
            "h" -> Row(modifier, horizontalArrangement = Arrangement.spacedBy(gap), verticalAlignment = Alignment.CenterVertically) {
                node.children.forEach { child -> key(child.id) {
                    NativeUiNode(child, runtime, state, viewport, weight(child)?.let { Modifier.weight(it) } ?: Modifier)
                } }
            }
            "z" -> Box(modifier, contentAlignment = Alignment.Center) {
                node.children.forEach { child -> key(child.id) { NativeUiNode(child, runtime, state, viewport) } }
            }
            else -> Column(modifier, verticalArrangement = Arrangement.spacedBy(gap)) {
                node.children.forEach { child -> key(child.id) {
                    NativeUiNode(child, runtime, state, viewport, weight(child)?.let { Modifier.weight(it) } ?: Modifier)
                } }
            }
        }
        "scroll" -> if (props["axis"]?.asString == "h") Row(modifier.horizontalScroll(rememberScrollState())) {
            node.children.forEach { child -> key(child.id) { NativeUiNode(child, runtime, state, viewport) } }
        } else Column(modifier.heightIn(max = viewport).verticalScroll(rememberScrollState())) {
            node.children.forEach { child -> key(child.id) { NativeUiNode(child, runtime, state, viewport) } }
        }
        "text" -> Text(text("content"), modifier = modifier, color = when (
            node.expressions["style.tone"]?.evaluate(state.local,state.runtime)?.asString ?: style["tone"]?.asString) {
            "secondary" -> palette.textSecondary; "tertiary" -> palette.textTertiary
            "accent" -> palette.blue; "danger" -> palette.danger; else -> palette.textPrimary
        }, style = when (style["font"]?.asString) {
            "label" -> MaterialTheme.typography.labelLarge; "title" -> MaterialTheme.typography.titleLarge
            "headline" -> MaterialTheme.typography.headlineMedium; else -> MaterialTheme.typography.bodyLarge
        }, maxLines = (props["line_limit"]?.asInt ?: Int.MAX_VALUE).coerceAtLeast(1))
        "button" -> {
            val label = node.children.filter { child -> child.condition?.let { UiExpression.boolean(it.evaluate(state.local,state.runtime)) } != false }
                .joinToString(" ") { it.templates["content"]?.evaluate(state.local,state.runtime).orEmpty() }
            PrimaryButton(label, { event("tap") }, modifier = modifier.semantics {
                contentDescription = text("accessibility_label").ifBlank { label }
            }, enabled = !bool("disabled"))
        }
        "slider" -> {
            val name = props["value_local"].asString
            val low = props["min"]?.asFloat ?: 0f
            val high = props["max"]?.asFloat ?: 1f
            val stops = props["stops"]?.asJsonArray?.map { it.asFloat }.orEmpty()
            Slider(value = node.expressions.getValue("value").evaluate(state.local,state.runtime).asFloat.coerceIn(low,high),
                onValueChange = { raw ->
                    val value = stops.minByOrNull { kotlin.math.abs(it - raw) } ?: raw
                    runtime.setLocal(name, JsonPrimitive(value)); event("change")
                }, valueRange = low..high, steps = (stops.size - 2).coerceAtLeast(0),
                enabled = !bool("disabled"), modifier = modifier,
                onValueChangeFinished = { event("commit") }, colors = SliderDefaults.colors(thumbColor=palette.blue,
                    activeTrackColor=palette.blue,inactiveTrackColor=palette.control))
        }
        "text_input" -> {
            val name = props["value_local"].asString
            AppTextField(state.local.getValue(name).asString, { value ->
                if (!bool("disabled")) { runtime.setLocal(name,JsonPrimitive(value.take(6000))); event("change") }
            }, modifier = modifier, placeholder = text("placeholder"), singleLine = props["axis"]?.asString != "v",
                maxLines = (props["line_limit"]?.asInt ?: 5).coerceIn(1,12),
                onImeAction = { event("commit") }, enabled = !bool("disabled"))
        }
        "toggle" -> Row(modifier,verticalAlignment=Alignment.CenterVertically) {
            Text(text("label"),Modifier.weight(1f),color=palette.textPrimary)
            val name = props["value_local"].asString
            Switch(checked = state.local.getValue(name).asBoolean,onCheckedChange = { value ->
                runtime.setLocal(name,JsonPrimitive(value)); event("change")
            })
        }
        "spacer" -> Spacer(modifier.height((props["min_length"]?.asFloat ?: 0f).dp))
        "progress_spinner" -> CircularProgressIndicator(modifier = modifier.size(24.dp),color=palette.blue)
    }
}
