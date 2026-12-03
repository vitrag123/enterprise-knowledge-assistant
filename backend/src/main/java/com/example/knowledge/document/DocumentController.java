package com.example.knowledge.document;
import org.springframework.http.MediaType;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import org.springframework.web.multipart.MultipartFile;import java.io.IOException;import java.util.*;
@RestController @RequestMapping("/api/documents") public class DocumentController {
 private final DocumentService service;public DocumentController(DocumentService s){service=s;}
 @PostMapping(consumes=MediaType.MULTIPART_FORM_DATA_VALUE) public Map<String,Object> upload(@RequestPart("file")MultipartFile f,Authentication a)throws IOException{var d=service.upload(f,a.getName());return Map.of("id",d.getId(),"fileName",d.getFileName(),"uploadedAt",d.getUploadedAt(),"chunkCount",d.getChunkCount());}
 @GetMapping public List<Map<String,Object>> list(Authentication a){return service.list(a.getName()).stream().map(d->Map.<String,Object>of("id",d.getId(),"fileName",d.getFileName(),"uploadedAt",d.getUploadedAt(),"chunkCount",d.getChunkCount())).toList();}
}
