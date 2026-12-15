class VehicleService(
    var serviceId: Int = 0,
    var ownerName: String = "",
    var vehicleNumber: String = "",
    var vehicleType: String = "",
    var serviceType: String = "",
    var serviceCharge: Double = 0.0,
    var serviceStatus: String = ""
){
 fun input() {

        print("Enter Service ID: ")
        serviceId = readln().toInt()

        print("Enter Owner Name: ")
        ownerName = readln()

        print("Enter Vehicle Number: ")
        vehicleNumber = readln()

        print("Enter Vehicle Type: ")
        vehicleType = readln()

        print("Enter Service Type: ")
        serviceType = readln()

        print("Enter Service Charge: ")
        serviceCharge = readln().toDouble()

        print("Enter Service Status: ")
        serviceStatus = readln()
    }
  fun show() {

        println("Service ID: $serviceId")
        println("Owner Name: $ownerName")
        println("Vehicle Number: $vehicleNumber")
        println("Vehicle Type: $vehicleType")
        println("Service Type: $serviceType")
        println("Service Charge: $serviceCharge")
        println("Service Status: $serviceStatus")
        println("-----------------------------")
    }

}
fun main() {

    val services = mutableListOf<VehicleService>()

    var choice: Int

    do {

        println("\n===== VEHICLE SERVICE MANAGEMENT =====")
        println("1. Add Vehicle Service")
        println("2. Display Vehicle Service")
        println("3. Search Vehicle Service")
        println("4. Update Vehicle Service")
        println("5. Delete Vehicle Service")
        println("6. Exit")

        print("Enter Choice: ")
        choice = readln().toInt()

        when (choice) {

            // ADD SERVICE
            1 -> {
                val v = VehicleService()
                v.input()

                services.add(v)

                println("Vehicle Service Added Successfully!")
            }

            // DISPLAY SERVICE
            2 -> {
                if (services.isEmpty()) {
                    println("No Vehicle Services Found")
                } else {
                    for (v in services) {
                        v.show()
                    }
                }
            }

            // SEARCH SERVICE
            3 -> {
                print("Enter Service ID: ")
                val id = readln().toInt()

                val v = services.find { it.serviceId == id }

                if (v != null) {
                    v.show()
                } else {
                    println("Vehicle Service Not Found")
                }
            }

            // UPDATE SERVICE
            4 -> {
                print("Enter Service ID to Update: ")
                val id = readln().toInt()

                val v = services.find { it.serviceId == id }

                if (v != null) {
                    println("Enter New Vehicle Service Details:")
                    v.input()

                    println("Vehicle Service Updated Successfully!")
                } else {
                    println("Vehicle Service Not Found")
                }
            }

            // DELETE SERVICE
            5 -> {
                print("Enter Service ID to Delete: ")
                val id = readln().toInt()

                val result = services.removeIf { it.serviceId == id }

                if (result) {
                    println("Vehicle Service Deleted Successfully!")
                } else {
                    println("Vehicle Service Not Found")
                }
            }

            // EXIT
            6 -> println("Application Closed")

            else -> println("Invalid Choice")
        }

    } while (choice != 6)
}