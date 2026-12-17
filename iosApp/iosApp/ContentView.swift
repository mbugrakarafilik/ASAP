import SwiftUI
import SharedLogic

struct ContentView: View {
    @State private var searchQuery: String = ""
    @State private var showGreetingAlert = false

    // Sample vehicles data powered by shared logic models
    let vehicles: [VehicleItemSwift] = [
        VehicleItemSwift(id: "1", brand: "BMW", model: "X5 xDrive30d", year: 2023, price: "₺4.850.000", status: "Stokta"),
        VehicleItemSwift(id: "2", brand: "Mercedes-Benz", model: "C 200 AMG", year: 2022, price: "₺3.250.000", status: "Stokta"),
        VehicleItemSwift(id: "3", brand: "Audi", model: "A6 Sedan 40 TDI", year: 2024, price: "₺5.100.000", status: "Rezerve"),
        VehicleItemSwift(id: "4", brand: "Volkswagen", model: "Passat Variant", year:  2021, price: "₺2.150.000", status: "Satıldı"),
        VehicleItemSwift(id: "5", brand: "Ford", model: "Kuga 1.5 EcoBoost", year: 2023, price: "₺1.950.000", status: "Stokta")
    ]

    var filteredVehicles: [VehicleItemSwift] {
        if searchQuery.isEmpty {
            return vehicles
        } else {
            return vehicles.filter {
                $0.brand.localizedCaseInsensitiveContains(searchQuery) ||
                $0.model.localizedCaseInsensitiveContains(searchQuery)
            }
        }
    }

    var body: some View {
        NavigationStack {
            ZStack {
                Color(uiColor: .systemGroupedBackground)
                    .ignoresSafeArea()

                VStack(spacing: 0) {
                    // Search Bar
                    HStack {
                        Image(systemName: "magnifyingglass")
                            .foregroundColor(.gray)
                        TextField("Marka veya model ara...", text: $searchQuery)
                            .foregroundColor(.primary)
                    }
                    .padding(12)
                    .background(Color(uiColor: .secondarySystemGroupedBackground))
                    .cornerRadius(12)
                    .padding(.horizontal)
                    .padding(.top, 12)

                    // Vehicle List
                    List(filteredVehicles) { vehicle in
                        HStack(spacing: 16) {
                            ZStack {
                                RoundedRectangle(cornerRadius: 12)
                                    .fill(Color.blue.opacity(0.12))
                                    .frame(width: 50, height: 50)
                                Image(systemName: "car.fill")
                                    .foregroundColor(.blue)
                                    .font(.title3)
                            }

                            VStack(alignment: .leading, spacing: 4) {
                                Text("\(vehicle.brand) \(vehicle.model)")
                                    .font(.headline)
                                    .bold()
                                    .foregroundColor(.primary)
                                Text("Yıl: \(String(vehicle.year))")
                                    .font(.subheadline)
                                    .foregroundColor(.secondary)
                                Text(vehicle.price)
                                    .font(.subheadline)
                                    .bold()
                                    .foregroundColor(.blue)
                            }

                            Spacer()

                            // Status Badge
                            Text(vehicle.status)
                                .font(.caption)
                                .bold()
                                .padding(.horizontal, 10)
                                .padding(.vertical, 4)
                                .background(vehicle.statusColor.opacity(0.15))
                                .foregroundColor(vehicle.statusColor)
                                .cornerRadius(12)
                        }
                        .padding(.vertical, 4)
                        .listRowBackground(Color(uiColor: .secondarySystemGroupedBackground))
                    }
                    .listStyle(.insetGrouped)
                    .scrollContentBackground(.hidden)
                }
            }
            .navigationTitle("ASAP Araç Stok Kataloğu")
            .toolbar {
                ToolbarItem(placement: .navigationBarTrailing) {
                    Button(action: {
                        showGreetingAlert = true
                    }) {
                        Image(systemName: "info.circle")
                    }
                }
            }
            .alert("KMP SharedLogic Bilgisi", isPresented: $showGreetingAlert) {
                Button("Tamam", role: .cancel) { }
            } message: {
                Text(Greeting().greet())
            }
        }
    }
}

struct VehicleItemSwift: Identifiable {
    let id: String
    let brand: String
    let model: String
    let year: Int
    let price: String
    let status: String

    var statusColor: Color {
        switch status {
        case "Stokta": return .green
        case "Rezerve": return .orange
        default: return .gray
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
