import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


fun <T> StateFlow<T>.collectIn(owner: LifecycleOwner, collector: (T) -> Unit) {
    owner.lifecycleScope.launch {
        this@collectIn.collect { collector(it) }
    }
}
