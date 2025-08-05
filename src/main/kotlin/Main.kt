package ags.auto.software

import ags.auto.software.commander.Parameter
import ags.auto.software.models.Car
import ags.auto.software.models.Client
import ags.auto.software.models.Employee
import com.beust.jcommander.JCommander
import com.beust.jcommander.ParameterException
import com.github.doyaaaaaken.kotlincsv.dsl.csvReader
import org.http4k.core.ContentType
import org.http4k.core.HttpHandler
import org.http4k.core.Method
import org.http4k.core.Response
import org.http4k.core.Status
import org.http4k.lens.contentType
import org.http4k.routing.bind
import org.http4k.routing.routes
import org.http4k.server.Netty
import org.http4k.server.asServer
import java.io.File
import java.io.FileNotFoundException
import java.time.Year
import java.util.UUID
import kotlin.concurrent.thread
import kotlin.system.exitProcess

fun argumentsParser(args: Array<String>): Parameter {
    val reqParam = Parameter()

    val commander: JCommander =
        JCommander
            .newBuilder()
            .addObject(reqParam)
            .build()
    commander.parse(*args)
    return reqParam
}

fun readClients(filePath: String): List<Client> {
    val clientsList: MutableList<Client> = mutableListOf()
    var client: Client?

    if (!File(filePath).exists()) {
        throw FileNotFoundException("Error: file not found «$filePath»")
    }

    val afterReader = csvReader().readAll(File(filePath))
    var firstStringWasSkip = false
    for (str in afterReader) {
        if (firstStringWasSkip) {
            client =
                Client(
                    UUID.fromString(str[0]),
                    str[1],
                )
            clientsList.add(client)
        } else {
            firstStringWasSkip = true
            continue
        }
    }

    return clientsList.toList()
}

fun readEmployees(filePath: String): List<Employee> {
    val employeesList: MutableList<Employee> = mutableListOf()
    var employee: Employee?

    if (!File(filePath).exists()) {
        throw FileNotFoundException("Error: file not found «$filePath»")
    }

    val afterReader = csvReader().readAll(File(filePath))
    var firstStringWasSkip = false
    for (str in afterReader) {
        if (firstStringWasSkip) {
            employee =
                Employee(
                    UUID.fromString(str[0]),
                    str[1],
                )
            employeesList.add(employee)
        } else {
            firstStringWasSkip = true
            continue
        }
    }

    return employeesList.toList()
}

fun readCars(filePath: String): List<Car> {
    val carsList: MutableList<Car> = mutableListOf()
    var car: Car?

    if (!File(filePath).exists()) {
        throw FileNotFoundException("Error: file not found «$filePath»")
    }

    val afterReader = csvReader().readAll(File(filePath))
    var firstStringWasSkip = false
    for (str in afterReader) {
        if (firstStringWasSkip) {
            car =
                Car(
                    UUID.fromString(str[0]),
                    str[1],
                    str[2],
                    Year.of(str[3].toInt()),
                    str[4],
                )
            carsList.add(car)
        } else {
            firstStringWasSkip = true
            continue
        }
    }

    return carsList.toList()
}

fun main(args: Array<String>) {
    try {
        val command = argumentsParser(args)
        val employeesList = readEmployees(command.employeesFilePath ?: "")
        val carsList = readCars(command.carsFilePath ?: "")
        val clientsList = readClients(command.clientsFilePath ?: "")

        // val machineStorage = MachineStorage(machineList.toMutableList())
        // val userStorage = UserStorage(userList.toMutableList())
        // val launderetteStorage = LaunderetteStorage(launderetteList.toMutableList())

        // val apiRoutes = createRoutes(userStorage, machineStorage)
        val app: HttpHandler =
            routes(
                "ping" bind Method.GET to {
                    Response(Status.OK).contentType(ContentType.TEXT_HTML).body("Приложение запущено")
                },
                //        "v1" bind apiRoutesV1,
                //        "v2" bind apiRoutesV2,
            )
        app.asServer(Netty(command.port)).start()
        Runtime
            .getRuntime()
            .addShutdownHook(
                thread(
                    false,
                    block = {
                        // saveMachines(command.machinesFilePath ?: "", machineStorage)
                        // saveLaunderettes(command.launderettesFilePath ?: "", launderetteStorage)
                        // saveUsers(command.usersFilePath ?: "", userStorage)
                    },
                ),
            )
    } catch (e: ParameterException) {
        println(e.message)
        exitProcess(1)
    } catch (e: FileNotFoundException) {
        println(e.message)
        exitProcess(1)
    }
}
