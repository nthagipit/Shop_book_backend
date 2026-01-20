package com.gipit.bookshop_backend.services;

import org.springframework.web.multipart.MultipartFile;

public interface IFileStorageService {
    String saveFile(MultipartFile file, String folder);

}
