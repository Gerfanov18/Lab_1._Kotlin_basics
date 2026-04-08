fun trafficLightAction(color: String): String = when (color) {
    "Red"    -> "Stop"
    "Yellow" -> "Wait"
    "Green"  -> "Go"
    else     -> "Error"
}