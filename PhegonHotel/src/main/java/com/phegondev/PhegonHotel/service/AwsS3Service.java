package com.phegondev.PhegonHotel.service;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.phegondev.PhegonHotel.exception.OurException;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.net.URLDecoder; // REQUIRED IMPORT
import java.nio.charset.StandardCharsets; // REQUIRED IMPORT

@Service
public class AwsS3Service {

    @Value("${aws.s3.bucket.name}") // application.properties
    private String bucketName;

    @Value("${aws.s3.access.key}")
    private String awsS3AccessKey;

    @Value("${aws.s3.secret.key}")
    private String awsS3SecretKey;

    @Value("${aws.s3.region}")
    private String regionName;

    private AmazonS3 s3Client;

    @PostConstruct
    private void initS3Client() {
        BasicAWSCredentials awsCredentials = new BasicAWSCredentials(awsS3AccessKey, awsS3SecretKey);
        this.s3Client = AmazonS3ClientBuilder.standard()
                .withCredentials(new AWSStaticCredentialsProvider(awsCredentials))
                .withRegion(regionName)
                .build();
    }

    public String saveImageToS3(MultipartFile photo) {
        try {
            String s3Filename = photo.getOriginalFilename();
            InputStream inputStream = photo.getInputStream();

            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentType(photo.getContentType());
            metadata.setContentLength(photo.getSize());

            PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, s3Filename, inputStream, metadata);
            s3Client.putObject(putObjectRequest);

            return s3Client.getUrl(bucketName, s3Filename).toString();

        } catch (Exception e) {
            throw new OurException("Unable to upload image to s3 bucket: " + e.getMessage());
        }
    }

    public void deleteImageFromS3(String imageUrl) {
        try {
            // 1. Extract the filename from the URL
            String fileName = imageUrl.substring(imageUrl.lastIndexOf("/") + 1);

            // 2. Decode the filename (Fixes %20 vs space issues)
            String decodedFileName = URLDecoder.decode(fileName, StandardCharsets.UTF_8.toString());

            // 3. Delete from S3
            if (s3Client.doesObjectExist(bucketName, decodedFileName)) {
                s3Client.deleteObject(bucketName, decodedFileName);
                System.out.println("SUCCESS: Deleted image from S3: " + decodedFileName);
            } else {
                System.out.println("WARNING: S3 says file does not exist: " + decodedFileName);
            }

        } catch (Exception e) {
            throw new OurException("Unable to delete image from S3: " + e.getMessage());
        }
    }
}