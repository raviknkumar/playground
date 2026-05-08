package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamDemo {

    static class Employee {
        private String name;
        private String department;
        private int salary;

        public Employee(String name, String department, int salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public int getSalary() {
            return salary;
        }
    }

    public class HyphenJoiningCollector {

        public static Collector<String, StringBuilder, String> joiningWithHyphen() {
            return Collector.of(
                    StringBuilder::new,

                    (sb, str) -> {
                        if (!sb.isEmpty()) sb.append("-");
                        sb.append(str);
                    },

                    (sb1, sb2) -> {
                        if (sb1.isEmpty()) return sb2;
                        if (!sb2.isEmpty()) sb1.append("-").append(sb2);
                        return sb1;
                    },

                    StringBuilder::toString
            );
        }
    }

    public static void main(String[] args) {

        List.of(1, null)
                .stream()
                .filter(Objects::nonNull)
                .toList();
        Set<Integer> collect = Stream.of(1, null).filter(Objects::nonNull).collect(Collectors.toSet());
        System.out.println(collect);
    }
}
