package org.ashish.learning.Java8;

import java.util.function.Supplier;

public class SupplierInterface {

    static void main() {

        Supplier<Integer> supplier = () -> 1;
        System.out.println(supplier.get());
    }
}
