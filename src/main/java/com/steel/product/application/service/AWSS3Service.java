package com.steel.product.application.service;

import java.io.File;
import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface AWSS3Service {

	String uploadFile(MultipartFile multipartFile, String fileExtension);

	String uploadFileToS3Bucket(String bucketName, File file, String fileExtension);

	String uploadPDFFileToS3Bucket(String bucketName, File file, String partDetailsId);

	String generatePresignedUrl(String fileName);

	String persistFiles(String applicationJarPath, String stageName, String templateName, MultipartFile file)
			throws IOException;

	String persistQualityReportFiles(String applicationJarPath, String stageName, String templateName,
			MultipartFile file);

	String persistTradingFiles(String applicationJarPath, String itemCode, MultipartFile file) throws IOException;

	String generatePresignedUrlForTrading(String fileName);

	/**
	 * Uploads a reseller (seller app) file to the trading bucket under one common layout:
	 * reseller/&lt;screen&gt;/&lt;part&gt;/&lt;financial year, e.g. 2026-2027&gt;/&lt;MM&gt;/&lt;timestamp&gt;_&lt;file name&gt;. Returns the S3 key.
	 */
	String uploadResellerFile(String screen, String part, MultipartFile file) throws IOException;

	String downloadS3toLocalFile(String s3Key, String localPath);
	
    String downloadPdfAsBase64(String fileName) ;

}
