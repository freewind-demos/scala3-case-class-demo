# Scala3 Case Class 示例

## 简介

展示 Scala 3 中 Case Class 的用法，它是创建不可变数据类的最佳选择。

## 基本原理

Case Class 是 Scala 中用于创建不可变数据类的特殊类。编译器会自动生成 equals、hashCode、toString、copy 等方法，以及伴生对象。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### 什么是 Case Class？

Case Class 是一种特殊的类，专门用于存储数据（模式匹配）。与普通类相比，它有以下特点：

1. **自动生成伴生对象**：包含 apply 方法，不需要 new 关键字
2. **自动生成 toString**：打印出清晰的内容
3. **自动生成 equals/hashCode**：基于值而非引用
4. **自动生成 copy 方法**：方便创建修改后的副本
5. **自动生成解构器**：支持模式匹配

### 创建 Case Class

```scala
case class Person(name: String, age: Int)

val alice = Person("Alice", 30)  // 不需要 new
```

### copy 方法

Case Class 的 copy 方法允许创建修改后的副本：
```scala
val bob = alice.copy(name = "Bob")  // age 保持为 30
```

这是不可变数据的关键操作，避免了修改原对象。

### Case Class 与模式匹配

Case Class 非常适合模式匹配：
```scala
val Person(name, age) = alice  // 解构
```

### 默认值参数

Case Class 可以有默认值：
```scala
case class Employee(name: String, salary: Double = 5000.0)
val emp = Employee("Bob")  // salary 使用默认值 5000.0
```

## 关键代码详解

```scala
case class Person(name: String, age: Int)
```
定义一个有两个字段的 Case Class。

```scala
val bob = alice.copy(name = "Bob")
```
使用 copy 方法创建新实例，只修改 name 字段，保持 age 不变。
