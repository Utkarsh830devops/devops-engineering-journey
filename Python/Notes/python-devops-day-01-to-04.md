# Python for DevOps --- Learning Notes (Day 1 to Day 4)

> Beginner-friendly notes \| Practical examples based on server
> monitoring\
> Progress: Day 1--3 lessons completed; Day 4 practical reviewed. Day 4
> quiz was submitted, but its score is not included in these notes.

------------------------------------------------------------------------

## Day 1 --- Introduction to Python

### 1. What is Python?

Python is a high-level, general-purpose programming language. It is
popular because its syntax is readable and it can be used to automate
repetitive tasks.

### 2. Why is Python useful in DevOps?

Python can help DevOps engineers with tasks such as:

-   Automating repetitive operational work.
-   Checking server health and resource usage.
-   Reading and analysing application logs.
-   Working with REST APIs and JSON.
-   Automating cloud tasks using SDKs such as AWS Boto3.
-   Supporting CI/CD workflows and deployment scripts.

### 3. Python vs. Bash

  -----------------------------------------------------------------------
  Python                              Bash
  ----------------------------------- -----------------------------------
  General-purpose programming         Shell scripting language
  language                            

  Useful for complex logic, APIs and  Very useful for Linux commands and
  data handling                       shell automation

  Has a large ecosystem of libraries  Works closely with the operating
                                      system and command-line tools
  -----------------------------------------------------------------------

Both are useful in DevOps. Choose the tool that best fits the task.

### 4. Check whether Python is installed

Open a terminal or VS Code terminal and try one of these commands:

``` bash
python --version
```

On some Windows systems:

``` bash
py --version
```

On Linux:

``` bash
python3 --version
```

### 5. Create and run a Python file

1.  Open VS Code.
2.  Create a file named `server_info.py`.
3.  Add Python code.
4.  Save the file.
5.  Run it from the terminal.

Example:

``` python
print("Application: Portfolio Manager")
print("Server: APP-SERVER-01")
print("Environment: Production")
```

Run it with:

``` bash
python server_info.py
```

On Linux, you may need:

``` bash
python3 server_info.py
```

### 6. The `print()` function and comments

`print()` displays output:

``` python
print("Hello, DevOps!")
```

A comment starts with `#`. Python does not execute it:

``` python
# This script displays server information
print("Server is running")
```

### Day 1 key takeaways

-   Python files use the `.py` extension.
-   `print()` displays information.
-   `#` is used for a single-line comment.
-   Python can automate many repetitive DevOps tasks.

------------------------------------------------------------------------

## Day 2 --- Variables and Data Types

### 1. What is a variable?

A variable is a named place to store a value.

``` python
app_name = "Portfolio Manager"
server_name = "APP-SERVER-02"
server_port = 9090
cpu_usage = 76.8
is_production = True
```

Here, each variable stores a different piece of application or server
configuration.

### 2. Common Python data types

  Data type   Meaning          Example
  ----------- ---------------- -------------------
  `str`       Text/string      `"APP-SERVER-02"`
  `int`       Whole number     `9090`
  `float`     Decimal number   `76.8`
  `bool`      Boolean value    `True`, `False`

Important: Boolean values use capital `T` and `F` in Python.

### 3. Display values and check their types

``` python
app_name = "Portfolio Manager"
server_name = "APP-SERVER-02"
server_port = 9090
cpu_usage = 76.8
is_production = True

print("Application:", app_name)
print("Server:", server_name)
print("Port:", server_port)
print("CPU usage:", cpu_usage)
print("Production:", is_production)

print(type(app_name))
print(type(server_name))
print(type(server_port))
print(type(cpu_usage))
print(type(is_production))
```

The `type()` function tells us the data type of a value.

### 4. Type conversion

Type conversion changes a value from one data type to another.

``` python
port_text = "8080"
port_number = int(port_text)

cpu_text = "85.5"
cpu_value = float(cpu_text)

server_id = 101
server_id_text = str(server_id)
```

Common conversion functions:

-   `int()` --- converts to an integer when possible.
-   `float()` --- converts to a decimal number when possible.
-   `str()` --- converts to text.
-   `bool()` --- converts to a Boolean value according to Python's
    truth-value rules.

Note: `bool("False")` evaluates to `True` because the string is
non-empty. It does not interpret the word `"False"` as the Boolean value
`False`.

### 5. Simple calculation with variables

``` python
server_port = 9090
updated_port = server_port + 10

print("Updated port:", updated_port)
```

Output:

``` text
Updated port: 9100
```

### Day 2 key takeaways

-   Variables store values.
-   Use meaningful variable names such as `cpu_usage` and `server_name`.
-   Common types are `str`, `int`, `float` and `bool`.
-   Use `type()` to inspect a value's type.
-   Use conversion functions when a value needs a different type.

