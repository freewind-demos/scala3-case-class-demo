// Scala 3 Case Class 示例
@main
def main(): Unit =
  // 创建 Case Class 实例
  val alice = Person("Alice", 30)
  println(s"创建人员: $alice")

  // 自动生成的方法
  println(s"姓名: ${alice.name}")
  println(s"年龄: ${alice.age}")
  println(s"哈希码: ${alice.hashCode}")

  // copy 方法 - 不可变性
  val bob = alice.copy(name = "Bob")
  println(s"拷贝: $bob")

  // equals 方法 - 值相等
  val alice2 = Person("Alice", 30)
  println(s"alice == alice2: ${alice == alice2}")

  // 解构
  val Person(name, age) = alice
  println(s"解构: 姓名=$name, 年龄=$age")

  // Case Class 作为函数参数
  def greet(p: Person): String = s"你好, ${p.name}!"
  println(greet(alice))

// 定义 Case Class
case class Person(name: String, age: Int)

// Case Class 可以有默认值
case class Employee(name: String, salary: Double = 5000.0)

@main
def employeeDemo(): Unit =
  val emp = Employee("Bob")
  println(s"员工: $emp, 默认薪资: ${emp.salary}")
