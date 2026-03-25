package org.birdper.whatnext.util

import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlin.coroutines.CoroutineContext

interface CoroutineInstance : InstanceKeeper.Instance {
    val coroutineScope: CoroutineScope
}

internal class CoroutineInstanceImpl(
    coroutineContext: CoroutineContext = Dispatchers.Main.immediate + SupervisorJob(),
) : CoroutineInstance {

    override val coroutineScope = CoroutineScope(coroutineContext)

    override fun onDestroy() {
        coroutineScope.cancel()
    }
}