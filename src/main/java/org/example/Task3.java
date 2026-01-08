package org.example;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Task3 {
    public static void main(String[] args) {
        Set<User> set = new HashSet<>();

        set.add(new User("Max", 12));
        set.add(new User("Max", 12));
        set.add(new User("Max", 12));
        set.add(new User("Max", 12));

        if (set.size() == 1) {
            System.out.println("Passed!");
        } else {
            System.out.println("Failed!");
        }
    }

    static class User {
        final String name;
        final int age;

        public User(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof User)) return false;
            User user = (User) o;
            return age == user.age && Objects.equals(name, user.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
    }
}

