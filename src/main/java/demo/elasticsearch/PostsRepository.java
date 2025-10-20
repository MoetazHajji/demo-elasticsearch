package demo.elasticsearch;


import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.SortOrder;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;


import java.io.IOException;
import java.util.*;


public class PostsRepository {
    private final ElasticsearchClient es;
    private final String index = "posts";


    public PostsRepository(ElasticsearchClient es) { this.es = es; }


    public void createIndexIfNeeded() throws IOException {
        if (!es.indices().exists(r -> r.index(index)).value()) {
            es.indices().create(c -> c
                    .index(index)
                    .mappings(m -> m
                            .properties("title", p -> p.text(t -> t))
                            .properties("content", p -> p.text(t -> t))
                            .properties("author", p -> p.keyword(k -> k))
                            .properties("tags", p -> p.keyword(k -> k))
                            .properties("publishedAt", p -> p.date(d -> d))
                    )
            );
        }
    }


    public void index(PostDoc p) throws IOException {
        es.index(i -> i.index(index).id(p.id()).document(p));
    }


    public Optional<PostDoc> get(String id) throws IOException {
        var r = es.get(g -> g.index(index).id(id), PostDoc.class);
        return r.found() ? Optional.ofNullable(r.source()) : Optional.empty();
    }


    public List<PostDoc> search(String text) throws IOException {
        SearchResponse<PostDoc> r = es.search(s -> s
                        .index(index)
                        .query(q -> q.bool(b -> b
                                        .must(m -> m.multiMatch(mm -> mm.query(text).fields("title^2", "content")))
                                // Fixed: removed incomplete filter or complete it properly
                        ))
                        .sort(so -> so.field(f -> f.field("publishedAt").order(SortOrder.Desc)))
                        .size(10),
                PostDoc.class
        );


        List<PostDoc> out = new ArrayList<>();
        for (Hit<PostDoc> h : r.hits().hits()) {
            out.add(h.source());
        }
        return out;
    }
}
