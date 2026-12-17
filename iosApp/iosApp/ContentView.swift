import SwiftUI
import SharedUI

struct SharedVehicleListRepresentable: UIViewControllerRepresentable {
    var onVehicleClick: (String) -> Void
    var onBackClick: () -> Void

    func makeUIViewController(context: Context) -> UIViewController {
        return MainViewControllerKt.createSharedVehicleListViewController(
            onVehicleClick: { vehicleId in
                onVehicleClick(vehicleId ?? "")
            },
            onBackClick: {
                onBackClick()
            }
        )
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

struct ContentView: View {
    @State private var showVehicleList = false
    @State private var selectedVehicleInfo: String? = nil

    var body: some View {
        NavigationStack {
            VStack(spacing: 24) {
                Image(systemName: "car.side.fill")
                    .font(.system(size: 80))
                    .foregroundColor(.accentColor)

                Text("ASAP Otomotiv (Hibrit UI)")
                    .font(.title)
                    .bold()

                Text("Bu ekran SwiftUI ile yazılmış native bir kabuktur.")
                    .font(.subheadline)
                    .foregroundColor(.secondary)
                    .multilineTextAlignment(.center)
                    .padding(.horizontal)

                Button(action: {
                    showVehicleList = true
                }) {
                    HStack {
                        Image(systemName: "list.bullet.rectangle.portrait")
                        Text("Ortak Araç Kataloğu (sharedUI)")
                    }
                    .font(.headline)
                    .padding()
                    .frame(maxWidth: .infinity)
                    .background(Color.blue)
                    .foregroundColor(.white)
                    .cornerRadius(12)
                }
                .padding(.horizontal, 32)

                if let info = selectedVehicleInfo {
                    Text("Son Seçilen Araç ID: \(info)")
                        .font(.footnote)
                        .padding()
                        .background(Color.gray.opacity(0.15))
                        .cornerRadius(8)
                }
            }
            .padding()
            .navigationTitle("ASAP Ana Sayfa")
            .navigationDestination(isPresented: $showVehicleList) {
                SharedVehicleListRepresentable(
                    onVehicleClick: { vehicleId in
                        selectedVehicleInfo = vehicleId
                    },
                    onBackClick: {
                        showVehicleList = false
                    }
                )
                .navigationTitle("Araç Kataloğu")
                .navigationBarBackButtonHidden(true)
            }
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
