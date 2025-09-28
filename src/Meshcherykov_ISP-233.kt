//const val PI = 3.1415
//fun main(){
//    println("Hello world!")
//    print("Hello\n")
//    println("Kotlin")
//    val city : String = "Volg"
//    println(city)
//    val number : Int= 2

    //задание 1
//    val name = "Тимофей"
//    val age = 10
//    val god = 1982
//    println(name)
//    println(age + 10)
//    println(god)

    //задание 2
//    val c : Int = 2
//    val o : Double = 2.45
//    val u : Boolean = false
//    var n : Char= 'a'
//    var t : String = "Tim"
//    val g : Any = "la"
//    println(c)
//    println(o)
//    println(u)
//    println(n)
//    println(t)
//    println(g)

    //задание 3
//    fun main() {
//        val name = "Denis" // Объявить неизменяемую переменную name и присвоить ей строковое значение "Denis"
//
//        val age = 18 // Объявить неизменяемую переменную age и присвоить ей числовое значение 18
//
//        println("Hello") // Вывести в консоль строку "Hello"
//
//        println("My name is $name") // Вывести строку, вставив значение переменной name (выведет: My name is Denis)
//
//        println("My age is $age") // Вывести строку, вставив значение переменной age (выведет: My age is 18)
//
//        val a = 10 // Объявить неизменяемую переменную a со значением 10
//
//        val b = 15 // Объявить неизменяемую переменную b со значением 15
//
//        val c = a + b + 8 // Вычислить сумму a, b и 8 → 10 + 15 + 8 = 33, сохранить результат в переменную c
//
//        val str = c.toString() // Преобразовать число c в строку (например, "33")
//
//        println(str) // Вывести строковое значение str → выведет: 33
//
//        val numList = arrayOf(1, 2, 3) // Создать массив из трёх чисел: [1, 2, 3]
//
//        var x = 0 // Объявить изменяемую переменную x со значением 0
//
//        while (x < 3) { // Пока x меньше 3, выполнять тело цикла
//            println("Item $x is ${numList[x]}") // Вывести текущий индекс и значение элемента массива по этому индексу
//            x = x + 1 // Увеличить x на 1 (следующая итерация)
//        }
//    }


//задание 4
//    val a : Int =  7
//    val b : Double = 3.5
//    println(a + b)
//    println(a/b)

//задание 5
//    print("Введите ваше имя: ")
//    val name = readln()
//    println("Ваше имя $name")
//
//    print("Введите ваш возраст: ")
//    val age : Int = readln().toInt()
//    println("Ваш возраст  = $age")
//    println("Через 5 лет вам будет ${age+5} ")

//задание 6
//    val number1 = readln().toInt()
//    val number2 = readln().toInt()
//    println("Сумма: ${number1 +number2}")
//    println("Разность: ${number1 - number2}")
//    println("Произвдение: ${number1 * number2}")
//    println("Частность: ${number1 / number2}")
//    println("Остаток: ${number1 % number2}")

//Домашка
//заданеи 1
//    val anime = readln()
//    val number = readln().toInt()
//    val Pi = readln().toDouble()
//    val bykva = readln()
//    println("Ваше любимое аниме: ${anime}")
//    println("Ваша любимая цифра: ${number}")
//    println("Значение числа ПИ: ${Pi}")
//    println("Ваша любимая буква алфавита:${bykva}")


// Задание 3
//    val pi : Double = 3.14
//    val radius : Int = 5
//    println(pi * radius * radius)


// Задание 4
//    val name = readln()
//    val age = readln().toInt()
//    println("${name},вам ${2025 - age} лет")

//задание 5
//    val n1 = readln().toInt()
//    val n2 = readln().toInt()
//    println("${n1} + ${n2} = ${n1 + n2}")
//    println("${n1} - ${n2} = ${n1 - n2}")
//    println("${n1} * ${n2} = ${n1 * n2}")

//задание 6
//    print("Введите трёх значное число: ")
//    val n= readln().toInt()
//    val n1  = n / 100
//    val n2  = n / 10 % 10
//    val n3  = n % 10
//    println(n1+n2+n3)

//задание 7
//    val d : String = readln()
//    val  n1 = readln().toInt()
//    val  n2 = readln().toInt()
//    val  n3 = readln().toInt()
//    println("${n1}${d}${n2}${d}${n3}")

//задание 8
//    var c = readln().toInt()
//    println(c)
//    c = c + 1
//    println(c)
//    var c2 = c + 1
//    println(c2)

//задание 9
//    print("Введите трёх значное число: ")
//    val n = readln().toInt()
//    val n1  = n / 100
    //val n2 = n/10 % 10
//    val n3  = n % 10
//    println("${n3}${n2}${n1}")

    //задание 10
//    print("Введите число: ")
//    val n = readln().toInt()
//    val n1  = n / 100%10
//    println("${n1}")

//}