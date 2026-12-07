package gr.hua.dit.mycitygov.core.repository;

import gr.hua.dit.mycitygov.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByRequestIdOrderByUploadedAtAsc(Long requestId);
}
