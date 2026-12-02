package com.ecommerce.boronvino_api.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public String subirImagen(MultipartFile archivo)
            throws Exception {

        Map<?, ?> resultado =
                cloudinary.uploader().upload(
                        archivo.getBytes(),
                        ObjectUtils.emptyMap()
                );

        return resultado
                .get("secure_url")
                .toString();
    }
}
