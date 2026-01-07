package com.example.Project1.search.repository;

import com.example.Project1.search.document.DepartmentDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class DepartmentSearchRepository {

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    public List<DepartmentDocument> smartSearch(String keyword) {

        NativeQuery query = NativeQuery.builder()
                .withQuery(q -> q.bool(b -> b
                        .should(s -> s.match(m -> m
                                .field("departmentName.prefix")
                                .query(keyword)
                                .boost(4.0f)))
                        .should(s -> s.match(m -> m
                                .field("departmentName.infix")
                                .query(keyword)
                                .boost(2.0f)))
                        .should(s -> s.match(m -> m
                                .field("departmentName")
                                .query(keyword)
                                .fuzziness("AUTO")
                                .operator(co.elastic.clients.elasticsearch._types.query_dsl.Operator.And)
                                .boost(1.0f)))
                        .minimumShouldMatch("1")
                ))
                .build();

        return elasticsearchOperations
                .search(query, DepartmentDocument.class)
                .stream()
                .map(SearchHit::getContent)
                .collect(Collectors.toList());
    }
}
