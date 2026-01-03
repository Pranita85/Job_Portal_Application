package com.luv2code.jobportal.util;

import java.io.IOException;
import java.io.InputStream;                 // ✅ added
import java.nio.file.Files;
import java.nio.file.Path;                // ✅ corrected import
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.web.multipart.MultipartFile;

public class FileUploadUtil {

	public static void saveFile(String uploadDir, String filename, MultipartFile multipartFile) throws IOException {
		Path uploadPath = Paths.get(uploadDir);
		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		try (InputStream inputStream = multipartFile.getInputStream()) {  // ✅ fixed spelling
			Path path = uploadPath.resolve(filename);
			System.out.println("FilePath: " + path);
			System.out.println("FileName: " + filename);
			Files.copy(inputStream, path, StandardCopyOption.REPLACE_EXISTING); // ✅ fixed typo
		} catch (IOException ioe) {
			throw new IOException("Could not save image file: " + filename, ioe); // ✅ fixed throw + variable name
		}
	}
}