------------------------------------------------------------------------

## Day 3 --- Operators and Conditional Statements

### 1. What are operators?

Operators perform calculations or comparisons on values.

### 2. Arithmetic operators

  Operator   Purpose          Example    Result
  ---------- ---------------- ---------- --------
  `+`        Addition         `10 + 5`   `15`
  `-`        Subtraction      `10 - 5`   `5`
  `*`        Multiplication   `10 * 5`   `50`
  `/`        Division         `10 / 5`   `2.0`
  `%`        Remainder        `10 % 3`   `1`
  `**`       Power            `2 ** 3`   `8`

### 3. Comparison operators

Comparison operators compare values. Their result is either `True` or
`False`.

  Operator   Meaning
  ---------- --------------------------
  `==`       Equal to
  `!=`       Not equal to
  `>`        Greater than
  `<`        Less than
  `>=`       Greater than or equal to
  `<=`       Less than or equal to

Example:

``` python
cpu_usage = 85

print(cpu_usage > 90)   # False
print(cpu_usage < 90)   # True
print(cpu_usage == 85)  # True
print(cpu_usage != 85)  # False
print(cpu_usage >= 85)  # True
```

Important difference:

-   `=` assigns a value to a variable.
-   `==` checks whether two values are equal.

``` python
server_port = 9090  # Assignment
print(server_port == 9090)  # Comparison
```

### 4. Logical operators

Logical operators combine or reverse conditions.

  Operator   Meaning
  ---------- ---------------------------------------
  `and`      Both conditions must be `True`
  `or`       At least one condition must be `True`
  `not`      Reverses the truth value

Example:

``` python
cpu_usage = 85
memory_usage = 70

print(cpu_usage > 80 and memory_usage > 80)  # False
print(cpu_usage > 80 or memory_usage > 80)    # True
print(not cpu_usage > 80)                    # False
```

### 5. Conditional statements: `if`, `elif`, `else`

Conditional statements let a program choose what to do based on a
condition.

Example: classify CPU usage.

-   CPU at least 90%: Critical Alert.
-   CPU at least 75% but below 90%: Warning Alert.
-   CPU below 75%: Normal.

``` python
cpu_usage = 85

if cpu_usage >= 90:
    print("Critical Alert")
elif cpu_usage >= 75:
    print("Warning Alert")
else:
    print("CPU Usage Normal")
```

Output:

``` text
Warning Alert
```

Python checks conditions from top to bottom. Once an `if` or `elif`
condition is true, its block runs and the remaining branches are
skipped.

### 6. Nested `if`

An `if` statement can be placed inside another `if` statement.

``` python
cpu_usage = 96

if cpu_usage >= 90:
    print("Critical Alert")

    if cpu_usage >= 95:
        print("Immediate Escalation Required")
elif cpu_usage >= 75:
    print("Warning Alert")
else:
    print("CPU Usage Normal")
```

Output:

``` text
Critical Alert
Immediate Escalation Required
```

The second `if` is nested inside the first one. At 95% or above, both
messages are printed.

### 7. Indentation

Indentation means the spaces at the beginning of a line. Python uses
indentation to identify the statements inside a block.

``` python
if cpu_usage >= 90:
    print("Critical Alert")
```

The `print()` statement is indented, so it belongs to the `if` block.
Use consistent indentation (commonly four spaces).

### Day 3 key takeaways

-   Arithmetic operators perform calculations.
-   Comparison operators return `True` or `False`.
-   `and`, `or` and `not` combine or reverse conditions.
-   `if`, `elif` and `else` control program flow.
-   Nested `if` statements allow additional checks.
-   Correct indentation is essential in Python.

------------------------------------------------------------------------

## Day 4 --- Loops in Python

### 1. What is a loop?

A loop repeats a block of code. Loops are useful when the same task must
be performed for multiple servers, files or records.

Without a loop:

``` python
print("APP-01")
print("APP-02")
print("APP-03")
```

With a loop:

``` python
servers = ["APP-01", "APP-02", "APP-03"]

for server in servers:
    print(server)
```

### 2. The `for` loop

A `for` loop iterates over items in a sequence, such as a list.

``` python
servers = ["APP-01", "APP-02", "DB-01", "WEB-01"]

for server in servers:
    print("Checking:", server)
```

The variable `server` contains the current item during each iteration.

### 3. The `range()` function

`range()` generates a sequence of numbers, commonly used to repeat a
task a specific number of times.

``` python
for i in range(5):
    print(i)
```

Output:

``` text
0
1
2
3
4
```

`range(5)` starts at 0 and stops before 5.

You can also specify a start and stop:

``` python
for i in range(1, 6):
    print(i)
```

Output:

``` text
1
2
3
4
5
```

### 4. List indexing

A list's first item has index `0`, the second has index `1`, and so on.

