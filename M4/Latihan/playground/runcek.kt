import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow

fun main() = runBlocking {
    val state = MutableStateFlow("")
    val ui = launch {
        state.collect { println("UI menggambar: '$it'") }
    }

    for (nilai in listOf("AC mati", "AC", "AC", "AC mati")) {
        delay(100)
        state.value = nilai
    }

    delay(100)
    ui.cancelAndJoin()
}
