package com.corporate.docgen.repository;

import com.corporate.docgen.domain.template.Template;
import com.corporate.docgen.domain.template.VisibilityScope;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TemplateRepository extends JpaRepository<Template, Long> {
    List<Template> findByCreatedBy(String createdBy);
    List<Template> findByScopeIn(List<VisibilityScope> scopes);
    List<Template> findByIsActiveTrue();
    List<Template> findByNameContainingIgnoreCase(String name);
}
