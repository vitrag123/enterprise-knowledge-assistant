package com.example.knowledge.document;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface DocumentRepository extends JpaRepository<DocumentEntity,String>{List<DocumentEntity> findAllByOwnerEmailOrderByUploadedAtDesc(String ownerEmail);}
