package ags.auto.software.exceptions

class RequiredParameterException : Exception {
    constructor() : super()
    constructor(message: String) : super(message)
}
