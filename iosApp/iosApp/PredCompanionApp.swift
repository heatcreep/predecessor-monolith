import FirebaseCore
import Shared
import SwiftUI

@main
struct PredCompanionApp: App {
    init() {
        // Starts Crashlytics
        FirebaseApp.configure()
        CrashReportingKt.startCrashReporting()
    }

    var body: some Scene {
        WindowGroup {
            ComposeView().ignoresSafeArea()
        }
    }
}

private struct ComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}
