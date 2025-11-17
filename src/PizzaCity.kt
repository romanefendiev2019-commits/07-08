abstract class PizzaCity(
    val neapolitanPizzaPrice: Double, val romanPizzaPrice: Double,
    val sicilianPizzaPrice: Double, val tyroleanPizzaPrice: Double
)  {
    var neaoplitanPizzacount = 0
    var romanPizzaCount = 0
    var sicilianPizzaCount = 0
    var tyroleanPizzaCount = 0


    abstract fun neapolitanPizzaSale()

    abstract fun romanPizzaSale()

    abstract sicilianPizza()

    abstract fun tyroleanPizzaSale()
}