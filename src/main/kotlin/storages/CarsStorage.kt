package ags.auto.software.storages

import ags.auto.software.models.Car

class CarsStorage(
    private val carsList: MutableList<Car>,
) {
    fun add(car: Car) {
        carsList.add(car)
    }
}
