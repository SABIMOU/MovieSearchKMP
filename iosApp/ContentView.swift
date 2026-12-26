import SwiftUI
import composeApp

struct ComposeView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        // Rempli à la compilation par le réglage OMDB_API_KEY (voir project.yml).
        let key = Bundle.main.object(forInfoDictionaryKey: "OMDB_API_KEY") as? String ?? ""
        return MainKt.MainViewController(omdbApiKey: key)
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

struct ContentView: View {
    var body: some View {
        ComposeView()
            .ignoresSafeArea(.all)
    }
}
