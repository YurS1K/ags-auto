package ags.auto.software.commander

import com.beust.jcommander.Parameter
import com.beust.jcommander.Parameters

@Parameters(separators = " ")
open class Parameter {
    @Parameter(names = ["--employees-file"], required = true)
    var employeesFilePath: String? = null

    @Parameter(names = ["--cars-file"], required = true)
    var carsFilePath: String? = null

    @Parameter(names = ["--clients-file"], required = true)
    var clientsFilePath: String? = null

    @Parameter(names = ["--port"], required = true)
    var port: Int = 9000
}
