package com.example.demo;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
class Post {
    Integer userId;

    Integer likes;

    String content;
}

public class StreamDemo {
    public static void main(String[] args) {
        List<Post> posts = List.of(
                new Post(1, 50, "m1"),
                new Post(2, 30, "m2"),
                new Post(1, 20, "m3"),
                new Post(3, 70, "m4"),
                new Post(2, 10, "m4"),
                new Post(3, 100, "m4")
                );
        posts.stream()
                .collect(Collectors.groupingBy(Post::getUserId, Collectors.summingInt(Post::getLikes)))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 50)
                .forEachOrdered(e -> {
                    System.out.println(e.getKey() + " total likes: " + e.getValue());
                });

        posts.stream()
                .collect(Collectors.groupingBy(Post::getUserId, Collectors.mapping(Post::getLikes, Collectors.reducing(0, Integer::sum))))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 50)
                .forEachOrdered(e -> {
                    System.out.println(e.getKey() + " total likes: " + e.getValue());
                });
    }
}
