package demo.elasticsearch;

import java.time.Instant;
import java.util.List;

public record PostDoc(
        String id,
        String title,
        String content,
        String author,
        List<String> tags,
        Instant publishedAt
) {
}


