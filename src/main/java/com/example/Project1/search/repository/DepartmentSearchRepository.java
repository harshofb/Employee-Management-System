package com.example.Project1.search.repository;

import com.example.Project1.search.document.DepartmentDocument;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;
public interface DepartmentSearchRepository
        extends ElasticsearchRepository<DepartmentDocument, Integer> {

    // Keep it but DON'T use
    List<DepartmentDocument> findByDepartmentNameContainingIgnoreCase(String name);

    // ✅ This works for: emic → Chemical Engineering
    @Query("""
    {
      "bool": {
        "should": [
          {
            "match": {
              "departmentName": {
                "query": "?0",
                "fuzziness": "AUTO"
              }
            }
          },
          {
            "match_phrase_prefix": {
              "departmentName": "?0"
            }
          }
        ]
      }
    }
    """)
    List<DepartmentDocument> smartSearch(String keyword);
}
