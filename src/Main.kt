abstract class SmartDevice(val name: String) {

    var isOn: Boolean = false

    abstract fun turnOn()
    abstract fun turnOff()

    fun status() {
        println("Устройство: $name | Включено: $isOn")
    }
}


class SmartLamp(name: String) : SmartDevice(name) {

    override fun turnOn() {
        if (isOn) {
            println("Лампа уже включена")
        } else {
            isOn = true
            println("Лампа включена")
        }
    }

    override fun turnOff() {
        if (!isOn) {
            println("Лампа уже выключена")
        } else {
            isOn = false
            println("Лампа выключена")
        }
    }
}



class SmartTV(name: String) : SmartDevice(name) {

    override fun turnOn() {
        if (isOn) {
            println("Телевизор уже включен")
        } else {
            isOn = true
            println("Телевизор включен")
        }
    }

    override fun turnOff() {
        if (!isOn) {
            println("Телевизор уже выключен")
        } else {
            isOn = false
            println("Телевизор выключен")
        }
    }
}


class SmartAirConditioner(
    name: String,
    var temperature: Int
) : SmartDevice(name) {

    override fun turnOn() {
        if (isOn) {
            println("Кондиционер уже включен")
        } else {
            isOn = true
            println("Кондиционер включен, температура $temperature градусов")
        }
    }

    override fun turnOff() {
        if (!isOn) {
            println("Кондиционер уже выключен")
        } else {
            isOn = false
            println("Кондиционер выключен")
        }
    }
}



fun controlDevice(device: SmartDevice) {
    device.turnOn()
    device.status()
    device.turnOff()
    device.status()
    println()
}


fun main() {

    val devices = listOf(
        SmartLamp("Лампа в спальне"),
        SmartTV("Телевизор в гостиной"),
        SmartAirConditioner("Кондиционер", 22)
    )

    for (device in devices) {
        controlDevice(device)
    }
}
