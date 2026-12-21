package org.ashish.learning.Java8;

import java.util.Optional;

public class OptionalDemo {

    static void main() {
        /*Optional<String> name = getName(2);
        if(name.isPresent()){
            System.out.println(name.get());
        }*/

        getName(2).ifPresent(x -> System.out.println(x));
    }

    static Optional<String> getName(int id){
        String name = "Ashish";
        return Optional.ofNullable(name);
    }
}
