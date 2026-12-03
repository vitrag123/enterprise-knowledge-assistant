package com.example.knowledge.document;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="documents") public class DocumentEntity {
 @Id private String id;@Column(nullable=false)private String ownerEmail;@Column(nullable=false)private String fileName;@Column(nullable=false)private Instant uploadedAt=Instant.now();private int chunkCount;
 protected DocumentEntity(){}public DocumentEntity(String id,String owner,String name,int count){this.id=id;ownerEmail=owner;fileName=name;chunkCount=count;}
 public String getId(){return id;}public String getOwnerEmail(){return ownerEmail;}public String getFileName(){return fileName;}public Instant getUploadedAt(){return uploadedAt;}public int getChunkCount(){return chunkCount;}
}
