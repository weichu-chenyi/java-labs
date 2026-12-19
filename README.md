# Java 基础实验

23 个命令行练习，按 7 个主题整理。每个 Java 文件都有同名入口类，仅依赖 JDK 标准库。想先试一下输入、解析与异常处理，可以从 [CalculatorDemo](practice/CalculatorDemo.java) 开始。

## 运行第一个例子

安装 JDK 17 或更高版本。在仓库根目录用 PowerShell 执行以下命令。

```powershell
New-Item -ItemType Directory -Force build/practice | Out-Null
javac --release 17 -encoding UTF-8 -d build/practice practice/CalculatorDemo.java practice/AverageDemo.java
'12 / 5' | java -cp build/practice CalculatorDemo
'10 15 20' | java -cp build/practice AverageDemo
```

两次运行分别得到 `2.40` 和 `15.00`。把算式换成 `12 / 0`，可以检查除零异常处理。也可以直接运行入口类，看到提示后输入一整行。

## 练习索引

| 目录 | 内容 | 可尝试的入口 |
|---|---|---|
| [classes](classes/) | 类、对象与封装 | `BankDemo` 演示账户操作 |
| [arrays](arrays/) | 字符串与数组 | `ReverseString` 反转包含空格的一整行文本 |
| [inheritance](inheritance/) | 继承与多态 | `InstrumentDemo` 演示不同乐器的行为 |
| [interfaces](interfaces/) | 接口及实现 | `SolidVolumeDemo` 计算圆柱体和圆锥体的体积 |
| [exceptions](exceptions/) | 自定义异常与输入边界 | `SumDemo` 从命令行接收两个参数，例如 `java -cp build/exceptions SumDemo 4 6` |
| [io](io/) | 文件合并、大小写转换、成绩统计 | `StudentScores` 每行输入一条记录，如 `Alice 01 92`，用空行结束 |
| [practice](practice/) | 综合练习 | `AverageDemo`、`CalculatorDemo`、`ShapeMetricsDemo`、`SuperLotto` |

各主题独立编译，避免不同目录里的同名辅助类（例如 `Student` 和 `Circle`）发生冲突。

```powershell
foreach ($topic in 'classes','arrays','inheritance','interfaces','exceptions','io','practice') {
    New-Item -ItemType Directory -Force "build/$topic" | Out-Null
    $files = (Get-ChildItem -Path "$topic/*.java").FullName
    javac --release 17 -encoding UTF-8 -d "build/$topic" $files
    if ($LASTEXITCODE -ne 0) { throw "编译失败 $topic" }
}
```

## 分区抽样与去重

[SuperLotto](practice/SuperLotto.java) 从[早期 Java 练习](https://github.com/weichu-chenyi/github/tree/ce63081e1cc585ecd50fa68fe4fd7d125bde7758)迁入。完成上面的分组编译后，试着输入两组数字。

```powershell
'1 2 3 4 5 1 2' | java -cp build/practice SuperLotto
```

前五个数字取自 1 至 35，后两个取自 1 至 12。每组内去重，两组之间可以重复。程序对照随机样本分别统计命中数，分级规则只用于练习条件判断。

## 安全运行文件读写示例

`UppercaseFile` 会覆盖当前目录下的 `text.txt`，另外两个程序会写入 `merged.txt` 和 `scores.txt`。建议完成上面的分组编译后，在构建目录使用样例副本。

```powershell
Copy-Item -Path io/*.txt -Destination build/io
Push-Location build/io
try {
    java -cp . MergeFiles
    java -cp . UppercaseFile
    "Alice 01 92`nBob 02 96`n" | java -cp . StudentScores
} finally {
    Pop-Location
}
```

这些练习使用虚构的示例记录。测试时请勿输入真实个人资料。
