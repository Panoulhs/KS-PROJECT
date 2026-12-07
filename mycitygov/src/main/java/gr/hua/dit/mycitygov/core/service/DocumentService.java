package gr.hua.dit.mycitygov.core.service;

import gr.hua.dit.mycitygov.exception.BusinessRuleException;
import gr.hua.dit.mycitygov.exception.ResourceNotFoundException;
import gr.hua.dit.mycitygov.model.CitizenRequest;
import gr.hua.dit.mycitygov.model.Document;
import gr.hua.dit.mycitygov.model.DocumentStatus;
import gr.hua.dit.mycitygov.repository.CitizenRequestRepository;
import gr.hua.dit.mycitygov.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final CitizenRequestRepository requestRepository;

    public DocumentService(DocumentRepository documentRepository,
                           CitizenRequestRepository requestRepository) {
        this.documentRepository = documentRepository;
        this.requestRepository = requestRepository;
    }

    /** Επισύναψη εγγράφου σε ΔΙΚΟ ΜΟΥ αίτημα. Ξεκινά πάντα ως UPLOADED. */
    @Transactional
    public Document upload(Long requestId, Long citizenId, String fileName, String contentType) {
        CitizenRequest request = requestRepository.findByIdAndCitizenId(requestId, citizenId)
                .orElseThrow(() -> new ResourceNotFoundException("Request " + requestId + " not found"));
        if (request.getStatus().isFinal()) {
            throw new BusinessRuleException("Cannot attach documents to a closed request");
        }
        return documentRepository.save(new Document(request, fileName, contentType));
    }

    @Transactional(readOnly = true)
    public List<Document> findByRequest(Long requestId) {
        return documentRepository.findByRequestIdOrderByUploadedAtAsc(requestId);
    }

    /** Μετάβαση στον κύκλο ζωής. Επιτρέπονται μόνο τα επόμενα βήματα (βλ. DocumentStatus). */
    @Transactional
    public Document moveTo(Long documentId, DocumentStatus next) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("Document " + documentId + " not found"));
        if (!document.getStatus().canMoveTo(next)) {
            throw new BusinessRuleException(
                    "Invalid document transition: " + document.getStatus() + " -> " + next);
        }
        document.setStatus(next);
        return documentRepository.save(document);
    }
}
