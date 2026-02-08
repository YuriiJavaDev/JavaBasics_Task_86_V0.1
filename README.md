# Array Tail Operations (JavaBasics_Task_86_V0.1)

## 📖 Description
This project focuses on manipulating elements at the end of a large array using dynamic indexing. It demonstrates how to reference positions relative to the array length ($n-1$, $n-2$, etc.) and perform arithmetic operations between these elements.

## 📋 Requirements Compliance
**Initialize an array of 80 elements and manipulate the last three positions.**

**Requirements:**
- Create an array `a` with size `n = 80`.
- Store `5` in `a[n-1]`.
- Store `7` in `a[n-2]`.
- Store the sum of `a[n-1]` and `a[n-2]` in `a[n-3]`.
- Output the last three elements to the console.

## 🚀 Architectural Stack
- **Dynamic Indexing**: Accessing array segments based on the total size `n`, ensuring code maintainability if the size changes.
- **Arithmetic Logic**: Combining data stored within the array structure to calculate new values.

## 🏗️ Implementation Details
- **The n-1 Rule**: Since Java arrays are zero-indexed, the highest accessible index is always `length - 1`.
- **Array Defaults**: All other 77 elements in the array (from index 0 to 76) are automatically initialized to `0` by the JVM.



## 📋 Expected result
```text
Element a[n-3]: 12
Element a[n-2]: 7
Element a[n-1]: 5
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── ArrayTailOperations.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class ArrayTailOperations {
    public static void main(String[] args) {
        int n = 80;
        int[] a = new int[n];

        a[n - 1] = 5;
        a[n - 2] = 7;
        a[n - 3] = a[n - 1] + a[n - 2];

        System.out.println("Element a[n-3]: " + a[n - 3]);
        System.out.println("Element a[n-2]: " + a[n - 2]);
        System.out.println("Element a[n-1]: " + a[n - 1]);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
