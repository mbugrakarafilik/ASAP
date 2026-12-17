import SwiftUI
import SharedLogic

struct AsapModuleItemSwift: Identifiable {
    let id: String
    let title: String
    let subtitle: String
    let iconName: String
    let color: Color
}

struct ContentView: View {
    @State private var username: String = "mbk"
    @State private var selectedModuleAlert: String? = nil
    @State private var showGreetingAlert = false

    let modules: [AsapModuleItemSwift] = [
        AsapModuleItemSwift(
            id: "new_vehicles",
            title: "Yeni Araç",
            subtitle: "Sıfır km araç satış & stok yönetimi",
            iconName: "car.fill",
            color: .blue
        ),
        AsapModuleItemSwift(
            id: "used_vehicles",
            title = "Kullanılmış Araç",
            subtitle = "İkinci el eksper & alım-satım",
            iconName: "car.2.fill",
            color: .orange
        ),
        AsapModuleItemSwift(
            id: "service",
            title = "Servis",
            subtitle = "Periyodik bakım, onarım & randevu",
            iconName: "wrench.and.screwdriver.fill",
            color: .green
        ),
        AsapModuleItemSwift(
            id: "parts",
            title = "Yedek Parça",
            subtitle = "Orijinal yedek parça & aksesuar",
            iconName: "gearshape.2.fill",
            color: .purple
        )
    ]

    let columns = [
        GridItem(.flexible(), spacing: 14),
        GridItem(.flexible(), spacing: 14)
    ]

    var body: some View {
        NavigationStack {
            ZStack {
                Color(uiColor: .systemGroupedBackground)
                    .ignoresSafeArea()

                ScrollView {
                    VStack(alignment: .leading, spacing: 20) {
                        // Hero / Brand Banner
                        VStack(alignment: .leading, spacing: 6) {
                            Text("ASAP DELTA")
                                .font(.title)
                                .fontWeight(.black)
                                .foregroundColor(Color(red: 1.0, green: 0.75, blue: 0.0))

                            Text("Otomotiv Sektörünün Çözüm Ortağı")
                                .font(.subheadline)
                                .foregroundColor(.white.opacity(0.9))
                        }
                        .padding(20)
                        .frame(maxWidth: .infinity, alignment: .leading)
                        .background(Color(red: 0.12, green: 0.16, blue: 0.23))
                        .cornerRadius(20)
                        .shadow(color: .black.opacity(0.1), radius: 6, x: 0, y: 3)

                        // Title
                        Text("Modüller")
                            .font(.title3)
                            .bold()
                            .foregroundColor(.primary)

                        // 4 Module Grid (2x2)
                        LazyVGrid(columns: columns, spacing: 14) {
                            ForEach(modules) { module in
                                Button(action: {
                                    selectedModuleAlert = module.title
                                }) {
                                    VStack(alignment: .leading, spacing: 12) {
                                        ZStack {
                                            RoundedRectangle(cornerRadius: 14)
                                                .fill(module.color.opacity(0.12))
                                                .frame(width: 48, height: 48)

                                            Image(systemName: module.iconName)
                                                .font(.title3)
                                                .foregroundColor(module.color)
                                        }

                                        VStack(alignment: .leading, spacing: 4) {
                                            Text(module.title)
                                                .font(.headline)
                                                .bold()
                                                .foregroundColor(.primary)

                                            Text(module.subtitle)
                                                .font(.caption)
                                                .foregroundColor(.secondary)
                                                .multilineTextAlignment(.leading)
                                                .fixedSize(horizontal: false, vertical: true)
                                        }
                                    }
                                    .padding(16)
                                    .frame(maxWidth: .infinity, minHeight: 150, alignment: .topLeading)
                                    .background(Color(uiColor: .secondarySystemGroupedBackground))
                                    .cornerRadius(20)
                                    .shadow(color: .black.opacity(0.04), radius: 4, x: 0, y: 2)
                                }
                                .buttonStyle(.plain)
                            }
                        }
                    }
                    .padding(16)
                }
            }
            .navigationTitle("ASAP Otomotiv")
            .toolbar {
                ToolbarItem(placement: .navigationBarTrailing) {
                    Button(action: {
                        showGreetingAlert = true
                    }) {
                        Image(systemName: "info.circle")
                    }
                }
            }
            .alert("Modül Seçildi", isPresented: Binding(
                get: { selectedModuleAlert != nil },
                set: { if !$0 { selectedModuleAlert = nil } }
            )) {
                Button("Tamam", role: .cancel) { }
            } message: {
                Text("Seçilen modül: \(selectedModuleAlert ?? "")")
            }
            .alert("KMP SharedLogic Bilgisi", isPresented: $showGreetingAlert) {
                Button("Tamam", role: .cancel) { }
            } message: {
                Text(Greeting().greet())
            }
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
