package com.example.knowledge.document;
import org.apache.tika.Tika;import org.springframework.ai.document.Document;import org.springframework.ai.vectorstore.VectorStore;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import org.springframework.web.multipart.MultipartFile;import java.io.IOException;import java.util.*;
@Service public class DocumentService {
 private final DocumentRepository repo;private final VectorStore vectors;private final Tika tika=new Tika();public DocumentService(DocumentRepository r,VectorStore v){repo=r;vectors=v;}
 @Transactional public DocumentEntity upload(MultipartFile file,String owner)throws IOException{
 if(file==null||file.isEmpty())throw new IllegalArgumentException("Choose a non-empty file");if(file.getSize()>10*1024*1024)throw new IllegalArgumentException("Maximum upload size is 10 MB");String name=Optional.ofNullable(file.getOriginalFilename()).orElse("document").replaceAll("[\\/\\\\]","_");String low=name.toLowerCase(Locale.ROOT);if(!(low.endsWith(".pdf")||low.endsWith(".docx")||low.endsWith(".txt")))throw new IllegalArgumentException("Only PDF, DOCX and TXT files are supported");
 String body=tika.parseToString(file.getInputStream());if(body==null||body.isBlank())throw new IllegalArgumentException("No readable text found");String id=UUID.randomUUID().toString();List<String> chunks=chunk(body,900,150);List<Document> docs=new ArrayList<>();for(int i=0;i<chunks.size();i++){Map<String,Object> m=new HashMap<>();m.put("documentId",id);m.put("fileName",name);m.put("ownerEmail",owner);m.put("chunkIndex",i);docs.add(new Document(UUID.randomUUID().toString(),chunks.get(i),m));}vectors.add(docs);return repo.save(new DocumentEntity(id,owner,name,chunks.size()));
 }
 public List<DocumentEntity> list(String owner){return repo.findAllByOwnerEmailOrderByUploadedAtDesc(owner);}
 private List<String> chunk(String s,int size,int overlap){s=s.replaceAll("\\s+"," ").trim();List<String> out=new ArrayList<>();for(int i=0;i<s.length();i+=size-overlap){int end=Math.min(i+size,s.length());out.add(s.substring(i,end));if(end==s.length())break;}return out;}
}
