package demo.elasticsearch;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class DemoElasticsearchApplication {

	public static void main(String[] args) throws IOException {
        ElasticsearchClient es = EsClientFactory.create();
        PostsRepository repo = new PostsRepository(es);


        repo.createIndexIfNeeded();


        var doc = new PostDoc(
                UUID.randomUUID().toString(),
                "Découvrir Elasticsearch + Java",
                "Un guide rapide pour indexer et rechercher…",
                "Alice",
                List.of("java", "elasticsearch"),
                Instant.now()
        );


        repo.index(doc);
        System.out.println("Indexed ID=" + doc.id());


        repo.search("Elasticsearch").forEach(p ->
                System.out.println(p.title() + " | tags=" + p.tags())
        );
	}

}
