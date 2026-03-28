package org.birdper.whatnext.ui.root

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.essenty.instancekeeper.getOrCreateSimple
import kotlinx.serialization.Serializable
import org.birdper.whatnext.data.db.AppDatabase
import org.birdper.whatnext.di.DataModule
import org.birdper.whatnext.di.NetworkModule
import org.birdper.whatnext.ui.tracked.TrackedTitlesComponent

class RootComponent(
    database: AppDatabase,
    componentContext: ComponentContext,
) : ComponentContext by componentContext {

    private val rootModule = instanceKeeper.getOrCreateSimple {
        DataModule(networkModule = NetworkModule(), database = database)
    }
    private val navigation = StackNavigation<Config>()

    val childStack = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.TrackedTitles,
        handleBackButton = true,
        childFactory = ::createChild
    )

    private fun createChild(
        config: Config,
        componentContext: ComponentContext,
    ): Child =
        when (config) {
            is Config.TrackedTitles -> Child.TrackedTitles(
                TrackedTitlesComponent(
                    titlesRepository = rootModule.repository,
                    componentContext = componentContext,
                )
            )
        }

    sealed class Child {
        data class TrackedTitles(val component: TrackedTitlesComponent) : Child()
    }

    @Serializable
    sealed interface Config {
        @Serializable
        data object TrackedTitles : Config
    }
}