``` python
servers = ["APP-01", "APP-02", "DB-01"]
cpu_usage = [45, 92, 78]

print(servers[0])    # APP-01
print(cpu_usage[0])  # 45
print(servers[1])    # APP-02
print(cpu_usage[1])  # 92
```

When two lists have corresponding items at the same index, we can use
that index to associate each server with its CPU usage.

### 5. Monitor multiple servers using a loop

``` python
servers = ["APP-01", "APP-02", "DB-01", "WEB-01"]
cpu_usage = [45, 92, 78, 60]

for i in range(len(servers)):
    print("Server Name:", servers[i])
    print("CPU Usage:", cpu_usage[i])

    if cpu_usage[i] >= 90:
        print("Critical Alert")
    elif cpu_usage[i] >= 75:
        print("Warning Alert")
    else:
        print("CPU Usage Normal")

    print("-------------------")
```

Explanation:

-   `len(servers)` returns the number of items in the `servers` list.
-   `range(len(servers))` generates the valid indexes.
-   `servers[i]` gets the server at the current index.
-   `cpu_usage[i]` gets the CPU value at the same index.
-   The conditional statements classify that server's CPU usage.

### 6. The `while` loop

A `while` loop repeats as long as its condition remains `True`.

``` python
retry_count = 1

while retry_count <= 5:
    print("Retry attempt:", retry_count)
    retry_count = retry_count + 1
```

Output:

``` text
Retry attempt: 1
Retry attempt: 2
Retry attempt: 3
Retry attempt: 4
Retry attempt: 5
```

The counter update is important. Without it, the condition may remain
true forever, causing an infinite loop.

A `while` loop can be useful for controlled retry logic, such as
retrying an operation a limited number of times.

### 7. `break` statement

`break` immediately exits the loop.

``` python
for i in range(1, 6):
    if i == 3:
        break
    print(i)
```

Output:

``` text
1
2
```

### 8. `continue` statement

`continue` skips the rest of the current iteration and moves to the next
iteration.

``` python
for i in range(1, 6):
    if i == 3:
        continue
    print(i)
```

Output:

``` text
1
2
4
5
```

### Day 4 key takeaways

-   Loops avoid repeating the same code manually.
-   `for` loops iterate over sequences such as lists.
-   `range()` generates a sequence of numbers.
-   Python list indexes start at `0`.
-   `while` loops run while their condition is true.
-   Update counters carefully to avoid infinite loops.
-   `break` exits a loop.
-   `continue` skips the current iteration.

------------------------------------------------------------------------

## Important Concepts --- Quick Revision

  Concept          Remember
  ---------------- -------------------------------------
  Variable         Stores a value
  `str`            Text
  `int`            Whole number
  `float`          Decimal number
  `bool`           `True` or `False`
  `type()`         Checks a value's data type
  `=`              Assignment
  `==`             Equality comparison
  `and`            Both conditions must be true
  `or`             At least one condition must be true
  `if/elif/else`   Conditional execution
  `for`            Iterates over a sequence
  `while`          Repeats while a condition is true
  `range()`        Generates a number sequence
  `break`          Exits a loop
  `continue`       Skips the current iteration
  `len()`          Returns the number of items
  List index       Starts at `0`

## Practice Exercises

Try these exercises without copying a solution first.

### Exercise 1 --- Server information

Create variables for an application name, server name, port, CPU usage
and production status. Print their values and data types.

### Exercise 2 --- CPU classification

Create a `cpu_usage` variable. Use `if`, `elif` and `else` to print:

-   `Critical Alert` for CPU at least 90%.
-   `Warning Alert` for CPU at least 75% but below 90%.
-   `Normal` for CPU below 75%.

### Exercise 3 --- Multiple server monitoring

Use these lists:

``` python
servers = ["APP-01", "APP-02", "DB-01", "WEB-01", "API-01"]
cpu_usage = [45, 92, 78, 60, 98]
```

Use a loop to print each server, its CPU usage and its alert status. Add
`Immediate Escalation Required` for CPU at least 95%.

### Exercise 4 --- Retry counter

Use a `while` loop to print retry attempts from 1 to 5. Make sure the
counter is updated so the loop ends.

------------------------------------------------------------------------

## Suggested GitHub Repository Structure

You can organise these notes and practice files like this:

``` text
python-for-devops/
│
├── README.md
│
├── notes/
│   └── day-01-to-04.md
│
├── day-01/
│   └── server_info.py
│
├── day-02/
│   └── server_config.py
│
├── day-03/
│   └── cpu_monitor.py
│
└── day-04/
    └── server_monitor.py
```

## Learning Disclaimer

These notes cover Python fundamentals through Day 4. The monitoring
examples use fixed sample values; they do not yet collect live CPU
metrics from real servers. Live system monitoring and automation will be
covered in later practical lessons.
