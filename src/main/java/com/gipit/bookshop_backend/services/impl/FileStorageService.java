package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.services.IFileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@Service
public class FileStorageService implements IFileStorageService {

    @Override
    public String saveFile(MultipartFile file, String folder) {
        if(file.isEmpty() ||
                !file.getOriginalFilename().endsWith("jpg") &&
                !file.getOriginalFilename().endsWith("png") &&
                !file.getOriginalFilename().endsWith("jpeg")) {
            throw new AppException(ErrorCode.INVALID_IMAGE);
        }

        try{
            File uploadDir = new File("uploads/images/" + folder);

            if(!uploadDir.exists()){
                uploadDir.mkdirs();
            }

            String originalFilename = file.getOriginalFilename();
            StringBuffer fileExtension = new StringBuffer();

            if(originalFilename != null && originalFilename.contains(".")){
                fileExtension.append(originalFilename.substring(originalFilename.lastIndexOf(".")));
            }

            String fileName = UUID.randomUUID().toString() + fileExtension.toString();
            String filePath = uploadDir.getAbsolutePath() + File.separator + fileName;
            file.transferTo(new File(filePath));

            return "images/" + folder + "/" + fileName;
        }catch (Exception e){
            throw new RuntimeException("Error saving file", e);
        }
    }
}
