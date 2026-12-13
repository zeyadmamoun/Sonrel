import SwiftUI
import SharedLogic

@main
struct iOSApp: App {
    init() {
        KoinModuleKt.doInitKoin()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
