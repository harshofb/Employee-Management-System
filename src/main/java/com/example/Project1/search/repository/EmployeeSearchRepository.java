package com.example.Project1.search.repository;

import com.example.Project1.search.document.EmployeeDocument;
import co.elastic.clients.elasticsearch._types.query_dsl.Operator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class EmployeeSearchRepository {

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;


    public List<EmployeeDocument> searchByEmployeeName(String keyword) {

        NativeQuery query = NativeQuery.builder()
                .withQuery(q -> q.bool(b -> b
                        .should(s -> s.match(m -> m
                                .field("name.prefix")
                                .query(keyword)
                                .boost(4.0f)))
                        .should(s -> s.match(m -> m
                                .field("name.infix")
                                .query(keyword)
                                .boost(2.0f)))
                        .should(s -> s.match(m -> m
                                .field("name")
                                .query(keyword)
                                .fuzziness("AUTO")
                                .operator(Operator.And)
                                .boost(1.0f)))
                        .minimumShouldMatch("1")
                ))
                .build();

        return execute(query);
    }

    // for searching employee list through department name
    public List<EmployeeDocument> searchByDepartmentSmart(String keyword) {

        NativeQuery query = NativeQuery.builder()
                .withQuery(q -> q.bool(b -> b
                        .should(s -> s.match(m -> m
                                .field("departmentName.prefix")
                                .query(keyword)
                                .boost(3.0f)
                        ))
                        .should(s -> s.match(m -> m
                                .field("departmentName.infix")
                                .query(keyword)
                                .boost(2.0f)
                        ))
                        .should(s -> s.match(m -> m
                                .field("departmentName")
                                .query(keyword)
                                .operator(co.elastic.clients.elasticsearch._types.query_dsl.Operator.And)
                                .boost(1.0f)
                        ))
                        .minimumShouldMatch("1")
                ))
                .build();

        return execute(query);
    }

    // common executor
    private List<EmployeeDocument> execute(NativeQuery query) {
        return elasticsearchOperations
                .search(query, EmployeeDocument.class)
                .stream()
                .map(SearchHit::getContent)
                .collect(Collectors.toList());
    }
}