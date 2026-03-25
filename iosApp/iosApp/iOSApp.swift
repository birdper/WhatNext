import ComposeApp
import SwiftUI
import UIKit

@main
struct iOSApp: App {
    @UIApplicationDelegateAdaptor(AppDelegate.self)
    var appDelegate: AppDelegate

    var body: some Scene {
        WindowGroup {
            RootView(root: appDelegate.root).ignoresSafeArea(.all)
        }
    }
}

class AppDelegate: NSObject, UIApplicationDelegate {
    private let database: AppDatabase = RoomDatabaseKt.getRoomDatabase(
        builder: RoomDatabaseProviderKt.getDatabaseBuilder()
    )

    lazy var root: RootComponent = {
        return RootComponent(
            database: database,
            componentContext: DefaultComponentContext(lifecycle: ApplicationLifecycle())
        )
    }()
}
